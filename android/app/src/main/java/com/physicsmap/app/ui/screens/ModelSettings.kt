package com.physicsmap.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.NetworkCheck
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import com.physicsmap.app.ai.ProviderConfig
import com.physicsmap.app.ai.effortOptions
import com.physicsmap.app.ai.reasoningEffort
import com.physicsmap.app.ai.usesOpenAiFormat
import com.physicsmap.app.ai.withReasoningEffort
import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.AiProviderProtocol
import com.physicsmap.app.data.model.OpenAiEndpoint
import com.physicsmap.app.data.model.ReasoningEffort
import com.physicsmap.app.ui.ConfirmationDialog
import com.physicsmap.app.ui.components.HardwareCard
import com.physicsmap.app.ui.theme.LocalHardwareColors
import com.physicsmap.app.viewmodel.ProviderState

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ModelSettings(
    provider: ProviderState,
    onChooseProtocol: (AiProviderProtocol) -> Unit,
    onChangeKey: (AiProviderProfile, String) -> Unit,
    onConfirmLegacy: (AiProviderProfile) -> Unit,
    onSelectProfile: (String) -> Unit,
    onCreateProfile: (AiProviderProtocol) -> Unit,
    onDeleteProfile: (String) -> Unit,
    onUpdateProfile: (AiProviderProfile) -> Unit,
    onTestConnection: () -> Unit,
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
    var expanded by rememberSaveable(active.id) {
        mutableStateOf(protocol == AiProviderProtocol.OPENAI_COMPATIBLE || active.baseUrl != protocol.defaultBaseUrl)
    }

    if (confirmKey) ConfirmationDialog(
        title = "确认旧密钥的用途",
        message = "旧版没有记录密钥所属的服务。仅在确认它由以下服务签发时复用。\n\n${active.baseUrl}\n\n不确定时，请改用新密钥。",
        confirm = "确认复用",
        onConfirm = {
            confirmKey = false
            onConfirmLegacy(active)
        },
        onDismiss = { confirmKey = false },
    )
    if (confirmDelete) ConfirmationDialog(
        title = "删除此配置？",
        message = "将移除「${active.name}」及其本地密钥。学习进度和口试记录会保留。",
        confirm = "删除",
        onConfirm = {
            confirmDelete = false
            onDeleteProfile(active.id)
        },
        onDismiss = { confirmDelete = false },
    )

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        ProtocolSelector(protocol, onChooseProtocol)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            provider.profiles.filter { it.protocol == protocol }.forEach { profile ->
                ChoiceChip(profile.name.ifBlank { "未命名配置" }, profile.id == active.id) {
                    onSelectProfile(profile.id)
                }
            }
            Row(Modifier.clip(CircleShape).clickable { onCreateProfile(protocol) }
                .heightIn(min = 40.dp).padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Icon(Icons.Rounded.Add, contentDescription = "新建配置", tint = hw.inkPrimary, modifier = Modifier.size(16.dp))
                Text("新建", style = MaterialTheme.typography.titleSmall, color = hw.inkPrimary)
            }
        }

        SettingsCard {
            OutlinedTextField(
                value = active.model,
                onValueChange = { onUpdateProfile(active.copy(model = it)) },
                label = { Text("模型名称") },
                isError = modelProblem != null,
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            val models = ProviderConfig.models(active)
            if (models.isNotEmpty()) {
                FlowRow(Modifier.selectableGroup(), horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    models.forEach { preset ->
                        ChoiceChip(preset, active.model.trim() == preset) {
                            onUpdateProfile(active.copy(model = preset))
                        }
                    }
                }
            }
            HorizontalDivider(color = hw.hairline)
            ReasoningOptions(active, onUpdateProfile)
        }

        SettingsCard {
            Row(Modifier.fillMaxWidth().clickable { expanded = !expanded }.heightIn(min = 40.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text("连接详情", style = MaterialTheme.typography.titleMedium, color = hw.inkPrimary)
                    val endpoint = if (protocol.usesOpenAiFormat) active.endpoint.label else protocol.shortCode
                    Text("$endpoint · ${active.baseUrl}", color = hw.inkMuted, style = MaterialTheme.typography.bodySmall)
                }
                Icon(if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = null, tint = hw.inkMuted)
            }
            if (expanded || addressProblem != null) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = active.name,
                        onValueChange = { onUpdateProfile(active.copy(name = it)) },
                        label = { Text("配置名称") },
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                    )
                    if (provider.profiles.size > 1) {
                        IconButton(onClick = { confirmDelete = true }) {
                            Icon(Icons.Rounded.DeleteOutline, contentDescription = "删除配置", tint = hw.inkMuted)
                        }
                    }
                }
                if (protocol.usesOpenAiFormat) {
                    FlowRow(Modifier.selectableGroup(), horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        OpenAiEndpoint.entries.forEach { endpoint ->
                            ChoiceChip(endpoint.label, endpoint == active.endpoint) {
                                onUpdateProfile(active.copy(endpoint = endpoint))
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
                        else -> "仅使用可信地址，修改地址会解除原密钥绑定并重置自定义单价。"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = if (addressProblem != null) hw.signalRed else hw.inkMuted,
                )
                if (protocol == AiProviderProtocol.OPENAI_COMPATIBLE && !ProviderConfig.isDeepSeek(active) &&
                    active.endpoint == OpenAiEndpoint.CHAT
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Column(Modifier.weight(1f)) {
                            Text("请求流式用量", style = MaterialTheme.typography.titleMedium, color = hw.inkPrimary)
                            Text("仅在服务支持 stream_options.include_usage 时开启。", color = hw.inkMuted,
                                style = MaterialTheme.typography.bodySmall)
                        }
                        Switch(active.requestStreamUsage, { onUpdateProfile(active.copy(requestStreamUsage = it)) })
                    }
                }
            }
            HorizontalDivider(color = hw.hairline)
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
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Icon(Icons.Rounded.Lock, contentDescription = null, tint = hw.inkMuted, modifier = Modifier.size(14.dp))
                Text(
                    if (provider.encrypted) "配置与密钥已在本机加密保存" else "加密不可用，配置和密钥仅本次有效",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (provider.encrypted) hw.inkMuted else MaterialTheme.colorScheme.error,
                )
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

@Composable
internal fun SettingsCard(content: @Composable ColumnScope.() -> Unit) {
    HardwareCard(Modifier.fillMaxWidth(), cornerRadius = 12.dp) {
        Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content)
    }
}

