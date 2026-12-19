package com.physicsmap.app

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Hub
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.physicsmap.app.data.model.MasteryLevel
import com.physicsmap.app.data.model.NodeProgress
import com.physicsmap.app.ui.components.LedDot
import com.physicsmap.app.ui.screens.DashboardScreen
import com.physicsmap.app.ui.screens.KnowledgeMapScreen
import com.physicsmap.app.ui.screens.MapFilterState
import com.physicsmap.app.ui.screens.NodeDetailScreen
import com.physicsmap.app.ui.screens.OralExaminerScreen
import com.physicsmap.app.ui.screens.SettingsScreen
import com.physicsmap.app.ui.theme.LocalHardwareColors
import com.physicsmap.app.ui.theme.PhysicsKnowledgeMapTheme
import com.physicsmap.app.viewmodel.AppViewModel
import kotlinx.coroutines.launch
import java.io.File

class MainActivity : ComponentActivity() {

    private val vm: AppViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val themeMode by vm.themeMode.collectAsState()
            PhysicsKnowledgeMapTheme(themeMode = themeMode) {
                PhysicsMapApp(
                    vm = vm,
                    onExportJson = { shareExport("physics_calibration_backup.json", "application/json") { vm.repository.exportBackupJson() } },
                    onExportMarkdown = { shareExport("99_Calibration_Log.md", "text/markdown") { vm.repository.exportCalibrationLogMarkdown() } },
                )
            }
        }
    }

    private fun shareExport(fileName: String, mimeType: String, contentProvider: suspend () -> String) {
        lifecycleScope.launch {
            runCatching {
                val text = contentProvider()
                val dir = File(filesDir, "exports").apply { mkdirs() }
                val file = File(dir, fileName)
                file.writeText(text, Charsets.UTF_8)
                val uri = FileProvider.getUriForFile(this@MainActivity, "$packageName.fileprovider", file)
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = mimeType
                    putExtra(Intent.EXTRA_STREAM, uri)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                startActivity(Intent.createChooser(intent, "导出 $fileName"))
            }.onFailure { err ->
                Toast.makeText(this@MainActivity, "导出失败: ${err.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

private enum class BottomTab(val route: String, val label: String, val icon: ImageVector) {
    DASHBOARD("dashboard", "总览", Icons.Rounded.Dashboard),
    MAP("map", "图谱", Icons.Rounded.Hub),
    EXAM("exam/{nodeId}", "口试", Icons.Rounded.GraphicEq),
    SETTINGS("settings", "设置", Icons.Rounded.Tune),
}

@Composable
private fun PhysicsMapApp(
    vm: AppViewModel,
    onExportJson: () -> Unit,
    onExportMarkdown: () -> Unit,
) {
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route ?: "dashboard"

    val graph by vm.graph.collectAsState()
    val progressMap by vm.progressMap.collectAsState()
    val metrics by vm.metrics.collectAsState()
    val themeMode by vm.themeMode.collectAsState()
    val focusedNodeId by vm.focusedNodeId.collectAsState()
    val mapFilter by vm.mapFilter.collectAsState()
    val activeTier by vm.activeExamTier.collectAsState()
    val profiles by vm.profiles.collectAsState()
    val activeProfileId by vm.activeProfileId.collectAsState()
    val activeApiKey by vm.activeApiKey.collectAsState()
    val streamingText by vm.streamingText.collectAsState()
    val isStreaming by vm.isStreaming.collectAsState()
    val examError by vm.examError.collectAsState()
    val testResult by vm.testResult.collectAsState()
    val isTesting by vm.isTesting.collectAsState()
    val syncStatus by vm.syncStatus.collectAsState()

    val showBottomBar = currentRoute in setOf("dashboard", "map", "settings")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LocalHardwareColors.current.chassisBackground)
            .statusBarsPadding(),
    ) {
        NavHost(
            navController = navController,
            startDestination = "dashboard",
            modifier = Modifier.fillMaxSize(),
        ) {
            composable("dashboard") {
                DashboardScreen(
                    metrics = metrics,
                    onSearchClick = {
                        vm.updateMapFilter(MapFilterState(isListMode = false))
                        navController.navigate("map") { launchSingleTop = true }
                    },
                    onDomainClick = { domainId ->
                        vm.updateMapFilter(MapFilterState(selectedDomainId = domainId))
                        graph.nodes.firstOrNull { it.domainId == domainId }?.let { vm.selectNode(it.id) }
                        navController.navigate("map") { launchSingleTop = true }
                    },
                    onBlockingGapsClick = {
                        vm.updateMapFilter(MapFilterState(statusFilter = "BLOCKING", isListMode = true))
                        navController.navigate("map") { launchSingleTop = true }
                    },
                    onFalseKnownsClick = {
                        vm.updateMapFilter(MapFilterState(statusFilter = "FALSE_KNOWN", isListMode = true))
                        navController.navigate("map") { launchSingleTop = true }
                    },
                    onBridgesClick = {
                        vm.updateMapFilter(MapFilterState(selectedTier = "interface", isListMode = false))
                        navController.navigate("map") { launchSingleTop = true }
                    },
                )
            }

            composable("map") {
                KnowledgeMapScreen(
                    domains = graph.domains,
                    allNodes = graph.nodes,
                    bridges = graph.bridges,
                    progressMap = progressMap,
                    focusedNodeId = focusedNodeId,
                    filter = mapFilter,
                    onFilterChange = vm::updateMapFilter,
                    onSelectNode = vm::selectNode,
                    onOpenNodeDetail = { id ->
                        vm.selectNode(id)
                        navController.navigate("node/$id")
                    },
                )
            }

            composable(
                route = "node/{nodeId}",
                arguments = listOf(navArgument("nodeId") { type = NavType.StringType }),
            ) { entry ->
                val nodeId = entry.arguments?.getString("nodeId") ?: focusedNodeId
                val node = graph.nodes.firstOrNull { it.id == nodeId } ?: graph.nodes.firstOrNull()
                if (node != null) {
                    val prog = progressMap[node.id] ?: NodeProgress(node.id)
                    NodeDetailScreen(
                        node = node,
                        progress = prog,
                        progressMap = progressMap,
                        bridges = graph.bridges,
                        onBack = { navController.popBackStack() },
                        onJumpToNode = { nextId ->
                            vm.selectNode(nextId)
                            navController.navigate("node/$nextId")
                        },
                        onSetMastery = { lv -> vm.setMastery(node.id, lv) },
                        onToggleBlocking = { enabled -> vm.toggleBlockingGap(node.id, enabled) },
                        onToggleFalseKnown = { enabled -> vm.toggleFalseKnown(node.id, enabled) },
                        onStartOralExam = {
                            navController.navigate("exam/${node.id}")
                        },
                    )
                }
            }

            composable(
                route = "exam/{nodeId}",
                arguments = listOf(navArgument("nodeId") { type = NavType.StringType }),
            ) { entry ->
                val nodeId = entry.arguments?.getString("nodeId") ?: focusedNodeId
                val node = graph.nodes.firstOrNull { it.id == nodeId } ?: graph.nodes.firstOrNull()
                if (node != null) {
                    val messages by vm.observeExamMessages(node.id).collectAsState(initial = emptyList())
                    val currentLevel = progressMap[node.id]?.mastery ?: MasteryLevel.UNTESTED
                    OralExaminerScreen(
                        node = node,
                        currentLevel = currentLevel,
                        activeModelName = vm.activeProfile().model,
                        activeTier = activeTier,
                        messages = messages,
                        streamingText = streamingText,
                        isStreaming = isStreaming,
                        errorBanner = examError,
                        onBack = { navController.popBackStack() },
                        onTierChange = vm::setExamTier,
                        onSendMessage = { text, img -> vm.sendOralExamMessage(node.id, text, img) },
                        onStopStreaming = vm::stopStreaming,
                        onApplyGrading = { msgId, proposal -> vm.applyGradingProposal(msgId, node.id, proposal) },
                        onClearHistory = { vm.clearExamHistory(node.id) },
                    )
                }
            }

            composable("settings") {
                SettingsScreen(
                    themeMode = themeMode,
                    profiles = profiles,
                    activeProfileId = activeProfileId,
                    activeApiKey = activeApiKey,
                    isHardwareEncrypted = vm.keyStore.isHardwareEncrypted(),
                    testResult = testResult,
                    isTesting = isTesting,
                    syncStatus = syncStatus,
                    totalNodes = graph.nodes.size,
                    onThemeChange = vm::setThemeMode,
                    onSelectProfile = vm::selectProfile,
                    onCreateProfile = vm::createProfile,
                    onDeleteProfile = vm::deleteProfile,
                    onUpdateProfile = vm::updateProfile,
                    onTestConnection = vm::testConnection,
                    onExportJson = onExportJson,
                    onExportMarkdown = onExportMarkdown,
                    onSyncGitHub = vm::syncFromGitHub,
                )
            }
        }

        if (showBottomBar) {
            HardwareBottomCapsuleBar(
                currentRoute = currentRoute,
                focusedNodeId = focusedNodeId,
                onNavigate = { tab ->
                    val dest = if (tab == BottomTab.EXAM) "exam/$focusedNodeId" else tab.route
                    navController.navigate(dest) { launchSingleTop = true }
                },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(horizontal = 18.dp, vertical = 10.dp),
            )
        }
    }
}

@Composable
private fun HardwareBottomCapsuleBar(
    currentRoute: String,
    focusedNodeId: String,
    onNavigate: (BottomTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val hw = LocalHardwareColors.current
    val onMap = currentRoute == "map"
    val barBg = if (onMap) Color(0xFF15171C).copy(alpha = 0.96f) else hw.moduleSurface.copy(alpha = 0.96f)
    val barBorder = if (onMap) Color(0xFF2B2E36) else hw.hairline
    val inactiveInk = if (onMap) Color(0xFF787C85) else hw.inkMuted
    val activeInk = if (onMap) Color(0xFFF4F5F7) else hw.inkPrimary

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = CircleShape,
        color = barBg,
        border = BorderStroke(1.dp, barBorder),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 7.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            BottomTab.entries.forEach { tab ->
                val selected = when (tab) {
                    BottomTab.EXAM -> currentRoute.startsWith("exam")
                    else -> currentRoute == tab.route
                }
                Column(
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { onNavigate(tab) }
                        .padding(horizontal = 14.dp, vertical = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Box(contentAlignment = Alignment.TopEnd) {
                        Icon(
                            imageVector = tab.icon,
                            contentDescription = if (tab == BottomTab.EXAM) "口试 $focusedNodeId" else tab.label,
                            tint = if (selected) activeInk else inactiveInk,
                            modifier = Modifier.size(20.dp),
                        )
                        if (selected) {
                            LedDot(
                                active = true,
                                size = 5.dp,
                                activeColor = hw.signalRed,
                            )
                        }
                    }
                    Text(
                        text = tab.label,
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 10.sp,
                        color = if (selected) activeInk else inactiveInk,
                    )
                }
            }
        }
    }
}
