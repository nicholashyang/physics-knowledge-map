package com.physicsmap.app.data.repository

import android.content.Context
import android.net.Uri
import androidx.room.withTransaction
import com.physicsmap.app.ai.GradingProposalParser
import com.physicsmap.app.data.local.AppDatabase
import com.physicsmap.app.data.local.ExamMessageEntity
import com.physicsmap.app.data.local.NodeProgressEntity
import com.physicsmap.app.data.model.BackupExamMessage
import com.physicsmap.app.data.model.CalibrationBackup
import com.physicsmap.app.data.model.KnowledgeGraph
import com.physicsmap.app.data.model.OralExamTier
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.decodeFromStream
import kotlinx.serialization.json.encodeToStream
import java.io.File
import java.io.IOException
import java.io.InputStream

class BackupProblem(message: String) : IOException(message)

@OptIn(ExperimentalSerializationApi::class)
internal class BackupStore(
    private val context: Context,
    private val db: AppDatabase,
    private val images: ExamImages,
    private val graph: () -> KnowledgeGraph,
) {
    private val messages = db.examMessageDao()
    private val progress = db.nodeProgressDao()

    suspend fun write(uri: Uri): Int = withContext(Dispatchers.IO) {
        val backup = snapshot()
        // Validate the size before opening the user's destination for writing.
        val file = File.createTempFile("backup-", ".json", context.cacheDir)
        try {
            file.outputStream().buffered().use { GraphParser.json.encodeToStream(backup, it) }
            checkSize(file.length())
            val output = context.contentResolver.openOutputStream(uri, "wt") ?: throw IOException()
            output.use { to -> file.inputStream().use { it.copyTo(to) } }
        } finally {
            file.delete()
        }
        backup.messages.count { it.imageMissing }
    }

    suspend fun snapshot(): CalibrationBackup = withContext(Dispatchers.IO) {
        val (progressRows, history) = db.withTransaction { progress.getAll() to messages.getAll() }
        var size = 0L
        val records = history.map {
            val image = it.imageUri?.let { uri -> images.read(uri) }
            size += it.content.length + (image?.length ?: 0)
            checkSize(size)
            val grade = it.gradingJson?.let { raw ->
                GradingProposalParser.parse(raw) ?: GradingProposalParser.extract(it.content)
            }
            BackupExamMessage(
                nodeId = it.nodeId, role = it.role, content = it.content, timestamp = it.timestamp,
                tierCode = it.tierCode, grading = grade, gradingApplied = it.gradingApplied && grade != null,
                imageBase64Jpeg = image, imageMissing = it.imageUri != null && image == null,
            )
        }
        GraphParser.backup(graph().version, progressRows.associate { it.nodeId to it.toModel() }, messages = records)
    }

    suspend fun read(uri: Uri): CalibrationBackup = withContext(Dispatchers.IO) {
        val input = context.contentResolver.openInputStream(uri) ?: throw IOException()
        input.use { decode(it) }
    }

    internal fun decode(input: InputStream): CalibrationBackup {
        // Bound the actual bytes read, even if the document provider reports no length.
        val limited = object : InputStream() {
            var count = 0L
            override fun read(): Int = input.read().also { if (it >= 0) checkSize(++count) }
            override fun read(b: ByteArray, off: Int, len: Int): Int = input.read(b, off, len).also {
                if (it > 0) {
                    count += it
                    checkSize(count)
                }
            }
        }
        val backup = GraphParser.json.decodeFromStream<CalibrationBackup>(limited)
        validate(backup)
        return backup
    }

    private fun checkSize(size: Long) {
        if (size > 24L * 1024 * 1024) throw BackupProblem("备份超过 24 MB，已停止操作")
    }

    private fun validate(backup: CalibrationBackup) {
        if (backup.schemaVersion !in 1..2 || (backup.schemaVersion == 1 && backup.messages.isNotEmpty())) {
            throw BackupProblem("不支持此备份版本")
        }
        val ids = graph().nodes.mapTo(hashSetOf()) { it.id }
        if (backup.nodes.any { it.nodeId !in ids } || backup.messages.any { it.nodeId !in ids }) {
            throw BackupProblem("备份含本地图谱没有的节点，请先核对图谱版本")
        }
        require(backup.nodes.distinctBy { it.nodeId }.size == backup.nodes.size)
        for (p in backup.nodes) {
            require(p.lastCalibratedAt >= 0 && p.blockingGapNote.length + p.falseKnownNote.length + p.lastSummary.length <= MAX_TEXT)
        }
        for (m in backup.messages) {
            require(m.role == "user" || m.role == "assistant")
            require(m.timestamp >= 0 && OralExamTier.entries.any { it.code == m.tierCode })
            require(m.content.isNotBlank() && m.content.length <= MAX_TEXT)
            require(m.grading == null || (m.role == "assistant" && m.grading.proposedLevel.isCalibrated &&
                Json.encodeToString(m.grading).length <= MAX_TEXT))
            require(!m.gradingApplied || m.grading != null)
            if (m.imageBase64Jpeg != null) {
                require(m.role == "user" && !m.imageMissing)
                images.validate(m.imageBase64Jpeg)
            }
        }
    }

    private data class MessageKey(val node: String, val role: String, val time: Long, val tier: String, val text: String)

    /** Only called after preview and explicit confirmation. Merge history, never trust exported row IDs. */
    suspend fun restore(backup: CalibrationBackup): Int = withContext(Dispatchers.IO) {
        validate(backup)
        val created = mutableListOf<String>()
        try {
            db.withTransaction {
                progress.upsertAll(backup.nodes.map {
                    NodeProgressEntity(
                        it.nodeId, it.mastery.name, it.isBlockingGap, it.isFalseKnown, it.falseKnownNote,
                        it.blockingGapNote, it.lastCalibratedAt, it.lastSummary,
                    )
                })
                val known = messages.getAll().associateBy {
                    MessageKey(it.nodeId, it.role, it.timestamp, it.tierCode, it.content)
                }.toMutableMap()
                var added = 0
                for (m in backup.messages) {
                    val key = MessageKey(m.nodeId, m.role, m.timestamp, m.tierCode, m.content)
                    val old = known[key]
                    if (old != null) {
                        if (!old.gradingApplied && m.gradingApplied) messages.markGradingApplied(old.id, old.nodeId)
                        continue
                    }
                    val image = m.imageBase64Jpeg?.let { images.save(it).also(created::add) }
                    val record = ExamMessageEntity(
                        nodeId = m.nodeId, role = m.role, timestamp = m.timestamp, content = m.content,
                        tierCode = m.tierCode, gradingJson = m.grading?.let { Json.encodeToString(it) },
                        gradingApplied = m.gradingApplied, imageUri = image,
                    )
                    known[key] = record.copy(id = messages.insert(record))
                    added++
                }
                added
            }
        } catch (e: Exception) {
            // A cancellation may arrive just as the transaction commits. Do not delete a committed photo.
            if (e !is kotlinx.coroutines.CancellationException) created.forEach(images::remove)
            throw e
        }
    }

    private companion object {
        const val MAX_TEXT = 200_000
    }
}
