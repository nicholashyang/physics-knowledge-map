package com.physicsmap.app.data.repository

import android.content.Context
import androidx.room.withTransaction
import com.physicsmap.app.data.local.AppDatabase
import com.physicsmap.app.data.local.ExamMessageEntity
import com.physicsmap.app.data.local.NodeProgressEntity
import com.physicsmap.app.data.model.BackupExamMessage
import com.physicsmap.app.data.model.CalibrationBackup
import com.physicsmap.app.data.model.GradingProposal
import com.physicsmap.app.data.model.CalibrationBackupNode
import com.physicsmap.app.data.model.DashboardMetrics
import com.physicsmap.app.data.model.DomainStats
import com.physicsmap.app.data.model.KnowledgeGraph
import com.physicsmap.app.data.model.MasteryLevel
import com.physicsmap.app.data.model.NodeProgress
import com.physicsmap.app.data.model.PhysicsNode
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

object GraphParser {
    val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
        encodeDefaults = true
    }

    fun parse(rawJson: String): KnowledgeGraph = json.decodeFromString<KnowledgeGraph>(rawJson)

    fun backup(
        graphVersion: String,
        progressMap: Map<String, NodeProgress>,
        nowMs: Long = System.currentTimeMillis(),
        messages: List<BackupExamMessage> = emptyList(),
    ) = CalibrationBackup(
        schemaVersion = 2,
        messages = messages,
        graphVersion = graphVersion,
        exportedAtEpochMs = nowMs,
        nodes = progressMap.values
            .sortedBy { it.nodeId }
            .map {
                CalibrationBackupNode(
                    nodeId = it.nodeId,
                    mastery = it.mastery,
                    isBlockingGap = it.isBlockingGap,
                    isFalseKnown = it.isFalseKnown,
                    falseKnownNote = it.falseKnownNote,
                    blockingGapNote = it.blockingGapNote,
                    lastCalibratedAt = it.lastCalibratedAt,
                    lastSummary = it.lastSummary,
                )
            },
    )

    fun formatBackupJson(graphVersion: String, progressMap: Map<String, NodeProgress>, nowMs: Long = System.currentTimeMillis()): String =
        json.encodeToString(backup(graphVersion, progressMap, nowMs))

    fun parseBackupJson(rawJson: String): CalibrationBackup = json.decodeFromString<CalibrationBackup>(rawJson)

    fun formatCalibrationLogMarkdown(
        graph: KnowledgeGraph,
        progressMap: Map<String, NodeProgress>,
        nowMs: Long = System.currentTimeMillis(),
    ): String {
        val dateFmt = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US)
        val today = dateFmt.format(Date(nowMs))
        val nodeIndex = graph.nodes.associateBy { it.id }

        val calibrated = progressMap.values.filter { it.mastery.isCalibrated }.sortedBy { it.nodeId }
        val blocking = progressMap.values.filter { it.isBlockingGap }.sortedBy { it.nodeId }
        val falseKnowns = progressMap.values.filter { it.isFalseKnown }.sortedBy { it.nodeId }

        return buildString {
            appendLine("# 现代理论物理知识边界校准日志 (Calibration Log)")
            appendLine()
            appendLine("> 导出时间：$today | 知识库版本：v${graph.version} | 已校准：${calibrated.size} / ${graph.nodes.size}")
            appendLine()
            appendLine("## 1. 领域平等统计总览")
            appendLine()
            appendLine("| 领域 | 已校准 / 总数 | P0 阻塞 | 伪熟练 |")
            appendLine("| :--- | :---: | :---: | :---: |")
            for (domain in graph.domains.sortedBy { it.order }) {
                val domainNodes = graph.nodes.filter { it.domainId == domain.id }
                val calCount = domainNodes.count { progressMap[it.id]?.mastery?.isCalibrated == true }
                val blkCount = domainNodes.count { progressMap[it.id]?.isBlockingGap == true }
                val fkCount = domainNodes.count { progressMap[it.id]?.isFalseKnown == true }
                appendLine("| ${domain.name} (${domain.englishName}) | $calCount / ${domainNodes.size} | $blkCount | $fkCount |")
            }
            appendLine()
            appendLine("## 2. P0 阻塞盲区 (Blocking Gaps)")
            appendLine()
            if (blocking.isEmpty()) {
                appendLine("- *当前无已标记阻塞盲区*")
            } else {
                for (p in blocking) {
                    val title = nodeIndex[p.nodeId]?.title.orEmpty()
                    val note = p.blockingGapNote.ifBlank { "待补齐前置依赖" }
                    appendLine("- **${p.nodeId}** $title — 等级 `${p.mastery.code}`：$note")
                }
            }
            appendLine()
            appendLine("## 3. 伪熟练档案 (False Knowns)")
            appendLine()
            if (falseKnowns.isEmpty()) {
                appendLine("- *当前无已标记伪熟练条目*")
            } else {
                for (p in falseKnowns) {
                    val title = nodeIndex[p.nodeId]?.title.orEmpty()
                    val note = p.falseKnownNote.ifBlank { "需重验定量推导" }
                    appendLine("- **${p.nodeId}** $title — $note")
                }
            }
            appendLine()
            appendLine("## 4. 已校准节点记录")
            appendLine()
            if (calibrated.isEmpty()) {
                appendLine("- *尚未开始校准*")
            } else {
                appendLine("| 节点 | 标题 | 等级 | 摘要 | 校准时间 |")
                appendLine("| :--- | :--- | :---: | :--- | :--- |")
                for (p in calibrated) {
                    val title = nodeIndex[p.nodeId]?.title.orEmpty()
                    val ts = if (p.lastCalibratedAt > 0L) dateFmt.format(Date(p.lastCalibratedAt)) else "-"
                    val summary = p.lastSummary.replace("\n", " ").ifBlank { "-" }
                    appendLine("| `${p.nodeId}` | $title | `${p.mastery.code}` | $summary | $ts |")
                }
            }
        }
    }
}

