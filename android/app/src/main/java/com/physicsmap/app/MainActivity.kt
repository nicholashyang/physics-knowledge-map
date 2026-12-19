package com.physicsmap.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.isImeVisible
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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.rememberTextMeasurer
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
import com.physicsmap.app.ui.theme.OledPitchBlack
import com.physicsmap.app.ui.theme.PhysicsKnowledgeMapTheme
import com.physicsmap.app.update.PhysicsMapApplication
import com.physicsmap.app.viewmodel.AppViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

class MainActivity : ComponentActivity() {

    private val vm: AppViewModel by viewModels()
    private val updates get() = (application as PhysicsMapApplication).updates
    private val installPermission = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        if (packageManager.canRequestPackageInstalls()) installUpdate()
        else Toast.makeText(this, "未获得安装权限，可稍后从设置重试", Toast.LENGTH_LONG).show()
    }

    private val createBackup = registerForActivityResult(ActivityResultContracts.CreateDocument("application/json")) {
        it?.let(vm::exportBackup)
    }
    private val openBackup = registerForActivityResult(ActivityResultContracts.OpenDocument()) {
        it?.let(vm::previewBackup)
    }

    override fun onStart() {
        super.onStart()
        updates.schedule()
        lifecycleScope.launch { updates.refresh() }
    }

    private fun installUpdate() {
        lifecycleScope.launch {
            try {
                if (!packageManager.canRequestPackageInstalls()) {
                    installPermission.launch(Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES, Uri.parse("package:$packageName")))
                    return@launch
                }
                val file = updates.installerFile() ?: run {
                    Toast.makeText(this@MainActivity, "请从设置重新下载更新", Toast.LENGTH_LONG).show()
                    return@launch
                }
                val uri = FileProvider.getUriForFile(this@MainActivity, "$packageName.fileprovider", file)
                startActivity(Intent(Intent.ACTION_VIEW).apply {
                    setDataAndType(uri, "application/vnd.android.package-archive")
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                })
            } catch (_: RuntimeException) {
                Toast.makeText(this@MainActivity, "无法打开系统安装页面，请检查安装权限", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val themeMode by vm.themeMode.collectAsState()
            PhysicsKnowledgeMapTheme(themeMode = themeMode) {
                PhysicsMapApp(
                    vm = vm,
                    onInstallUpdate = ::installUpdate,
                    onExportJson = { createBackup.launch("physics_calibration_backup.json") },
                    onImportJson = { openBackup.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) },
                    onExportMarkdown = { shareExport("99_Calibration_Log.md", "text/markdown") { vm.repository.exportCalibrationLogMarkdown() } },
                )
            }
        }
    }

    private fun shareExport(fileName: String, mimeType: String, contentProvider: suspend () -> String) {
        lifecycleScope.launch {
            runCatching {
                val file = withContext(Dispatchers.IO) {
                    val dir = File(filesDir, "exports").apply { mkdirs() }
                    File(dir, fileName).apply { writeText(contentProvider(), Charsets.UTF_8) }
                }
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
    EXAM("exam/{nodeId}", "测试", Icons.Rounded.GraphicEq),
    SETTINGS("settings", "设置", Icons.Rounded.Tune),
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PhysicsMapApp(
    vm: AppViewModel,
    onInstallUpdate: () -> Unit,
    onExportJson: () -> Unit,
    onImportJson: () -> Unit,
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
    // The visible map level can change several times before a stroke is committed.
    var showingDomains by remember(currentRoute, mapFilter.isListMode, mapFilter.selectedDomainId) {
        mutableStateOf(mapFilter.selectedDomainId == null)
    }
    val provider by vm.providers.state.collectAsState()
    val dataTransfer by vm.dataTransfer.collectAsState()
    val update by vm.updateState.collectAsState()
    var deferredVersion by rememberSaveable { mutableStateOf<String?>(null) }
    if (currentRoute == "dashboard" && update.automatic && update.ready && !update.busy &&
        update.available != deferredVersion
    ) {
        AlertDialog(
            onDismissRequest = { deferredVersion = update.available },
            title = { Text("新版 ${update.available} 已就绪") },
            text = { Text("安装包已通过校验。安装会关闭当前应用，稍后也可以从设置中继续。") },
            confirmButton = {
                TextButton(onClick = {
                    deferredVersion = update.available
                    onInstallUpdate()
                }) { Text("继续安装") }
            },
            dismissButton = {
                TextButton(onClick = { deferredVersion = update.available }) { Text("稍后") }
            },
        )
    }

    val showBottomBar = currentRoute in setOf("dashboard", "map", "settings") && !WindowInsets.isImeVisible

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LocalHardwareColors.current.chassisBackground)
            .statusBarsPadding()
            .background(if (currentRoute == "map") OledPitchBlack else Color.Transparent)
            .navigationBarsPadding()
            .imePadding(),
    ) {
        NavHost(
            navController = navController,
            startDestination = "dashboard",
            modifier = Modifier.fillMaxWidth().weight(1f).clipToBounds(),
        ) {
            composable("dashboard") {
                DashboardScreen(
                    metrics = metrics,
                    onSearchClick = {
                        vm.updateMapFilter(MapFilterState(isListMode = true))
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
                    modules = graph.modules,
                    allNodes = graph.nodes,
                    progressMap = progressMap,
                    focusedNodeId = focusedNodeId,
                    filter = mapFilter,
                    onFilterChange = vm::updateMapFilter,
                    onShowDomains = { showingDomains = it },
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
                val node = graph.nodes.firstOrNull { it.id == nodeId }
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
                val node = graph.nodes.firstOrNull { it.id == nodeId }
                if (node != null) key(node.id) {
                    val session = remember(vm, node.id) { vm.exam(node.id) }
                    val exam by session.state.collectAsState()
                    val messages by remember(vm, node.id) { vm.observeExamMessages(node.id) }
                        .collectAsState(initial = emptyList())
                    val currentLevel = progressMap[node.id]?.mastery ?: MasteryLevel.UNTESTED
                    OralExaminerScreen(
                        node = node,
                        currentLevel = currentLevel,
                        activeModelName = exam.model ?: provider.active.model,
                        activeTier = exam.tier,
                        messages = messages,
                        streamingText = exam.text,
                        isStreaming = exam.streaming,
                        errorBanner = exam.error,
                        onBack = { navController.popBackStack() },
                        onTierChange = session::setTier,
                        onSendMessage = { text, img -> vm.sendOralExamMessage(node.id, text, img) },
                        onStopStreaming = session::stop,
                        onApplyGrading = { msgId, proposal -> vm.applyGradingProposal(msgId, node.id, proposal) },
                        onClearHistory = { vm.clearExamHistory(node.id) },
                    )
                }
            }

            composable("settings") {
                SettingsScreen(
                    update = update,
                    onAutomaticUpdate = vm::setAutomaticUpdate,
                    onCheckUpdate = { vm.checkUpdate() },
                    onDownloadUpdate = { vm.checkUpdate(download = true) },
                    onInstallUpdate = onInstallUpdate,
                    themeMode = themeMode,
                    provider = provider,
                    onChooseProtocol = vm.providers::chooseProtocol,
                    onChangeKey = vm.providers::changeKey,
                    onConfirmLegacy = vm.providers::confirmLegacy,
                    transfer = dataTransfer,
                    onImportJson = onImportJson,
                    onDecideRestore = vm::decideRestore,
                    totalNodes = graph.nodes.size,
                    onThemeChange = vm::setThemeMode,
                    onSelectProfile = vm.providers::select,
                    onCreateProfile = vm.providers::create,
                    onDeleteProfile = vm.providers::delete,
                    onUpdateProfile = vm.providers::edit,
                    onTestConnection = vm.providers::test,
                    onExportJson = onExportJson,
                    onExportMarkdown = onExportMarkdown,
                    onSyncGitHub = vm::syncFromGitHub,
                )
            }
        }

        if (showBottomBar) {
            HardwareBottomCapsuleBar(
                currentRoute = currentRoute,
                iconsOnly = currentRoute == "map" && !mapFilter.isListMode && showingDomains,
                focusedNodeId = focusedNodeId,
                onNavigate = { tab ->
                    val dest = if (tab == BottomTab.EXAM) "exam/$focusedNodeId" else tab.route
                    navController.navigate(dest) { launchSingleTop = true }
                },
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp),
            )
        }
    }
}

@Composable
private fun HardwareBottomCapsuleBar(
    currentRoute: String,
    iconsOnly: Boolean,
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
    // Keep the board at the same height when the tab captions reappear.
    val tabHeight = if (onMap) {
        val style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp)
        val label = rememberTextMeasurer().measure(BottomTab.MAP.label, style)
        with(LocalDensity.current) { (20.dp.roundToPx() + 2.dp.roundToPx() + label.size.height).toDp() }
    } else 0.dp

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
                        .padding(horizontal = 14.dp, vertical = 4.dp)
                        .heightIn(min = tabHeight),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp, Alignment.CenterVertically),
                ) {
                    Box(contentAlignment = Alignment.TopEnd) {
                        Icon(
                            imageVector = tab.icon,
                            contentDescription = if (tab == BottomTab.EXAM) "${tab.label} $focusedNodeId" else tab.label,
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
                    if (!iconsOnly) Text(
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
