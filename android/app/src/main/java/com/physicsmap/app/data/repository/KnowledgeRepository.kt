package com.physicsmap.app.data.repository

import android.content.Context
import com.physicsmap.app.data.local.ExamMessageDao
import com.physicsmap.app.data.local.ExamMessageEntity
import com.physicsmap.app.data.local.NodeProgressDao
import com.physicsmap.app.data.local.NodeProgressEntity
import com.physicsmap.app.data.model.CalibrationBackup
import com.physicsmap.app.data.model.CalibrationBackupNode
import com.physicsmap.app.data.model.DashboardMetrics
import com.physicsmap.app.data.model.DomainStats
import com.physicsmap.app.data.model.KnowledgeGraph
import com.physicsmap.app.data.model.MasteryLevel
import com.physicsmap.app.data.model.NodeProgress
import com.physicsmap.app.data.model.PhysicsNode
import kotlinx.coroutines.Dispatchers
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

    fun formatBackupJson(graphVersion: String, progressMap: Map<String, NodeProgress>, nowMs: Long = System.currentTimeMillis()): String {
        val backup = CalibrationBackup(
            schemaVersion = 1,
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
        return json.encodeToString(backup)
    }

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
    private val progressDao: NodeProgressDao,
    private val examMessageDao: ExamMessageDao,
) {
    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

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
        val loaded = runCatching {
            if (syncedFile.exists()) {
                GraphParser.parse(syncedFile.readText(Charsets.UTF_8))
                    .takeIf { it.nodes.isNotEmpty() && it.domains.size == 7 }
            } else {
                null
            }
        }.getOrNull()

        val finalGraph = loaded ?: run {
            val assetText = context.assets.open("knowledge_graph.json")
                .bufferedReader(Charsets.UTF_8)
                .use { it.readText() }
            GraphParser.parse(assetText)
        }
        _graph.value = finalGraph
    }

    fun getNode(nodeId: String): PhysicsNode? = _graph.value.nodes.firstOrNull { it.id == nodeId }

    fun observeExamMessages(nodeId: String): Flow<List<ExamMessageEntity>> =
        examMessageDao.observeForNode(nodeId)

    suspend fun getExamMessages(nodeId: String): List<ExamMessageEntity> =
        examMessageDao.getForNode(nodeId)

    suspend fun saveExamMessage(entity: ExamMessageEntity): Long = examMessageDao.insert(entity)

    suspend fun markGradingApplied(messageId: Long) = examMessageDao.markGradingApplied(messageId)

    suspend fun clearExamHistory(nodeId: String) = examMessageDao.clearForNode(nodeId)

    suspend fun updateNodeMastery(
        nodeId: String,
        mastery: MasteryLevel,
        isBlockingGap: Boolean? = null,
        isFalseKnown: Boolean? = null,
        falseKnownNote: String? = null,
        blockingGapNote: String? = null,
        summary: String? = null,
    ) {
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

    suspend fun toggleBlockingGap(nodeId: String, enabled: Boolean, note: String? = null) {
        val existing = progressDao.getById(nodeId) ?: NodeProgressEntity(nodeId = nodeId)
        progressDao.upsert(
            existing.copy(
                isBlockingGap = enabled,
                blockingGapNote = note ?: existing.blockingGapNote,
            )
        )
    }

    suspend fun toggleFalseKnown(nodeId: String, enabled: Boolean, note: String? = null) {
        val existing = progressDao.getById(nodeId) ?: NodeProgressEntity(nodeId = nodeId)
        progressDao.upsert(
            existing.copy(
                isFalseKnown = enabled,
                falseKnownNote = note ?: existing.falseKnownNote,
            )
        )
    }

    suspend fun exportBackupJson(): String = withContext(Dispatchers.IO) {
        val map = progressDao.getAll().associate { it.nodeId to it.toModel() }
        GraphParser.formatBackupJson(_graph.value.version, map)
    }

    suspend fun exportCalibrationLogMarkdown(): String = withContext(Dispatchers.IO) {
        val map = progressDao.getAll().associate { it.nodeId to it.toModel() }
        GraphParser.formatCalibrationLogMarkdown(_graph.value, map)
    }

    suspend fun importBackupJson(rawJson: String): Result<Int> = withContext(Dispatchers.IO) {
        runCatching {
            val backup = GraphParser.parseBackupJson(rawJson)
            val entities = backup.nodes.map {
                NodeProgressEntity(
                    nodeId = it.nodeId,
                    masteryCode = it.mastery.name,
                    isBlockingGap = it.isBlockingGap,
                    isFalseKnown = it.isFalseKnown,
                    falseKnownNote = it.falseKnownNote,
                    blockingGapNote = it.blockingGapNote,
                    lastCalibratedAt = it.lastCalibratedAt,
                    lastSummary = it.lastSummary,
                )
            }
            progressDao.upsertAll(entities)
            entities.size
        }
    }

    suspend fun syncFromGitHub(): Result<Int> = withContext(Dispatchers.IO) {
        runCatching {
            val request = Request.Builder()
                .url(GITHUB_GRAPH_URL)
                .header("Accept", "application/json")
                .build()
            val body = httpClient.newCall(request).execute().use { resp ->
                if (!resp.isSuccessful) error("HTTP ${resp.code}")
                resp.body?.string() ?: error("Empty response")
            }
            val parsed = GraphParser.parse(body)
            require(parsed.nodes.isNotEmpty() && parsed.domains.isNotEmpty()) {
                "Invalid knowledge_graph.json schema"
            }
            val tmpFile = File(context.filesDir, "knowledge_graph_synced.tmp")
            tmpFile.writeText(body, Charsets.UTF_8)
            tmpFile.renameTo(syncedFile)
            _graph.value = parsed
            parsed.nodes.size
        }
    }

    private fun NodeProgressEntity.toModel() = NodeProgress(
        nodeId = nodeId,
        mastery = MasteryLevel.fromCode(masteryCode),
        isBlockingGap = isBlockingGap,
        isFalseKnown = isFalseKnown,
        falseKnownNote = falseKnownNote,
        blockingGapNote = blockingGapNote,
        lastCalibratedAt = lastCalibratedAt,
        lastSummary = lastSummary,
    )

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
