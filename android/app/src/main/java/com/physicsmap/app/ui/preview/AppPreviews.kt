package com.physicsmap.app.ui.preview

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.physicsmap.app.ai.ProviderConfig
import com.physicsmap.app.viewmodel.ProviderState
import com.physicsmap.app.data.local.ExamMessageEntity
import com.physicsmap.app.data.model.ConceptualBridge
import com.physicsmap.app.data.model.ConnectionTestResult
import com.physicsmap.app.data.model.DashboardMetrics
import com.physicsmap.app.data.model.DomainStats
import com.physicsmap.app.data.model.MasteryLevel
import com.physicsmap.app.data.model.NodeCheckpoints
import com.physicsmap.app.data.model.NodeProgress
import com.physicsmap.app.data.model.OralExamTier
import com.physicsmap.app.data.model.PhysicsDomain
import com.physicsmap.app.data.model.PhysicsNode
import com.physicsmap.app.data.model.ThemeMode
import com.physicsmap.app.ui.screens.DashboardScreen
import com.physicsmap.app.ui.screens.KnowledgeMapScreen
import com.physicsmap.app.ui.screens.MapFilterState
import com.physicsmap.app.ui.screens.NodeDetailScreen
import com.physicsmap.app.ui.screens.OralExaminerScreen
import com.physicsmap.app.ui.screens.SettingsScreen
import com.physicsmap.app.ui.theme.LocalHardwareColors
import com.physicsmap.app.ui.theme.PhysicsKnowledgeMapTheme
import com.physicsmap.app.ui.windowLayout

private val previewDomains = listOf(
    PhysicsDomain("01_Foundations", "公共数学物理与高阶底座", "Foundations", "F", 1),
    PhysicsDomain("02_HEP_PH_QCD", "强相互作用、核物理与 QCD", "HEP-PH QCD", "QCD", 2),
    PhysicsDomain("03_HEP_PH_EW_BSM", "电弱、味、粒子导论与 BSM", "EW & BSM", "EW", 3),
    PhysicsDomain("04_HEP_TH_Formal", "经典/形式场论、弦论与量子引力", "HEP-TH Formal", "TH", 4),
    PhysicsDomain("05_Gravity_Cosmology", "经典天体、广义相对论与宇宙学", "Gravity & Cosmology", "COS", 5),
    PhysicsDomain("06_Condensed_Matter", "固体物理、凝聚态与量子多体", "Condensed Matter", "CM", 6),
    PhysicsDomain("07_Quantum_Physics", "量子力学、原子激光与量子信息", "Quantum Physics", "QP", 7),
)

private val previewMetrics = DashboardMetrics(
    totalNodes = 340,
    calibratedNodes = 48,
    coreCount = 176,
    branchCount = 130,
    interfaceCount = 34,
    blockingGapCount = 3,
    falseKnownCount = 5,
    levelCounts = mapOf(
        MasteryLevel.UNTESTED to 292,
        MasteryLevel.L0 to 4,
        MasteryLevel.L1 to 9,
        MasteryLevel.L2 to 15,
        MasteryLevel.L3 to 14,
        MasteryLevel.L4 to 6,
    ),
    domainStats = listOf(
        DomainStats(previewDomains[0], 68, 12, 1, 2, 5),
        DomainStats(previewDomains[1], 52, 8, 1, 1, 4),
        DomainStats(previewDomains[2], 42, 6, 0, 1, 2),
        DomainStats(previewDomains[3], 46, 5, 1, 0, 2),
        DomainStats(previewDomains[4], 44, 6, 0, 1, 2),
        DomainStats(previewDomains[5], 42, 5, 0, 0, 3),
        DomainStats(previewDomains[6], 46, 6, 0, 0, 2),
    ),
)

private val previewF14 = PhysicsNode(
    id = "F1.4",
    domainId = "01_Foundations",
    moduleId = "F1",
    title = "维数正规化与紫外重整化",
    tier = "core",
    tierLabel = "[核心必通]",
    targetLevel = "L3",
    prerequisites = listOf("F1.2", "F1.3"),
    unlocks = listOf("F1.5", "F3.5", "QCD1.1", "EW1.2", "TH1.2", "CM3.1"),
    coreTopics = listOf(
        "DimReg 代数 (\$d = 4 - 2\\epsilon\$) 与 \$\\mu^{2\\epsilon}\$ 引入",
        "减除方案：\$\\text{MS}\$, \$\\overline{\\text{MS}}\$, OS 与 MOM",
        "RGE 方程：\$\\beta(\\alpha_s)\$ 与夸克质量反常维度 \$\\gamma_m\$",
    ),
    checkpoints = NodeCheckpoints(
        l2 = "能区分残余重整化标度依赖与理论本身的标度无关性。",
        l3 = "合上书手算 QCD 单圈 \$Z_2, Z_3, Z_1\$ 与 \$\\beta_0\$。",
        l4 = "能处理两圈算符混合与消逝算符效应。",
    ),
    falseKnownTraps = listOf(
        "混用 UV 的 \$\\epsilon_{\\text{UV}}\$ 与 IR 的 \$\\epsilon_{\\text{IR}}\$。",
    ),
    references = listOf("Collins, Renormalization", "Peskin & Schroeder, Ch. 10, 12, 16, 18"),
)