@Composable
private fun ProtocolSelector(protocol: AiProviderProtocol, onChoose: (AiProviderProtocol) -> Unit) {
    val hw = LocalHardwareColors.current
    val shape = RoundedCornerShape(10.dp)
    BoxWithConstraints(Modifier.clip(shape).background(hw.moduleAltSurface).padding(4.dp).selectableGroup()) {
        val columns = if (maxWidth < 240.dp * LocalDensity.current.fontScale) 2 else 4
        Column {
            AiProviderProtocol.entries.chunked(columns).forEach { row ->
                Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
                    row.forEach { option ->
                        val selected = protocol == option
                        Box(Modifier.weight(1f).fillMaxHeight().clip(RoundedCornerShape(8.dp))
                            .background(if (selected) hw.inkPrimary else Color.Transparent)
                            .selectable(selected, role = Role.Tab) { onChoose(option) }
                            .heightIn(min = 42.dp).padding(vertical = 6.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(option.shortCode, style = MaterialTheme.typography.labelMedium,
                                color = if (selected) hw.moduleSurface else hw.inkPrimary)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ReasoningOptions(active: AiProviderProfile, onUpdate: (AiProviderProfile) -> Unit) {
    val hw = LocalHardwareColors.current
    val options = active.effortOptions()
    val selected = active.reasoningEffort
    Text("推理强度", style = MaterialTheme.typography.titleMedium, color = hw.inkPrimary)
    if (options.isNotEmpty()) {
        BoxWithConstraints(Modifier.fillMaxWidth().selectableGroup()) {
            val choices = listOf(null) + options
            val minWidth = maxOf(40.dp, 28.dp * LocalDensity.current.fontScale + 8.dp)
            val capacity = ((maxWidth + 4.dp) / (minWidth + 4.dp)).toInt().coerceAtLeast(1)
            val rows = (choices.size + capacity - 1) / capacity
            // Balance the rows rather than leaving the last effort on a row of its own.
            FlowRow(
                maxItemsInEachRow = (choices.size + rows - 1) / rows,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                choices.forEach { option ->
                    ChoiceChip(option?.label ?: "默认", option == selected, Modifier.weight(1f), narrow = true) {
                        onUpdate(active.withReasoningEffort(option))
                    }
                }
            }
        }
    }
    Text(
        when {
            options.isEmpty() -> "未确认该模型支持哪些档位，沿用服务默认值。"
            selected == null -> "由模型决定。提高强度可能增加等待时间和费用。"
            selected == ReasoningEffort.NONE -> "本模型的后续口试将关闭额外推理。"
            else -> "仅用于当前模型的口试。提高强度可能增加等待时间和费用。"
        },
        style = MaterialTheme.typography.bodySmall, color = hw.inkMuted,
    )
}

@Composable
internal fun ChoiceChip(
    label: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    narrow: Boolean = false,
    onClick: () -> Unit,
) {
    val hw = LocalHardwareColors.current
    Surface(
        modifier.clip(CircleShape).selectable(selected, role = Role.RadioButton, onClick = onClick),
        shape = CircleShape,
        color = if (selected) hw.inkPrimary else hw.moduleAltSurface,
    ) {
        Box(Modifier.defaultMinSize(minWidth = 40.dp, minHeight = 40.dp)
            .padding(horizontal = if (narrow) 4.dp else 11.dp, vertical = 6.dp),
            contentAlignment = Alignment.Center) {
            Text(label, style = MaterialTheme.typography.labelMedium, maxLines = 1, overflow = TextOverflow.Ellipsis,
                color = if (selected) hw.moduleSurface else hw.inkPrimary)
        }
    }
}
