package com.physicsmap.app

import android.app.Application
import android.graphics.Bitmap
import android.net.Uri
import androidx.room.Room
import com.physicsmap.app.ai.GradingProposalParser
import com.physicsmap.app.ai.ImageEncoder
import com.physicsmap.app.data.local.AppDatabase
import com.physicsmap.app.data.local.ExamMessageEntity
import com.physicsmap.app.data.model.BackupExamMessage
import com.physicsmap.app.data.model.CalibrationBackup
import com.physicsmap.app.data.model.CalibrationBackupNode
import com.physicsmap.app.data.model.GradingProposal
import com.physicsmap.app.data.model.MasteryLevel
import com.physicsmap.app.data.repository.GraphParser
import com.physicsmap.app.data.repository.KnowledgeRepository
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], application = Application::class)
class RepositoryIntegrationTest {
    private val context get() = RuntimeEnvironment.getApplication()
    private lateinit var db: AppDatabase
    private lateinit var repo: KnowledgeRepository
    private val node = "F1.4"
    private val other = "QCD4.5"
    private val record = ExamMessageEntity(nodeId = node, role = "user", content = "试答", timestamp = 100L)
    private val grade = GradingProposal(MasteryLevel.L3, summary = "简答\n\"公式\" \\alpha")

    @Before fun prepare() {
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).allowMainThreadQueries().build()
        repo = KnowledgeRepository(context, db)
        runBlocking { repo.loadInitialGraph() }
    }

    @After fun finish() = db.close()

    @Test fun restoresProgressAndGradesWithoutDuplicatesOrErasingOtherNodes() = runBlocking {
        repo.saveExamMessage(record)
        val reply = record.copy(role = "assistant", content = "答复", timestamp = 101L, gradingJson = Json.encodeToString(grade))
        val id = repo.saveExamMessage(reply)
        repo.applyGrading(id, other, grade)
        assertNull(db.nodeProgressDao().getById(other))
        repo.applyGrading(id, node, grade)
        repo.applyGrading(id, node, grade.copy(proposedLevel = MasteryLevel.L0))
        val backup = repo.backups.snapshot()
        assertEquals(2, backup.schemaVersion)
        assertEquals(MasteryLevel.L3, backup.nodes.single().mastery)
        assertEquals(grade, backup.messages.last().grading)
        assertTrue(backup.messages.last().gradingApplied)
        val raw = GraphParser.json.encodeToString(backup)
        assertFalse(raw.contains("imageUri"))
        assertFalse(raw.contains("api_key"))
        val verified = repo.backups.decode(raw.byteInputStream())
        repo.clearExamHistory(node)
        repo.saveExamMessage(record.copy(nodeId = other))
        repo.updateNodeMastery(other, MasteryLevel.L2)
        repo.updateNodeMastery(node, MasteryLevel.L1)
        assertEquals(2, repo.backups.restore(verified))
        assertEquals(0, repo.backups.restore(verified))
        assertEquals("L2", db.nodeProgressDao().getById(other)?.masteryCode)
        assertEquals("L3", db.nodeProgressDao().getById(node)?.masteryCode)
        assertEquals(grade.summary, db.nodeProgressDao().getById(node)?.lastSummary)
        assertEquals(1, db.examMessageDao().getForNode(other).size)
        val history = db.examMessageDao().getForNode(node)
        assertEquals(2, history.size)
        assertTrue(history.last().gradingApplied)
        assertEquals(grade, GradingProposalParser.parse(history.last().gradingJson!!))
        val v1 = """{"schemaVersion":1,"nodes":[{"nodeId":"F1.4","mastery":"L4"}]}"""
        assertEquals(0, repo.backups.restore(repo.backups.decode(v1.byteInputStream())))
        assertEquals("L4", db.nodeProgressDao().getById(node)?.masteryCode)
        assertEquals(history, db.examMessageDao().getForNode(node))
    }

    @Test @GraphicsMode(GraphicsMode.Mode.NATIVE)
    fun documentsRoundTripReadablePicturesAndReportUnavailableOnes() = runBlocking {
        val picture = File(context.cacheDir, "capture.jpg")
        val bitmap = Bitmap.createBitmap(3400, 600, Bitmap.Config.ARGB_8888)
        picture.outputStream().use { assertTrue(bitmap.compress(Bitmap.CompressFormat.JPEG, 92, it)) }
        bitmap.recycle()
        val encoded = checkNotNull(ImageEncoder.encodeUriToBase64Jpeg(context, Uri.fromFile(picture)))
        repo.saveExamMessage(record, encoded)
        val missing = Uri.parse("content://missing.example/unavailable.jpg")
        shadowOf(context.contentResolver).registerInputStreamSupplier(missing) { java.io.ByteArrayInputStream(byteArrayOf()) }
        repo.saveExamMessage(record.copy(timestamp = 101L, imageUri = missing.toString()))
        val before = File(Uri.parse(db.examMessageDao().getAll().first().imageUri).path!!)
        assertTrue(before.isFile)
        val file = File(context.cacheDir, "test-backup.json")
        assertEquals(1, repo.backups.write(Uri.fromFile(file)))
        val raw = file.readText()
        assertFalse(raw.contains("content://"))
        assertFalse(raw.contains("file://"))
        val backup = repo.backups.read(Uri.fromFile(file))
        assertEquals(encoded, backup.messages.first().imageBase64Jpeg)
        assertTrue(backup.messages.last().imageMissing)
        repo.clearExamHistory(node)
        assertFalse(before.exists())
        assertEquals(2, repo.backups.restore(backup))
        assertEquals(encoded, repo.backups.snapshot().messages.first().imageBase64Jpeg)
        assertTrue(picture.isFile)
    }

    @Test fun rejectsMalformedBackupsAndRollsBackPartialWrites() = runBlocking {
        val valid = CalibrationBackup(
            schemaVersion = 2, nodes = listOf(CalibrationBackupNode(node, MasteryLevel.L3)),
            messages = listOf(BackupExamMessage(node, "user", "answer", 123L, "L2")),
        )
        for (bad in listOf(
            valid.copy(schemaVersion = 9),
            valid.copy(nodes = valid.nodes + valid.nodes),
            valid.copy(nodes = listOf(CalibrationBackupNode("unknown-node", MasteryLevel.L1))),
            valid.copy(messages = listOf(valid.messages.single().copy(role = "system"))),
            valid.copy(messages = listOf(valid.messages.single().copy(imageBase64Jpeg = "AAAA"))),
        )) {
            assertTrue(runCatching { repo.backups.decode(Json.encodeToString(bad).byteInputStream()) }.isFailure)
        }
        for (raw in listOf("{}", "[]", """{"nodes":[{}]}""")) {
            assertTrue(runCatching { repo.backups.decode(raw.byteInputStream()) }.isFailure)
        }
        repo.updateNodeMastery(node, MasteryLevel.L1)
        db.openHelper.writableDatabase.execSQL(
            "CREATE TRIGGER simulate_full_disk BEFORE INSERT ON exam_messages BEGIN SELECT RAISE(ABORT,'full'); END"
        )
        assertTrue(runCatching { repo.backups.restore(valid) }.isFailure)
        assertEquals("L1", db.nodeProgressDao().getById(node)?.masteryCode)
        assertTrue(db.examMessageDao().getAll().isEmpty())
    }

    @Test fun syncReportsFailureIfWriteFailsAndIgnoresBrokenOrOlderCacheOnRestart() = runBlocking {
        val file = File(context.filesDir, "knowledge_graph_synced.json")
        val original = repo.graph.value
        val newer = original.copy(version = "9.0", generatedAt = "2099-01-01T00:00:00Z")
        val raw = Json.encodeToString(newer)
        assertTrue(file.mkdir())
        val sentinel = File(file, "keep.txt").apply { writeText("before") }
        val result = runCatching { repo.installGraph(raw) }
        assertTrue(result.isFailure)
        assertSame(original, repo.graph.value)
        assertEquals("before", sentinel.readText())
        assertTrue(sentinel.delete())
        assertTrue(file.delete())
        assertEquals(340, repo.installGraph(raw))
        assertEquals(newer, repo.graph.value)
        assertTrue(runCatching { repo.installGraph(Json.encodeToString(original)) }.isFailure)
        assertEquals(raw, file.readText())
        repo.loadInitialGraph()
        assertEquals(newer, repo.graph.value)
        file.writeText(Json.encodeToString(newer.copy(generatedAt = "1999-01-01T00:00:00Z")))
        repo.loadInitialGraph()
        assertEquals(original, repo.graph.value)
        file.writeText("invalid")
        repo.loadInitialGraph()
        assertEquals(original, repo.graph.value)
    }
}
