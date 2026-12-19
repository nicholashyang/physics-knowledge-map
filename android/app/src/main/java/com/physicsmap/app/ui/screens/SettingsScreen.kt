package com.physicsmap.app.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CloudSync
import androidx.compose.material.icons.rounded.DataObject
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Restore
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.physicsmap.app.BuildConfig
import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.AiProviderProtocol
import com.physicsmap.app.data.model.ThemeMode
import com.physicsmap.app.ui.ConfirmationDialog
import com.physicsmap.app.ui.ListDetailLayout
import com.physicsmap.app.ui.PaneSplit
import com.physicsmap.app.ui.components.HardwareCard
import com.physicsmap.app.ui.theme.LocalHardwareColors
import com.physicsmap.app.update.UpdateState
import com.physicsmap.app.viewmodel.DataTransferState
import com.physicsmap.app.viewmodel.ProviderState
import com.physicsmap.app.viewmodel.UsagePeriod
import com.physicsmap.app.viewmodel.UsageReport
import kotlinx.coroutines.flow.Flow

@Composable
internal fun SettingsScreen(
    themeMode: ThemeMode,
    provider: ProviderState,
    onChooseProtocol: (AiProviderProtocol) -> Unit,
    onChangeKey: (AiProviderProfile, String) -> Unit,
    onConfirmLegacy: (AiProviderProfile) -> Unit,
    transfer: DataTransferState,
    onImportJson: () -> Unit,
    onDecideRestore: (Boolean) -> Unit,
    totalNodes: Int,
    onThemeChange: (ThemeMode) -> Unit,
    onSelectProfile: (String) -> Unit,
    onCreateProfile: (AiProviderProtocol) -> Unit,
    onDeleteProfile: (String) -> Unit,
    onUpdateProfile: (AiProviderProfile) -> Unit,
    onTestConnection: () -> Unit,
    onExportJson: () -> Unit,
    onExportMarkdown: () -> Unit,
    onSyncGitHub: () -> Unit,
    update: UpdateState,
    onAutomaticUpdate: (Boolean) -> Unit,
    onCheckUpdate: () -> Unit,
    onOpenReleases: () -> Unit,
    observeUsage: (UsagePeriod) -> Flow<UsageReport>,
    onClearUsage: () -> Unit,
    modifier: Modifier = Modifier,
    split: PaneSplit? = null,
) {
    var selected by rememberSaveable { mutableStateOf<SettingsPage?>(null) }
    val active = selected ?: SettingsPage.APPEARANCE.takeIf { split != null }
    val pages = rememberSaveableStateHolder()
    val focus = LocalFocusManager.current
    fun select(page: SettingsPage?) {
        focus.clearFocus()
        selected = page
    }
    BackHandler(enabled = split == null && selected != null) { select(null) }

    if (transfer.preview != null) ConfirmationDialog(
        title = "恢复备份？",
        message = transfer.preview,
        confirm = "确认恢复",
        onConfirm = { onDecideRestore(true) },
        onDismiss = { onDecideRestore(false) },
    )

    val padding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
    ListDetailLayout(
        split, showDetail = active != null, modifier = modifier,
        list = {
            pages.SaveableStateProvider("overview") {
                LazyColumn(Modifier.widthIn(max = 600.dp).fillMaxSize(), contentPadding = padding) {
                    item {
                        SettingsOverview(active, themeMode, provider, totalNodes, update, ::select, onThemeChange)
                    }
                }
            }
        },
    ) {
        if (active != null) pages.SaveableStateProvider(active.name) {
            var period by rememberSaveable { mutableStateOf(UsagePeriod.MONTH) }
            val report = if (active == SettingsPage.USAGE) key(period) {
                remember(period, observeUsage) { observeUsage(period) }.collectAsStateWithLifecycle(null).value
            } else null
            LazyColumn(
                modifier = Modifier.widthIn(max = 600.dp).fillMaxSize(),
                contentPadding = padding,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                item { SettingsTitle(active, if (split == null) ({ select(null) }) else null) }
                when (active) {
                    SettingsPage.USAGE -> usageItems(
                        period, { period = it }, report, provider.active, onUpdateProfile, onClearUsage,
                    )
                    SettingsPage.APPEARANCE -> item { ThemeChoices(themeMode, compact = false, onThemeChange) }
                    SettingsPage.MODEL -> item { ModelSettings(
                        provider, onChooseProtocol, onChangeKey, onConfirmLegacy,
                        onSelectProfile, onCreateProfile, onDeleteProfile, onUpdateProfile, onTestConnection,
                    ) }
                    SettingsPage.DATA -> item { DataSettings(
                        transfer, totalNodes, onImportJson, onExportJson, onExportMarkdown, onSyncGitHub,
                    ) }
                    SettingsPage.UPDATE -> item { UpdateSettings(
                        update, onAutomaticUpdate, onCheckUpdate, onOpenReleases,
                    ) }
                }
            }
        }
    }
}

