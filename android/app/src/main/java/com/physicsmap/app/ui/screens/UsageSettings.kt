package com.physicsmap.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.physicsmap.app.data.local.ApiUsageEntity
import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.ui.ConfirmationDialog
import com.physicsmap.app.ui.components.OledBay
import com.physicsmap.app.ui.theme.DarkHardwareColors
import com.physicsmap.app.ui.theme.LocalHardwareColors
import com.physicsmap.app.viewmodel.UsagePeriod
import com.physicsmap.app.viewmodel.UsageReport
import com.physicsmap.app.viewmodel.UsageTotals
import java.math.BigDecimal
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

private val callTime = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss", Locale.ROOT)
private fun Long.grouped() = String.format(Locale.US, "%,d", this)
private fun Long?.usd() = if (this == null) "—" else "$" + BigDecimal.valueOf(this, 9).stripTrailingZeros().toPlainString()

internal fun LazyListScope.usageItems(
    period: UsagePeriod,
    onPeriod: (UsagePeriod) -> Unit,
    report: UsageReport?,
    active: AiProviderProfile,
    onUpdate: (AiProviderProfile) -> Unit,
    onClear: () -> Unit,
) {
    item {
        Row(Modifier.fillMaxWidth().selectableGroup(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            UsagePeriod.entries.forEach {
                ChoiceChip(it.label, period == it, Modifier.weight(1f), narrow = true) { onPeriod(it) }
            }
        }
    }
    if (report == null) {
        item { Text("正在读取用量…", color = LocalHardwareColors.current.inkMuted) }
        return
    }
    report.warning?.let { message ->
        item { Text(message, color = LocalHardwareColors.current.signalRed) }
    }
    item { UsageSummary(report.total) }
    item { RateEditor(active, onUpdate) }
    if (report.calls.isEmpty()) return
    item {
        SettingsCard {
            val hw = LocalHardwareColors.current
            Text("按模型汇总", style = MaterialTheme.typography.titleLarge, color = hw.inkPrimary)
            report.byModel.forEach { (key, totals) ->
                HorizontalDivider(color = hw.hairline)
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("${key.first} · ${key.second}", style = MaterialTheme.typography.titleMedium, color = hw.inkPrimary)
                    Text("${totals.count} 次  ·  ${totals.priced} 次已估算  ${totals.nanoUsd.usd()}",
                        style = MaterialTheme.typography.bodyMedium, color = hw.inkPrimary)
                    if (totals.missingUsage < totals.count) TokenLine(totals.input, totals.output)
                }
            }
        }
    }
    item { HistoryHeading(onClear) }
    items(report.calls, key = { it.id }) { call ->
        val hw = LocalHardwareColors.current
        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(callTime.format(Instant.ofEpochMilli(call.startedAt).atZone(ZoneId.systemDefault())),
                style = MaterialTheme.typography.labelSmall, color = hw.inkMuted)
            Text("${call.provider} · ${call.model}", style = MaterialTheme.typography.titleMedium, color = hw.inkPrimary)
            val label = if (call.probe) "测试连接" else "口试"
            val cost = when {
                call.tokens == null -> "用量未知"
                call.estimateNanoUsd == null -> "缺少单价"
                else -> "预估 ${call.estimateNanoUsd.usd()}"
            }
            Text("$label · ${call.status.label} · $cost", style = MaterialTheme.typography.bodyMedium, color = hw.inkPrimary)
            call.tokens?.let {
                TokenLine(it.inputTokens, it.outputTokens)
                val extra = listOfNotNull(
                    if (it.cachedTokens > 0) "缓存命中 ${it.cachedTokens.grouped()}" else null,
                    if (it.writeTokens > 0) "缓存写入 ${it.writeTokens.grouped()}" else null,
                    if (it.reasoningTokens > 0) "推理 ${it.reasoningTokens.grouped()}" else null,
                )
                if (extra.isNotEmpty()) Text(extra.joinToString(" · "), style = MaterialTheme.typography.bodySmall, color = hw.inkMuted)
            }
            HorizontalDivider(Modifier.padding(top = 6.dp), color = hw.hairline)
        }
    }
}

@Composable
private fun TokenLine(input: Long, output: Long) {
    Text("输入 ${input.grouped()}  ·  输出 ${output.grouped()} tokens",
        style = MaterialTheme.typography.bodySmall, color = LocalHardwareColors.current.inkMuted)
}

@Composable
private fun UsageSummary(totals: UsageTotals) {
    val hw = LocalHardwareColors.current
    val muted = DarkHardwareColors.inkMuted
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OledBay(Modifier.fillMaxWidth()) {
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("预估费用 · USD", style = MaterialTheme.typography.titleSmall, color = muted)
                Text(totals.nanoUsd.usd(), style = MaterialTheme.typography.labelLarge, fontSize = 24.sp,
                    lineHeight = 30.sp, color = hw.oledOnSurface)
                if (totals.count == 0) {
                    Text("这段时间还没有请求", style = MaterialTheme.typography.bodyMedium, color = hw.oledOnSurface)
                } else {
                    Text("共 ${totals.count} 次  ·  口试 ${totals.count - totals.probes}  ·  测试连接 ${totals.probes}",
                        style = MaterialTheme.typography.titleMedium, color = hw.oledOnSurface)
                    Text("成功 ${totals.success}  ·  失败 ${totals.failed}  ·  已停止 ${totals.cancelled}",
                        style = MaterialTheme.typography.bodySmall, color = muted)
                    if (totals.missingUsage < totals.count) {
                        HorizontalDivider(color = DarkHardwareColors.hairline)
                        Text("已知用量 ${(totals.input + totals.output).grouped()} tokens",
                            style = MaterialTheme.typography.titleMedium, color = hw.oledOnSurface)
                        Row(Modifier.fillMaxWidth()) {
                            listOf("输入" to totals.input, "输出" to totals.output).forEach { (label, value) ->
                                Column(Modifier.weight(1f)) {
                                    Text("$label tokens", style = MaterialTheme.typography.bodySmall, color = muted)
                                    Text(value.grouped(), style = MaterialTheme.typography.labelLarge, color = hw.oledOnSurface)
                                }
                            }
                        }
                        Text("其中缓存命中 ${totals.cached.grouped()}  ·  推理 ${totals.reasoning.grouped()}",
                            style = MaterialTheme.typography.bodySmall, color = muted)
                    }
                }
            }
        }
        if (totals.priced < totals.count) {
            Text("已估算 ${totals.priced} / ${totals.count} 次。用量未知 ${totals.missingUsage} 次，缺少单价 ${totals.missingPrice} 次，均未计入费用。",
                color = hw.inkPrimary, style = MaterialTheme.typography.bodySmall)
        }
        Text("仅统计本机发起的模型请求。按服务返回的用量估算，免费额度和折扣可能影响实付金额，以服务商账单为准。",
            color = hw.inkMuted, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun HistoryHeading(onClear: () -> Unit) {
    val hw = LocalHardwareColors.current
    var confirm by rememberSaveable { mutableStateOf(false) }
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text("请求明细", color = hw.inkPrimary, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
        TextButton(onClick = { confirm = true }) { Text("清空全部记录", color = hw.signalRed) }
    }
    if (confirm) ConfirmationDialog(
        title = "清空全部用量记录？",
        message = "将删除本机所有时间段的 API 用量和费用记录，无法撤销。口试记录、学习进度和单价设置会保留。",
        confirm = "全部清空",
        onConfirm = {
            confirm = false
            onClear()
        },
        onDismiss = { confirm = false },
    )
}
