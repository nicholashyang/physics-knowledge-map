package com.physicsmap.app.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Backup
import androidx.compose.material.icons.rounded.Contrast
import androidx.compose.material.icons.rounded.QueryStats
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.physicsmap.app.BuildConfig
import com.physicsmap.app.ai.ProviderConfig
import com.physicsmap.app.ai.reasoningEffort
import com.physicsmap.app.data.model.ThemeMode
import com.physicsmap.app.ui.components.HardwareCard
import com.physicsmap.app.ui.components.LedDot
import com.physicsmap.app.ui.components.OledBay
import com.physicsmap.app.ui.theme.DarkHardwareColors
import com.physicsmap.app.ui.theme.HardwareColors
import com.physicsmap.app.ui.theme.LightHardwareColors
import com.physicsmap.app.ui.theme.LocalHardwareColors
import com.physicsmap.app.update.UpdateState
import com.physicsmap.app.viewmodel.ProviderState

internal enum class SettingsPage(val title: String, val code: String) {
    MODEL("口试模型", "MODEL"),
    USAGE("API 用量与费用", "USAGE"),
    APPEARANCE("外观与主题", "APPEARANCE"),
    DATA("数据与同步", "DATA"),
    UPDATE("应用更新", "UPDATE"),
}

@Composable
internal fun SettingsTitle(page: SettingsPage? = null, onBack: (() -> Unit)? = null) {
    val hw = LocalHardwareColors.current
    Row(verticalAlignment = Alignment.CenterVertically) {
        if (onBack != null) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "返回设置", tint = hw.inkPrimary)
            }
        }
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                LedDot(active = true, size = 6.dp)
                Text("PKM // ${page?.code ?: "SYSTEM"}", style = MaterialTheme.typography.labelSmall, color = hw.inkMuted)
            }
            Text(page?.title ?: "设置", style = MaterialTheme.typography.headlineLarge, color = hw.inkPrimary)
        }
    }
}

@Composable
internal fun SettingsOverview(
    activePage: SettingsPage?,
    theme: ThemeMode,
    provider: ProviderState,
    totalNodes: Int,
    update: UpdateState,
    onPage: (SettingsPage) -> Unit,
    onThemeChange: (ThemeMode) -> Unit,
) {
    val hw = LocalHardwareColors.current
    val profile = provider.active
    val configured = !provider.legacyKey && ProviderConfig.problem(profile, provider.key) == null
    val modelSelected = activePage == SettingsPage.MODEL
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SettingsTitle()
        OledBay(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
            .selectable(modelSelected, role = Role.Button) { onPage(SettingsPage.MODEL) }) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    LedDot(active = true, size = 6.dp)
                    Spacer(Modifier.width(7.dp))
                    Text(SettingsPage.MODEL.title, style = MaterialTheme.typography.titleSmall,
                        color = hw.oledOnSurface, modifier = Modifier.weight(1f))
                    Text(if (configured) "已配置" else "待配置", style = MaterialTheme.typography.bodySmall,
                        color = DarkHardwareColors.inkMuted)
                    Spacer(Modifier.width(4.dp))
                    Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null,
                        tint = if (modelSelected) hw.signalRed else hw.oledOnSurface, modifier = Modifier.size(20.dp))
                }
                Text(profile.model.ifBlank { "未选择模型" }, style = MaterialTheme.typography.labelLarge,
                    fontSize = 19.sp, lineHeight = 24.sp, maxLines = 2, overflow = TextOverflow.Ellipsis, color = hw.oledOnSurface)
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    val effort = profile.reasoningEffort?.label ?: "默认"
                    Text("${profile.protocol.shortCode}  ·  推理 $effort",
                        modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall,
                        color = DarkHardwareColors.inkMuted)
                    Canvas(Modifier.size(44.dp, 20.dp)) {
                        val levels = listOf(2, 4, 7, 4, 9, 6, 3, 5, 8, 4, 2)
                        val step = size.width / levels.size
                        levels.forEachIndexed { i, level ->
                            val x = step * (i + 0.5f)
                            val h = size.height * level / 20
                            drawLine(if (i == 4 || i == 8) hw.signalRed else hw.oledOnSurface,
                                Offset(x, center.y - h), Offset(x, center.y + h), strokeWidth = step * 0.5f)
                        }
                    }
                }
            }
        }

        if (activePage == null) {
            HardwareCard(Modifier.fillMaxWidth(), cornerRadius = 12.dp) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(SettingsPage.APPEARANCE.title, color = hw.inkPrimary,
                            style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                        Text(theme.label, color = hw.inkMuted, style = MaterialTheme.typography.labelMedium)
                    }
                    ThemeChoices(theme, compact = true, onThemeChange)
                }
            }
        }

        HardwareCard(Modifier.fillMaxWidth(), cornerRadius = 12.dp) {
            Column {
                SettingsRow(Icons.Rounded.QueryStats, SettingsPage.USAGE.title, "请求明细 · 用量统计 · 预估费用",
                    selected = activePage == SettingsPage.USAGE) { onPage(SettingsPage.USAGE) }
                SettingsDivider()
                if (activePage != null) {
                    SettingsRow(Icons.Rounded.Contrast, SettingsPage.APPEARANCE.title, theme.label,
                        selected = activePage == SettingsPage.APPEARANCE) { onPage(SettingsPage.APPEARANCE) }
                    SettingsDivider()
                }
                SettingsRow(Icons.Rounded.Backup, SettingsPage.DATA.title, "$totalNodes 个知识点 · 备份与恢复",
                    selected = activePage == SettingsPage.DATA) { onPage(SettingsPage.DATA) }
                SettingsDivider()
                val version = when {
                    update.available != null -> "有新版本"
                    update.automatic -> "自动检查已开启"
                    else -> "手动检查"
                }
                SettingsRow(Icons.Rounded.SystemUpdate, SettingsPage.UPDATE.title, "v${BuildConfig.VERSION_NAME} · $version",
                    selected = activePage == SettingsPage.UPDATE) { onPage(SettingsPage.UPDATE) }
            }
        }
    }
}