private val previewNodes = listOf(
    previewF14,
    PhysicsNode("F1.2", "01_Foundations", "F1", "正则量子化与路径积分", unlocks = listOf("F1.4", "F1.3")),
    PhysicsNode("F1.3", "01_Foundations", "F1", "微扰论与费曼规则", prerequisites = listOf("F1.2"), unlocks = listOf("F1.4", "QCD1.1")),
    PhysicsNode("F1.5", "01_Foundations", "F1", "对称性与 Ward-Takahashi 恒等式", prerequisites = listOf("F1.4")),
    PhysicsNode("F3.5", "01_Foundations", "F3", "有效场论与重整化群", prerequisites = listOf("F1.4"), unlocks = listOf("QCD3.1")),
    PhysicsNode("QCD1.1", "02_HEP_PH_QCD", "QCD1", "非阿贝尔规范群与拉氏量", prerequisites = listOf("F1.4", "F1.3"), unlocks = listOf("QCD3.1")),
    PhysicsNode("QCD3.1", "02_HEP_PH_QCD", "QCD3", "渐近自由与跑动耦合", prerequisites = listOf("QCD1.1", "F3.5")),
    PhysicsNode("EW1.2", "03_HEP_PH_EW_BSM", "EW1", "Higgs 机制与自发破缺", prerequisites = listOf("F1.4")),
    PhysicsNode("TH1.2", "04_HEP_TH_Formal", "TH1", "共形场论与中心荷", prerequisites = listOf("F1.4")),
    PhysicsNode("CM3.1", "06_Condensed_Matter", "CM3", "临界现象与 Wilson RG", prerequisites = listOf("F1.4")),
    PhysicsNode("QP1.1", "07_Quantum_Physics", "QP1", "量子态与密度矩阵", unlocks = listOf("TH1.2")),
)

private val previewProgress = mapOf(
    "F1.4" to NodeProgress("F1.4", MasteryLevel.L2, isFalseKnown = true),
    "F1.2" to NodeProgress("F1.2", MasteryLevel.L4),
    "F1.3" to NodeProgress("F1.3", MasteryLevel.L3),
    "F1.5" to NodeProgress("F1.5", MasteryLevel.L1),
    "QCD1.1" to NodeProgress("QCD1.1", MasteryLevel.L3),
    "CM3.1" to NodeProgress("CM3.1", MasteryLevel.L2),
    "EW1.2" to NodeProgress("EW1.2", MasteryLevel.UNTESTED, isBlockingGap = true),
)

private val previewBridges = listOf(
    ConceptualBridge("B1", "桥梁 1 · 重整化群与有效场论 (RG & EFT)", listOf("F3.5", "QCD3.1", "CM3.1")),
)

@Composable
private fun previewSplit() = with(LocalConfiguration.current) {
    windowLayout(screenWidthDp.dp, screenHeightDp.dp, null).split
}

@Preview(name = "Dashboard (Unfolded)", widthDp = 720, heightDp = 840, showBackground = true)
@Preview(name = "1. Dashboard (Light Chassis)", widthDp = 390, heightDp = 884, showBackground = true)
@Composable
fun DashboardLightPreview() {
    PhysicsKnowledgeMapTheme(ThemeMode.LIGHT_CHASSIS) {
        DashboardScreen(previewMetrics, {}, {}, {}, {}, wide = previewSplit() != null)
    }
}

@Preview(name = "6. Dashboard (Nothing Dark)", widthDp = 390, heightDp = 884, showBackground = true)
@Composable
fun DashboardDarkPreview() {
    PhysicsKnowledgeMapTheme(ThemeMode.NOTHING_DARK) {
        DashboardScreen(previewMetrics, {}, {}, {}, {})
    }
}

