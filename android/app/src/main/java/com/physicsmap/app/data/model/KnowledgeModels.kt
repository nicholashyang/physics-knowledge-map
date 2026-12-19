package com.physicsmap.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class KnowledgeGraph(
    val version: String = "4.0",
    val generatedAt: String = "",
    val stats: GraphStats = GraphStats(),
    val domains: List<PhysicsDomain> = emptyList(),
    val modules: List<PhysicsModule> = emptyList(),
    val nodes: List<PhysicsNode> = emptyList(),
    val bridges: List<ConceptualBridge> = emptyList(),
)

@Serializable
data class GraphStats(
    val totalDomains: Int = 0,
    val totalModules: Int = 0,
    val totalNodes: Int = 0,
    val coreCount: Int = 0,
    val branchCount: Int = 0,
    val interfaceCount: Int = 0,
    val totalBridges: Int = 0,
)

@Serializable
data class PhysicsDomain(
    val id: String,
    val name: String,
    val englishName: String,
    val prefix: String,
    val order: Int,
    val moduleIds: List<String> = emptyList(),
)

@Serializable
data class PhysicsModule(
    val id: String,
    val domainId: String,
    val title: String,
    val filePath: String = "",
    val nodeIds: List<String> = emptyList(),
)

@Serializable
data class PhysicsNode(
    val id: String,
    val domainId: String,
    val moduleId: String,
    val title: String,
    val tier: String = "core",
    val tierLabel: String = "[核心必通]",
    val targetLevel: String = "L3",
    val prerequisites: List<String> = emptyList(),
    val unlocks: List<String> = emptyList(),
    val coreTopics: List<String> = emptyList(),
    val checkpoints: NodeCheckpoints = NodeCheckpoints(),
    val falseKnownTraps: List<String> = emptyList(),
    val references: List<String> = emptyList(),
    val rawMarkdown: String = "",
)

@Serializable
data class NodeCheckpoints(
    val l2: String = "",
    val l3: String = "",
    val l4: String = "",
)

@Serializable
data class ConceptualBridge(
    val id: String,
    val title: String,
    val nodeIds: List<String> = emptyList(),
)

@Serializable
enum class MasteryLevel(
    val code: String,
    val shortLabel: String,
    val ringSegments: Int,
    val isCalibrated: Boolean,
) {
    UNTESTED("待测", "待测", 0, false),
    L0("L0", "L0", 0, true),
    L1("L1", "L1", 1, true),
    L2("L2", "L2", 2, true),
    L3("L3", "L3", 3, true),
    L4("L4", "L4", 4, true);

    companion object {
        fun fromCode(raw: String?): MasteryLevel {
            val normalized = raw?.trim()?.uppercase() ?: return UNTESTED
            return entries.firstOrNull {
                it.name == normalized || it.code.uppercase() == normalized
            } ?: UNTESTED
        }
    }
}

@Serializable
enum class ThemeMode(val label: String) {
    LIGHT_CHASSIS("浅灰机身"),
    NOTHING_DARK("Nothing Dark"),
    SYSTEM("跟随系统"),
}

@Serializable
enum class AiProviderProtocol(
    val displayName: String,
    val shortCode: String,
    val defaultBaseUrl: String,
    val defaultModel: String,
    val presetModels: List<String>,
) {
    OPENAI(
        displayName = "OpenAI 官方",
        shortCode = "OpenAI",
        defaultBaseUrl = "https://api.openai.com/v1",
        defaultModel = "gpt-6-luna",
        presetModels = listOf("gpt-6-luna", "gpt-5.4-mini", "gpt-6.2-sol"),
    ),
    GOOGLE_GEMINI(
        displayName = "Google Gemini",
        shortCode = "Gemini",
        defaultBaseUrl = "https://generativelanguage.googleapis.com/v1beta",
        defaultModel = "gemini-4-hydrogen",
        presetModels = listOf(
            "gemini-4-hydrogen",
            "gemini-4-carbon",
            "gemini-4-neon",
        ),
    ),
    ANTHROPIC_CLAUDE(
        displayName = "Claude",
        shortCode = "Claude",
        defaultBaseUrl = "https://api.anthropic.com/v1",
        defaultModel = "claude-sonnet-5-5",
        presetModels = listOf("claude-sonnet-5-5", "claude-haiku-5-5", "claude-opus-5-5"),
    ),
    OPENAI_COMPATIBLE(
        displayName = "自定义兼容服务",
        shortCode = "兼容",
        defaultBaseUrl = "",
        defaultModel = "",
        presetModels = emptyList(),
    ),
}

