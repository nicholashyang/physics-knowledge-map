package com.physicsmap.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CloudSync
import androidx.compose.material.icons.rounded.DataObject
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.NetworkCheck
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.AiProviderProtocol
import com.physicsmap.app.data.model.ConnectionTestResult
import com.physicsmap.app.data.model.ThemeMode
import com.physicsmap.app.ui.components.HardwareCard
import com.physicsmap.app.ui.components.LedDot
import com.physicsmap.app.ui.theme.LocalHardwareColors

@Composable
fun SettingsScreen(
    themeMode: ThemeMode,
    profiles: List<AiProviderProfile>,
    activeProfileId: String,
    activeApiKey: String,
    isHardwareEncrypted: Boolean,
    testResult: ConnectionTestResult?,
    isTesting: Boolean,
    syncStatus: String?,
    totalNodes: Int,
    onThemeChange: (ThemeMode) -> Unit,
    onSelectProfile: (String) -> Unit,
    onCreateProfile: (AiProviderProtocol) -> Unit,
    onDeleteProfile: (String) -> Unit,
    onUpdateProfile: (AiProviderProfile, String) -> Unit,
    onTestConnection: () -> Unit,
    onExportJson: () -> Unit,
    onExportMarkdown: () -> Unit,
    onSyncGitHub: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val hw = LocalHardwareColors.current
    val active = profiles.firstOrNull { it.id == activeProfileId } ?: profiles.first()

    var name by remember(active.id) { mutableStateOf(active.name) }
    var baseUrl by remember(active.id) { mutableStateOf(active.baseUrl) }
    var model by remember(active.id) { mutableStateOf(active.model) }
    var apiKey by remember(active.id, activeApiKey) { mutableStateOf(activeApiKey) }
    var showKey by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(hw.chassisBackground),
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
                    text = "AI 接入与数据同步",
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
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        ThemeMode.entries.forEach { mode ->
                            val selected = themeMode == mode
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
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

        // 3-Protocol Selector
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                AiProviderProtocol.entries.forEach { protocol ->
                    val selected = active.protocol == protocol
                    HardwareCard(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .clickable {
                                val nextBase = protocol.defaultBaseUrl
                                val nextModel = protocol.defaultModel
                                baseUrl = nextBase
                                model = nextModel
                                onUpdateProfile(
                                    active.copy(
                                        protocol = protocol,
                                        baseUrl = nextBase,
                                        model = nextModel,
                                    ),
                                    apiKey,
                                )
                            },
                        borderColor = if (selected) hw.signalRed else hw.hairline,
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            LedDot(active = selected, size = 6.dp)
                            Text(
                                text = protocol.shortCode,
                                style = MaterialTheme.typography.labelMedium,
                                color = hw.inkPrimary,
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
                profiles.forEach { profile ->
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
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(Icons.Rounded.Lock, contentDescription = null, tint = hw.signalRed, modifier = Modifier.size(15.dp))
                            Text(
                                text = if (isHardwareEncrypted) "Android Keystore 本地硬件加密" else "本地加密存储",
                                style = MaterialTheme.typography.labelSmall,
                                color = hw.inkMuted,
                            )
                        }
                        if (profiles.size > 1) {
                            IconButton(
                                onClick = { onDeleteProfile(active.id) },
                                modifier = Modifier.size(28.dp),
                            ) {
                                Icon(Icons.Rounded.DeleteOutline, contentDescription = "删除配置", tint = hw.inkMuted, modifier = Modifier.size(18.dp))
                            }
                        }
                    }

                    OutlinedTextField(
                        value = name,
                        onValueChange = {
                            name = it
                            onUpdateProfile(active.copy(name = it, baseUrl = baseUrl, model = model), apiKey)
                        },
                        label = { Text("配置名称") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    OutlinedTextField(
                        value = baseUrl,
                        onValueChange = {
                            baseUrl = it
                            onUpdateProfile(active.copy(name = name, baseUrl = it, model = model), apiKey)
                        },
                        label = { Text("Base URL") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    OutlinedTextField(
                        value = apiKey,
                        onValueChange = {
                            apiKey = it
                            onUpdateProfile(active.copy(name = name, baseUrl = baseUrl, model = model), it)
                        },
                        label = { Text("API Key") },
                        singleLine = true,
                        visualTransformation = if (showKey) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            IconButton(onClick = { showKey = !showKey }) {
                                Icon(
                                    if (showKey) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                    contentDescription = "显示/隐藏",
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                    )

                    OutlinedTextField(
                        value = model,
                        onValueChange = {
                            model = it
                            onUpdateProfile(active.copy(name = name, baseUrl = baseUrl, model = it), apiKey)
                        },
                        label = { Text("Model") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    // Current model preset chips (gemini-4-* only, never deprecated)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        active.protocol.presetModels.forEach { preset ->
                            val selected = model == preset
                            Surface(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable {
                                        model = preset
                                        onUpdateProfile(active.copy(name = name, baseUrl = baseUrl, model = preset), apiKey)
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
                            enabled = !isTesting,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = hw.signalRed,
                                contentColor = Color.White,
                            ),
                        ) {
                            Icon(Icons.Rounded.NetworkCheck, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isTesting) "测试中..." else "测试连接")
                        }
                        if (testResult != null) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                            ) {
                                LedDot(
                                    active = true,
                                    size = 6.dp,
                                    activeColor = if (testResult.ok) hw.inkPrimary else hw.signalRed,
                                )
                                Text(
                                    text = testResult.message,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (testResult.ok) hw.inkPrimary else hw.signalRed,
                                )
                            }
                        }
                    }
                }
            }
        }

        // 3-Tile Graphic Action Dock: JSON / MD / GitHub Sync
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "DATA & SYNC // nicholashyang/physics-knowledge-map · v4.0 · $totalNodes",
                    style = MaterialTheme.typography.labelSmall,
                    color = hw.inkMuted,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    ActionDockTile(
                        title = "JSON",
                        subtitle = "校准备份",
                        icon = Icons.Rounded.DataObject,
                        onClick = onExportJson,
                        modifier = Modifier.weight(1f),
                    )
                    ActionDockTile(
                        title = "MD",
                        subtitle = "日志导出",
                        icon = Icons.Rounded.Description,
                        onClick = onExportMarkdown,
                        modifier = Modifier.weight(1f),
                    )
                    ActionDockTile(
                        title = "GitHub",
                        subtitle = "同步图谱",
                        icon = Icons.Rounded.CloudSync,
                        onClick = onSyncGitHub,
                        modifier = Modifier.weight(1f),
                    )
                }
                if (!syncStatus.isNullOrBlank()) {
                    Text(
                        text = syncStatus,
                        style = MaterialTheme.typography.labelSmall,
                        color = hw.signalRed,
                    )
                }
            }
        }

        item { Spacer(modifier = Modifier.height(78.dp)) }
    }
}

@Composable
private fun ActionDockTile(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val hw = LocalHardwareColors.current
    HardwareCard(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick),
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