@Composable
internal fun SettingsDivider() {
    HorizontalDivider(Modifier.padding(start = 58.dp), color = LocalHardwareColors.current.hairline)
}

@Composable
internal fun SettingsRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    selected: Boolean = false,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    val hw = LocalHardwareColors.current
    Row(
        Modifier.fillMaxWidth()
            .background(if (selected) hw.moduleAltSurface else hw.moduleSurface)
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        val ink = if (enabled) hw.inkPrimary else hw.inkMuted
        Icon(icon, contentDescription = null, tint = if (selected) hw.signalRed else ink, modifier = Modifier.size(24.dp))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(title, style = MaterialTheme.typography.titleLarge, color = ink)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = hw.inkMuted)
        }
        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null,
            tint = if (selected) hw.signalRed else hw.inkMuted, modifier = Modifier.size(20.dp))
    }
}

@Composable
internal fun ThemeChoices(theme: ThemeMode, compact: Boolean, onSelect: (ThemeMode) -> Unit) {
    val hw = LocalHardwareColors.current
    @Composable
    fun Choice(mode: ThemeMode, modifier: Modifier) {
        val selected = mode == theme
        val name = when (mode) {
            ThemeMode.LIGHT_CHASSIS -> "浅色"
            ThemeMode.NOTHING_DARK -> "深色"
            ThemeMode.SYSTEM -> "跟随系统"
        }
        HardwareCard(
            modifier.clip(RoundedCornerShape(8.dp)).selectable(selected, role = Role.RadioButton) { onSelect(mode) },
            borderColor = if (selected) hw.signalRed else hw.hairline,
        ) {
            if (compact) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    ThemeSample(mode, Modifier.fillMaxWidth().height(64.dp))
                    Row(Modifier.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        if (selected) {
                            LedDot(active = true, size = 5.dp)
                            Spacer(Modifier.width(4.dp))
                        }
                        Text(name, style = MaterialTheme.typography.bodySmall, color = hw.inkPrimary)
                    }
                }
            } else {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    ThemeSample(mode, Modifier.size(100.dp, 82.dp).clip(RoundedCornerShape(6.dp)))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(name, style = MaterialTheme.typography.titleLarge, color = hw.inkPrimary)
                        Text(if (mode == ThemeMode.SYSTEM) "随设备切换深浅色" else mode.label,
                            style = MaterialTheme.typography.bodySmall, color = hw.inkMuted)
                    }
                    RadioButton(selected, onClick = null,
                        colors = RadioButtonDefaults.colors(selectedColor = hw.signalRed))
                }
            }
        }
    }
    if (compact) {
        Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min).selectableGroup(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ThemeMode.entries.forEach { Choice(it, Modifier.weight(1f).fillMaxHeight()) }
        }
    } else {
        Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            ThemeMode.entries.forEach { Choice(it, Modifier.fillMaxWidth()) }
        }
    }
}

/** A miniature of the dashboard, drawn with the actual chassis and display colors. */
@Composable
private fun ThemeSample(mode: ThemeMode, modifier: Modifier) {
    Canvas(modifier) {
        fun DrawScope.dashboard(colors: HardwareColors) {
            val w = size.width
            val h = size.height
            fun rect(x: Float, y: Float, width: Float, height: Float, color: Color) {
                drawRoundRect(color, Offset(w * x, h * y), Size(w * width, h * height), CornerRadius(2.dp.toPx()))
            }
            drawRect(colors.chassisBackground)
            rect(.1f, .12f, .8f, .38f, colors.oledSurface)
            rect(.17f, .21f, .23f, .035f, colors.oledOnSurface)
            repeat(12) { i ->
                rect(.17f + i * .056f, .35f, .04f, .05f, if (i < 5) colors.signalRed else colors.oledMuted)
            }
            repeat(2) { i ->
                val x = .1f + i * .43f
                rect(x, .56f, .37f, .28f, colors.moduleSurface)
                rect(x + .05f, .63f, .09f, .045f, if (i == 0) colors.signalRed else colors.inkPrimary)
                rect(x + .05f, .73f, .22f, .025f, colors.inkMuted)
            }
        }
        when (mode) {
            ThemeMode.LIGHT_CHASSIS -> dashboard(LightHardwareColors)
            ThemeMode.NOTHING_DARK -> dashboard(DarkHardwareColors)
            ThemeMode.SYSTEM -> {
                dashboard(LightHardwareColors)
                clipRect(left = center.x) { dashboard(DarkHardwareColors) }
            }
        }
    }
}