@Serializable
enum class OpenAiEndpoint(val path: String, val label: String) {
    CHAT("chat/completions", "Chat Completions"),
    RESPONSES("responses", "Responses"),
}

@Serializable
data class AiProviderProfile(
    val id: String,
    val name: String,
    val protocol: AiProviderProtocol,
    val baseUrl: String,
    val model: String,
    val endpoint: OpenAiEndpoint = OpenAiEndpoint.CHAT,
    // An absent entry leaves the model's default untouched, including on older profiles.
    val reasoningEfforts: Map<String, ReasoningEffort> = emptyMap(),
    val customRates: Map<String, TokenRates> = emptyMap(),
    val requestStreamUsage: Boolean = false,
)

@Serializable
enum class ReasoningEffort(val label: String) {
    NONE("关闭"), LOW("低"), MEDIUM("中"), HIGH("高"), XHIGH("超高"), MAX("最大"),
}

@Serializable
enum class OralExamTier(
    val code: String,
    val label: String,
    val promptGoal: String,
) {
    L1_CONCEPT("L1", "概念定位", "考察物理图像、对称性、定义边界与直觉量纲估算"),
    L2_DERIVATION("L2", "定量推导", "要求合上书完成核心方程、系数、符号与关键步骤的定量推导"),
    L3_BOUNDARY("L3", "边界与极限", "追问适用极限、反常/发散陷阱、高阶修正与跨领域联系"),
}

@Serializable
data class GradingProposal(
    val proposedLevel: MasteryLevel,
    val falseKnownNote: String = "",
    val blockingGapNote: String = "",
    val summary: String = "",
    val isBlockingGap: Boolean = false,
    val isFalseKnown: Boolean = false,
)

data class NodeProgress(
    val nodeId: String,
    val mastery: MasteryLevel = MasteryLevel.UNTESTED,
    val isBlockingGap: Boolean = false,
    val isFalseKnown: Boolean = false,
    val falseKnownNote: String = "",
    val blockingGapNote: String = "",
    val lastCalibratedAt: Long = 0L,
    val lastSummary: String = "",
)

data class DomainStats(
    val domain: PhysicsDomain,
    val totalCount: Int,
    val calibratedCount: Int,
    val blockingCount: Int,
    val falseKnownCount: Int,
    val l3PlusCount: Int,
)

data class DashboardMetrics(
    val totalNodes: Int = 0,
    val calibratedNodes: Int = 0,
    val coreCount: Int = 0,
    val branchCount: Int = 0,
    val interfaceCount: Int = 0,
    val blockingGapCount: Int = 0,
    val falseKnownCount: Int = 0,
    val levelCounts: Map<MasteryLevel, Int> = emptyMap(),
    val domainStats: List<DomainStats> = emptyList(),
)

@Serializable
data class CalibrationBackupNode(
    val nodeId: String,
    val mastery: MasteryLevel,
    val isBlockingGap: Boolean = false,
    val isFalseKnown: Boolean = false,
    val falseKnownNote: String = "",
    val blockingGapNote: String = "",
    val lastCalibratedAt: Long = 0L,
    val lastSummary: String = "",
)

@Serializable
data class CalibrationBackup(
    val schemaVersion: Int = 1,
    val graphVersion: String = "4.0",
    val exportedAtEpochMs: Long = 0L,
    val nodes: List<CalibrationBackupNode>,
    val messages: List<BackupExamMessage> = emptyList(),
)

@Serializable
data class BackupExamMessage(
    val nodeId: String,
    val role: String,
    val content: String,
    val timestamp: Long,
    val tierCode: String,
    val grading: GradingProposal? = null,
    val gradingApplied: Boolean = false,
    val imageBase64Jpeg: String? = null,
    val imageMissing: Boolean = false,
)

data class ConnectionTestResult(
    val ok: Boolean,
    val latencyMs: Long,
    val message: String,
)