@Preview(name = "Knowledge Map (Unfolded)", widthDp = 720, heightDp = 840, showBackground = true)
@Preview(name = "2. Knowledge Map (Domains)", widthDp = 390, heightDp = 884, showBackground = true)
@Composable
fun KnowledgeMapPreview() {
    PhysicsKnowledgeMapTheme(ThemeMode.LIGHT_CHASSIS) {
        val split = previewSplit()
        KnowledgeMapScreen(
            modifier = Modifier.background(LocalHardwareColors.current.chassisBackground),
            domains = previewDomains,
            modules = emptyList(),
            allNodes = previewNodes,
            progressMap = previewProgress,
            focusedNodeId = "F1.4",
            filter = MapFilterState(isListMode = split != null),
            onFilterChange = {},
            onSelectNode = {},
            onOpenNodeDetail = {},
            split = split,
            readingPath = emptyList(),
            onCloseNode = {},
            detail = { node, back -> PreviewDetail(node, back) },
        )
    }
}

@Preview(name = "3. Node Detail (F1.4)", widthDp = 390, heightDp = 884, showBackground = true)
@Composable
fun NodeDetailF14Preview() {
    PhysicsKnowledgeMapTheme(ThemeMode.LIGHT_CHASSIS) {
        PreviewDetail(previewF14) {}
    }
}

@Composable
private fun PreviewDetail(node: PhysicsNode, onBack: (() -> Unit)?) {
    NodeDetailScreen(
        node = node,
        progress = previewProgress[node.id] ?: NodeProgress(node.id),
        progressMap = previewProgress,
        bridges = previewBridges,
        onBack = onBack,
        onJumpToNode = {},
        onSetMastery = {},
        onToggleBlocking = {},
        onToggleFalseKnown = {},
        onStartOralExam = {},
    )
}

@Preview(name = "4. Oral Examiner (F1.4)", widthDp = 390, heightDp = 884, showBackground = true)
@Composable
fun OralExaminerPreview() {
    val msgs = listOf(
        ExamMessageEntity(
            id = 1,
            nodeId = "F1.4",
            role = "assistant",
            content = "为什么无标度积分 \$\\int \\frac{d^d k}{(2\\pi)^d} \\frac{1}{k^4} = 0\$ 不代表不存在发散？",
            tierCode = "L2",
            gradingJson = """{"proposedLevel":"L3","isBlockingGap":false,"isFalseKnown":true,"falseKnownNote":"UV/IR 极点抵消混淆","summary":"已能写出单圈 β₀，需区分 ε_UV 与 ε_IR"}""",
        ),
    )
    PhysicsKnowledgeMapTheme(ThemeMode.LIGHT_CHASSIS) {
        OralExaminerScreen(
            node = previewF14,
            currentLevel = MasteryLevel.L2,
            activeModelName = "gemini-4-hydrogen",
            activeTier = OralExamTier.L2_DERIVATION,
            messages = msgs,
            streamingText = "",
            isStreaming = false,
            errorBanner = null,
            onBack = {},
            onTierChange = {},
            onSendMessage = { _, _ -> true },
            onStopStreaming = {},
            onApplyGrading = { _, _ -> },
            onClearHistory = {},
        )
    }
}

@Preview(name = "Settings (Unfolded)", widthDp = 840, heightDp = 760, showBackground = true)
@Preview(name = "5. Settings (BYOK & Sync)", widthDp = 390, heightDp = 884, showBackground = true)
@Composable
fun SettingsPreview() {
    val profiles = ProviderConfig.defaults()
    PhysicsKnowledgeMapTheme(ThemeMode.LIGHT_CHASSIS) {
        SettingsScreen(
            modifier = Modifier.background(LocalHardwareColors.current.chassisBackground),
            split = previewSplit(),
            update = com.physicsmap.app.update.UpdateState(automatic = true),
            onAutomaticUpdate = {},
            onCheckUpdate = {},
            onOpenReleases = {},
            observeUsage = { kotlinx.coroutines.flow.flowOf(com.physicsmap.app.viewmodel.UsageReport(emptyList())) },
            onClearUsage = {},
            themeMode = ThemeMode.LIGHT_CHASSIS,
            provider = ProviderState(profiles, profiles.first(), "demo", encrypted = true,
                result = ConnectionTestResult(true, 184L, "已收到模型回复 · 184 ms")),
            onChooseProtocol = {},
            onChangeKey = { _, _ -> },
            onConfirmLegacy = {},
            transfer = com.physicsmap.app.viewmodel.DataTransferState(),
            onImportJson = {},
            onDecideRestore = {},
            totalNodes = 340,
            onThemeChange = {},
            onSelectProfile = {},
            onCreateProfile = {},
            onDeleteProfile = {},
            onUpdateProfile = {},
            onTestConnection = {},
            onExportJson = {},
            onExportMarkdown = {},
            onSyncGitHub = {},
        )
    }
}