class KnowledgeRepository(
    private val context: Context,
    private val db: AppDatabase,
) {
    private val progressDao = db.nodeProgressDao()
    private val examMessageDao = db.examMessageDao()
    private val images = ExamImages(context)
    internal val backups = BackupStore(context, db, images) { graph.value }

    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    private val graphLock = Mutex()
    private val syncedFile: File
        get() = File(context.filesDir, "knowledge_graph_synced.json")

    private val _graph = MutableStateFlow(KnowledgeGraph())
    val graph: StateFlow<KnowledgeGraph> = _graph.asStateFlow()

    val progressMap: Flow<Map<String, NodeProgress>> = progressDao.observeAll().map { entities ->
        entities.associate { entity ->
            entity.nodeId to entity.toModel()
        }
    }

    val dashboardMetrics: Flow<DashboardMetrics> = combine(_graph, progressMap) { g, pMap ->
        computeMetrics(g, pMap)
    }

    suspend fun loadInitialGraph() = withContext(Dispatchers.IO) {
        graphLock.withLock {
            val bundled = context.assets.open("knowledge_graph.json")
                .bufferedReader(Charsets.UTF_8).use { GraphParser.parse(it.readText()) }
            val cached = runCatching {
                if (syncedFile.isFile && syncedFile.length() in 1..GraphFiles.MAX_SIZE) {
                    GraphFiles.readCandidate(syncedFile.readText(Charsets.UTF_8), bundled)
                } else null
            }.getOrNull()
            _graph.value = cached ?: bundled
        }
    }

    fun getNode(nodeId: String): PhysicsNode? = _graph.value.nodes.firstOrNull { it.id == nodeId }

    fun observeExamMessages(nodeId: String): Flow<List<ExamMessageEntity>> =
        examMessageDao.observeForNode(nodeId)

    suspend fun recentMessages(nodeId: String) = examMessageDao.getRecent(nodeId).asReversed()

    suspend fun saveExamMessage(entity: ExamMessageEntity, image: String? = null): Long = withContext(Dispatchers.IO) {
        if (image == null) return@withContext examMessageDao.insert(entity)
        val stored = images.save(image)
        try {
            examMessageDao.insert(entity.copy(imageUri = stored))
        } catch (e: Exception) {
            if (e !is CancellationException) images.remove(stored)
            throw e
        }
    }

    suspend fun applyGrading(messageId: Long, nodeId: String, proposal: GradingProposal) = db.withTransaction {
        if (examMessageDao.markGradingApplied(messageId, nodeId) == 0) return@withTransaction
        updateNodeMastery(
            nodeId, proposal.proposedLevel, proposal.isBlockingGap, proposal.isFalseKnown,
            proposal.falseKnownNote.ifBlank { null }, proposal.blockingGapNote.ifBlank { null },
            proposal.summary.ifBlank { null },
        )
    }

    suspend fun clearExamHistory(nodeId: String) = withContext(Dispatchers.IO) {
        val old = db.withTransaction {
            val uris = examMessageDao.getForNode(nodeId).mapNotNull { it.imageUri }
            examMessageDao.clearForNode(nodeId)
            uris
        }
        old.forEach(images::remove)
    }

    suspend fun updateNodeMastery(
        nodeId: String,
        mastery: MasteryLevel,
        isBlockingGap: Boolean? = null,
        isFalseKnown: Boolean? = null,
        falseKnownNote: String? = null,
        blockingGapNote: String? = null,
        summary: String? = null,
    ) = db.withTransaction {
        val existing = progressDao.getById(nodeId)
        val updated = NodeProgressEntity(
            nodeId = nodeId,
            masteryCode = mastery.name,
            isBlockingGap = isBlockingGap ?: existing?.isBlockingGap ?: false,
            isFalseKnown = isFalseKnown ?: existing?.isFalseKnown ?: false,
            falseKnownNote = falseKnownNote ?: existing?.falseKnownNote.orEmpty(),
            blockingGapNote = blockingGapNote ?: existing?.blockingGapNote.orEmpty(),
            lastCalibratedAt = if (mastery.isCalibrated) System.currentTimeMillis() else (existing?.lastCalibratedAt ?: 0L),
            lastSummary = summary ?: existing?.lastSummary.orEmpty(),
        )
        progressDao.upsert(updated)
    }

    suspend fun toggleBlockingGap(nodeId: String, enabled: Boolean, note: String? = null) = db.withTransaction {
        val existing = progressDao.getById(nodeId) ?: NodeProgressEntity(nodeId = nodeId)
        progressDao.upsert(
            existing.copy(
                isBlockingGap = enabled,
                blockingGapNote = note ?: existing.blockingGapNote,
            )
        )
    }

    suspend fun toggleFalseKnown(nodeId: String, enabled: Boolean, note: String? = null) = db.withTransaction {
        val existing = progressDao.getById(nodeId) ?: NodeProgressEntity(nodeId = nodeId)
        progressDao.upsert(
            existing.copy(
                isFalseKnown = enabled,
                falseKnownNote = note ?: existing.falseKnownNote,
            )
        )
    }

    suspend fun exportCalibrationLogMarkdown(): String = withContext(Dispatchers.IO) {
        val map = progressDao.getAll().associate { it.nodeId to it.toModel() }
        GraphParser.formatCalibrationLogMarkdown(_graph.value, map)
    }

    suspend fun syncFromGitHub(): Result<Int> = withContext(Dispatchers.IO) {
        graphLock.withLock {
            try {
                val request = Request.Builder().url(GITHUB_GRAPH_URL).header("Accept", "application/json").build()
                val body = httpClient.newCall(request).execute().use { resp ->
                    check(resp.isSuccessful) { "图谱下载失败（${resp.code}）" }
                    val source = checkNotNull(resp.body).source()
                    require(!source.request(GraphFiles.MAX_SIZE + 1)) { "图谱文件过大" }
                    source.readUtf8()
                }
                Result.success(installGraph(body))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    internal fun installGraph(body: String): Int {
        val parsed = GraphFiles.readCandidate(body, _graph.value)
        GraphFiles.replace(syncedFile, body)
        _graph.value = parsed
        return parsed.nodes.size
    }

    companion object {
        const val GITHUB_GRAPH_URL =
            "https://raw.githubusercontent.com/nicholashyang/physics-knowledge-map/master/android/app/src/main/assets/knowledge_graph.json"

        fun computeMetrics(
            graph: KnowledgeGraph,
            progressMap: Map<String, NodeProgress>,
        ): DashboardMetrics {
            val nodes = graph.nodes
            val counts = MasteryLevel.entries.associateWith { 0 }.toMutableMap()
            var calibrated = 0
            var core = 0
            var branch = 0
            var iface = 0
            var blocking = 0
            var falseKnown = 0

            for (node in nodes) {
                when (node.tier) {
                    "core" -> core++
                    "branch" -> branch++
                    "interface" -> iface++
                }
                val p = progressMap[node.id]
                val level = p?.mastery ?: MasteryLevel.UNTESTED
                counts[level] = (counts[level] ?: 0) + 1
                if (level.isCalibrated) calibrated++
                if (p?.isBlockingGap == true) blocking++
                if (p?.isFalseKnown == true) falseKnown++
            }

            val domainStats = graph.domains
                .sortedBy { it.order }
                .map { domain ->
                    val dNodes = nodes.filter { it.domainId == domain.id }
                    DomainStats(
                        domain = domain,
                        totalCount = dNodes.size,
                        calibratedCount = dNodes.count { progressMap[it.id]?.mastery?.isCalibrated == true },
                        blockingCount = dNodes.count { progressMap[it.id]?.isBlockingGap == true },
                        falseKnownCount = dNodes.count { progressMap[it.id]?.isFalseKnown == true },
                        l3PlusCount = dNodes.count {
                            val lv = progressMap[it.id]?.mastery
                            lv == MasteryLevel.L3 || lv == MasteryLevel.L4
                        },
                    )
                }

            return DashboardMetrics(
                totalNodes = nodes.size,
                calibratedNodes = calibrated,
                coreCount = core,
                branchCount = branch,
                interfaceCount = iface,
                blockingGapCount = blocking,
                falseKnownCount = falseKnown,
                levelCounts = counts,
                domainStats = domainStats,
            )
        }
    }
}

internal fun NodeProgressEntity.toModel() = NodeProgress(
    nodeId = nodeId,
    mastery = MasteryLevel.fromCode(masteryCode),
    isBlockingGap = isBlockingGap,
    isFalseKnown = isFalseKnown,
    falseKnownNote = falseKnownNote,
    blockingGapNote = blockingGapNote,
    lastCalibratedAt = lastCalibratedAt,
    lastSummary = lastSummary,
)
