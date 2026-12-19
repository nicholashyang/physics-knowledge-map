package com.physicsmap.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Restore
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CloudSync
import androidx.compose.material.icons.rounded.DataObject
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.NetworkCheck
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import com.physicsmap.app.BuildConfig
import com.physicsmap.app.update.UpdateState
import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.AiProviderProtocol
import com.physicsmap.app.ai.ProviderConfig
import com.physicsmap.app.ai.usesOpenAiFormat
import com.physicsmap.app.data.model.OpenAiEndpoint
import com.physicsmap.app.viewmodel.ProviderState
import com.physicsmap.app.data.model.ThemeMode
import com.physicsmap.app.ui.components.HardwareCard
import com.physicsmap.app.ui.components.LedDot
import com.physicsmap.app.ui.theme.LocalHardwareColors
import com.physicsmap.app.viewmodel.DataTransferState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(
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
    onDownloadUpdate: () -> Unit,
    onInstallUpdate: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val hw = LocalHardwareColors.current
    val active = provider.active
    val protocol = active.protocol
    val addressProblem = ProviderConfig.addressProblem(active)
    val modelProblem = ProviderConfig.modelProblem(active)
    val canUseKey = ProviderConfig.scope(active) != null
    val problem = ProviderConfig.problem(active, provider.key)
    var showKey by remember(active.id, active.baseUrl) { mutableStateOf(false) }
    var confirmKey by remember(active.id, active.baseUrl) { mutableStateOf(false) }
    var confirmDelete by remember(active.id) { mutableStateOf(false) }

    LifecycleEventEffect(Lifecycle.Event.ON_PAUSE) { showKey = false }

    if (transfer.preview != null) AlertDialog(
        onDismissRequest = { onDecideRestore(false) },
        title = { Text("恢复备份？") },
        text = { Text(transfer.preview) },
        confirmButton = { TextButton(onClick = { onDecideRestore(true) }) { Text("确认恢复") } },
        dismissButton = { TextButton(onClick = { onDecideRestore(false) }) { Text("取消") } },
    )
    if (confirmKey) AlertDialog(
        onDismissRequest = { confirmKey = false },
        title = { Text("确认旧密钥的用途") },
        text = { Text("旧版没有记录密钥所属的服务。仅在确认它由以下服务签发时复用：\n\n${active.baseUrl}\n\n不确定时，请改用新密钥。") },
        confirmButton = {
            TextButton(onClick = { confirmKey = false; onConfirmLegacy(active) }) { Text("确认复用") }
        },
        dismissButton = { TextButton(onClick = { confirmKey = false }) { Text("取消") } },
    )
    if (confirmDelete) AlertDialog(
        onDismissRequest = { confirmDelete = false },
        title = { Text("删除此配置？") },
        text = { Text("将移除「${active.name}」及其本地密钥。学习进度和口试记录会保留。") },
        confirmButton = {
            TextButton(onClick = { confirmDelete = false; onDeleteProfile(active.id) }) { Text("删除") }
        },
        dismissButton = { TextButton(onClick = { confirmDelete = false }) { Text("取消") } },
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(hw.chassisBackground)
            .navigationBarsPadding()
            .imePadding(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    LedDot(active = true, size = 6.dp)
                    Text(
                        text = "BYOK // SYNC",
                        style = MaterialTheme.typography.labelSmall,
                        color = hw.inkMuted,
                    )
                }
                Text(
                    text = "接入、同步与更新",
                    style = MaterialTheme.typography.headlineLarge,
                    color = hw.inkPrimary,
                )
            }
        }

        // Theme Mode Hardware Switch (Default: 浅灰机身 + 黑 OLED 窗)
        item {
            HardwareCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = "CHASSIS THEME",
                        style = MaterialTheme.typography.labelSmall,
                        color = hw.inkMuted,
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        ThemeMode.entries.forEach { mode ->
                            val selected = themeMode == mode
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .clip(CircleShape)
                                    .clickable { onThemeChange(mode) },
                                shape = CircleShape,
                                color = if (selected) hw.inkPrimary else hw.moduleAltSurface,
                                border = BorderStroke(1.dp, if (selected) hw.inkPrimary else hw.hairline),
                            ) {
                                Row(
                                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    LedDot(
                                        active = selected,
                                        size = 5.dp,
                                        activeColor = hw.signalRed,
                                        inactiveColor = hw.hairline,
                                    )
                                    Spacer(Modifier.width(5.dp))
                                    Text(
                                        text = mode.label,
                                        textAlign = TextAlign.Center,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontSize = 10.sp,
                                        color = if (selected) hw.moduleSurface else hw.inkPrimary,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Select an independent profile without overwriting the current provider.
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                AiProviderProtocol.entries.forEach { option ->
                    val selected = protocol == option
                    Surface(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp))
                            .clickable { onChooseProtocol(option) },
                        shape = RoundedCornerShape(8.dp),
                        color = if (selected) hw.inkPrimary else hw.moduleSurface,
                        border = BorderStroke(1.dp, if (selected) hw.inkPrimary else hw.hairline),
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 2.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            LedDot(active = selected, size = 6.dp)
                            Text(
                                text = option.shortCode,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (selected) hw.moduleSurface else hw.inkPrimary,
                            )
                        }
                    }
                }
            }
        }

        // Multi-profile switcher chips
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                provider.profiles.filter { it.protocol == protocol }.forEach { profile ->
                    val selected = profile.id == active.id
                    Surface(
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable { onSelectProfile(profile.id) },
                        shape = CircleShape,
                        color = if (selected) hw.inkPrimary else hw.moduleSurface,
                        border = BorderStroke(1.dp, if (selected) hw.inkPrimary else hw.hairline),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            LedDot(active = selected, size = 5.dp, activeColor = hw.signalRed)
                            Text(
                                text = profile.name,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (selected) hw.moduleSurface else hw.inkPrimary,
                            )
                        }
                    }
                }
                Surface(
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { onCreateProfile(active.protocol) },
                    shape = CircleShape,
                    color = hw.moduleAltSurface,
                    border = BorderStroke(1.dp, hw.hairline),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = "新建配置", tint = hw.inkPrimary, modifier = Modifier.size(14.dp))
                        Text("新建", style = MaterialTheme.typography.labelSmall, color = hw.inkPrimary)
                    }
                }
            }
        }

        // Active Profile Card
        item {
            HardwareCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            modifier = Modifier.weight(1f),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            if (provider.encrypted) Icon(Icons.Rounded.Lock, contentDescription = null, tint = hw.signalRed, modifier = Modifier.size(15.dp))
                            Text(
                                text = if (provider.encrypted) "Android Keystore · 本地加密" else "加密不可用 · 配置和密钥仅本次有效",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (provider.encrypted) hw.inkMuted else hw.signalRed,
                            )
                        }
                        if (provider.profiles.size > 1) {
                            IconButton(onClick = { confirmDelete = true }, modifier = Modifier.size(32.dp)) {
                                Icon(Icons.Rounded.DeleteOutline, contentDescription = "删除配置", tint = hw.inkMuted, modifier = Modifier.size(18.dp))
                            }
                        }
                    }

                    OutlinedTextField(
                        value = active.name,
                        onValueChange = { onUpdateProfile(active.copy(name = it)) },
                        label = { Text("配置名称") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    if (protocol.usesOpenAiFormat) {
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            OpenAiEndpoint.entries.forEach { endpoint ->
                                val selected = endpoint == active.endpoint
                                Surface(
                                    modifier = Modifier.clip(CircleShape).clickable {
                                        onUpdateProfile(active.copy(endpoint = endpoint))
                                    },
                                    shape = CircleShape,
                                    color = if (selected) hw.inkPrimary else hw.moduleAltSurface,
                                ) {
                                    Text(
                                        endpoint.label,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 9.dp),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (selected) hw.moduleSurface else hw.inkPrimary,
                                    )
                                }
                            }
                        }
                    }
                    OutlinedTextField(
                        value = active.baseUrl,
                        onValueChange = { onUpdateProfile(active.copy(baseUrl = it)) },
                        readOnly = protocol == AiProviderProtocol.OPENAI,
                        label = { Text(if (protocol == AiProviderProtocol.OPENAI) "Base URL · 官方地址" else "Base URL · 基础地址") },
                        isError = addressProblem != null,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Text(
                        addressProblem ?: when {
                            protocol == AiProviderProtocol.OPENAI -> "自动添加 /${active.endpoint.path}。第三方服务请选「兼容」。"
                            !canUseKey -> "仅限本机无密钥服务。"
                            else -> "仅使用可信地址，修改地址会解除原密钥绑定。"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = if (addressProblem != null) hw.signalRed else hw.inkMuted,
                    )

                    if (provider.legacyKey) {
                        Text("旧密钥已隔离，确认归属后才会使用。也可以直接填写新密钥。", color = hw.signalRed, style = MaterialTheme.typography.bodySmall)
                        Row {
                            TextButton(onClick = { confirmKey = true }, enabled = canUseKey) { Text("确认旧密钥") }
                            TextButton(onClick = { onChangeKey(active, "") }) { Text("清除旧密钥") }
                        }
                    }
                    key(active.id, active.baseUrl) {
                        OutlinedTextField(
                            value = provider.key,
                            onValueChange = { onChangeKey(active, it) },
                            enabled = canUseKey,
                            label = { Text("API Key · 接口密钥") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, autoCorrectEnabled = false),
                            visualTransformation = if (showKey) VisualTransformation.None else PasswordVisualTransformation(),
                            trailingIcon = {
                                IconButton(onClick = { showKey = !showKey }) {
                                    Icon(
                                        if (showKey) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                        contentDescription = if (showKey) "隐藏密钥" else "显示密钥",
                                    )
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }

                    OutlinedTextField(
                        value = active.model,
                        onValueChange = { onUpdateProfile(active.copy(model = it)) },
                        label = { Text("Model · 模型名称") },
                        isError = modelProblem != null,
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        ProviderConfig.models(active).forEach { preset ->
                            val selected = active.model == preset
                            Surface(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable {
                                        onUpdateProfile(active.copy(model = preset))
                                    },
                                shape = CircleShape,
                                color = if (selected) hw.oledSurface else hw.moduleAltSurface,
                                border = BorderStroke(1.dp, if (selected) hw.signalRed else hw.hairline),
                            ) {
                                Text(
                                    text = preset,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontSize = 10.sp,
                                    color = if (selected) Color.White else hw.inkPrimary,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Button(
                            onClick = onTestConnection,
                            enabled = !provider.testing && !provider.legacyKey && problem == null,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = hw.signalRed,
                                contentColor = Color.White,
                            ),
                        ) {
                            Icon(Icons.Rounded.NetworkCheck, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (provider.testing) "测试中..." else "测试连接")
                        }
                        Text(
                            "会发送一条短消息，可能计费。",
                            style = MaterialTheme.typography.bodySmall,
                            color = hw.inkMuted,
                        )
                    }
                    val result = provider.result
                    if (result != null || (problem != null && !provider.legacyKey && addressProblem == null)) {
                        Text(
                            result?.message ?: problem.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = if (result?.ok == false) hw.signalRed else hw.inkPrimary,
                        )
                    }
                    Text(
                        text = "口试会发送当前节点的提示、最近 11 条文字记录和本次消息与附件。请确认所选服务可信。",
                        style = MaterialTheme.typography.bodySmall,
                        color = hw.inkMuted,
                    )
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "数据与同步 · $totalNodes 个节点",
                    style = MaterialTheme.typography.labelSmall,
                    color = hw.inkMuted,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    ActionDockTile(
                        title = "JSON",
                        subtitle = "保存备份",
                        enabled = !transfer.busy,
                        icon = Icons.Rounded.DataObject,
                        onClick = onExportJson,
                        modifier = Modifier.weight(1f),
                    )
                    ActionDockTile(
                        title = "JSON",
                        subtitle = "恢复备份",
                        enabled = !transfer.busy,
                        icon = Icons.Rounded.Restore,
                        onClick = onImportJson,
                        modifier = Modifier.weight(1f),
                    )
                }
                Text(
                    text = "备份含学习进度、口试记录和可读取的照片，不含服务配置和密钥。文件未加密，最大 24 MB，请妥善保管。",
                    style = MaterialTheme.typography.bodySmall,
                    color = hw.inkMuted,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    ActionDockTile(
                        title = "MD",
                        enabled = !transfer.busy,
                        subtitle = "日志导出",
                        icon = Icons.Rounded.Description,
                        onClick = onExportMarkdown,
                        modifier = Modifier.weight(1f),
                    )
                    ActionDockTile(
                        title = "GitHub",
                        enabled = !transfer.busy,
                        subtitle = "同步图谱",
                        icon = Icons.Rounded.CloudSync,
                        onClick = onSyncGitHub,
                        modifier = Modifier.weight(1f),
                    )
                }
                if (transfer.message != null) {
                    Text(
                        text = transfer.message,
                        style = MaterialTheme.typography.bodySmall,
                        color = if (transfer.failed) hw.signalRed else hw.inkPrimary,
                    )
                }
            }
        }

        item {
            HardwareCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("应用自动更新", style = MaterialTheme.typography.titleMedium, color = hw.inkPrimary)
                            Text("当前版本 · v${BuildConfig.VERSION_NAME}", style = MaterialTheme.typography.labelSmall, color = hw.inkMuted)
                        }
                        Switch(
                            checked = update.automatic,
                            onCheckedChange = onAutomaticUpdate,
                            colors = SwitchDefaults.colors(checkedTrackColor = hw.signalRed),
                        )
                    }
                    Text(
                        if (update.automatic) "约每 12 小时检查一次正式版，在非计费网络自动下载，安装前由你确认。"
                        else "自动检查和下载已关闭，仍可手动更新。",
                        style = MaterialTheme.typography.bodySmall, color = hw.inkMuted,
                    )
                    update.percent?.let {
                        LinearProgressIndicator(progress = { it / 100f }, modifier = Modifier.fillMaxWidth(), color = hw.signalRed)
                    }
                    Text(update.message, style = MaterialTheme.typography.bodyMedium, color = hw.inkPrimary)
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TextButton(onClick = onCheckUpdate, enabled = !update.busy) { Text("检查更新") }
                        if (update.available != null && !update.busy) {
                            Button(
                                onClick = if (update.ready) onInstallUpdate else onDownloadUpdate,
                                colors = ButtonDefaults.buttonColors(containerColor = hw.signalRed, contentColor = Color.White),
                            ) {
                                Text(if (update.ready) "继续安装" else "立即下载")
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(102.dp)) }
    }
}

@Composable
private fun ActionDockTile(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val hw = LocalHardwareColors.current
    HardwareCard(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(enabled = enabled, onClick = onClick),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            Icon(icon, contentDescription = title, tint = hw.inkPrimary, modifier = Modifier.size(22.dp))
            Text(title, style = MaterialTheme.typography.labelMedium, color = hw.inkPrimary)
            Text(subtitle, style = MaterialTheme.typography.labelSmall, fontSize = 10.sp, color = hw.inkMuted)
        }
    }
}