@Composable
private fun DataSettings(
    transfer: DataTransferState,
    totalNodes: Int,
    onImportJson: () -> Unit,
    onExportJson: () -> Unit,
    onExportMarkdown: () -> Unit,
    onSyncGitHub: () -> Unit,
) {
    val hw = LocalHardwareColors.current
    val enabled = !transfer.busy
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        HardwareCard(Modifier.fillMaxWidth(), cornerRadius = 12.dp) {
            Column {
                SettingsRow(Icons.Rounded.DataObject, "保存备份", "将学习进度与口试记录保存为 JSON",
                    enabled = enabled, onClick = onExportJson)
                SettingsDivider()
                SettingsRow(Icons.Rounded.Restore, "恢复备份", "选择 JSON 文件并预览内容",
                    enabled = enabled, onClick = onImportJson)
            }
        }
        Text("备份包含可读取的照片，不含用量记录、服务配置和密钥。文件未加密，最大 24 MB，请妥善保管。",
            style = MaterialTheme.typography.bodySmall, color = hw.inkMuted)
        HardwareCard(Modifier.fillMaxWidth(), cornerRadius = 12.dp) {
            Column {
                SettingsRow(Icons.Rounded.Description, "日志导出", "分享 Markdown 格式的校准日志",
                    enabled = enabled, onClick = onExportMarkdown)
                SettingsDivider()
                SettingsRow(Icons.Rounded.CloudSync, "同步图谱", "从 GitHub 更新 · 当前 $totalNodes 个知识点",
                    enabled = enabled, onClick = onSyncGitHub)
            }
        }
        transfer.message?.let {
            Text(it, style = MaterialTheme.typography.bodyMedium,
                color = if (transfer.failed) hw.signalRed else hw.inkPrimary)
        }
    }
}

@Composable
private fun UpdateSettings(
    update: UpdateState,
    onAutomaticUpdate: (Boolean) -> Unit,
    onCheckUpdate: () -> Unit,
    onOpenReleases: () -> Unit,
) {
    val hw = LocalHardwareColors.current
    HardwareCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("自动检查更新", style = MaterialTheme.typography.titleMedium, color = hw.inkPrimary)
                    Text("当前版本 · v${BuildConfig.VERSION_NAME}", style = MaterialTheme.typography.labelSmall, color = hw.inkMuted)
                }
                Switch(
                    checked = update.automatic,
                    onCheckedChange = onAutomaticUpdate,
                    colors = SwitchDefaults.colors(checkedTrackColor = hw.signalRed),
                )
            }
            Text(
                if (update.automatic) "打开应用时检查新版，间隔至少 12 小时。请前往 GitHub 发布页手动下载并覆盖安装。"
                else "仅在点按「检查更新」时查询版本。请前往 GitHub 发布页手动下载并覆盖安装。",
                style = MaterialTheme.typography.bodySmall, color = hw.inkMuted,
            )
            Text(update.message, style = MaterialTheme.typography.bodyMedium, color = hw.inkPrimary)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = onCheckUpdate, enabled = !update.busy) { Text("检查更新") }
                Button(
                    onClick = onOpenReleases,
                    colors = ButtonDefaults.buttonColors(containerColor = hw.signalRed, contentColor = Color.White),
                ) {
                    Text("查看发布页")
                }
            }
        }
    }
}
