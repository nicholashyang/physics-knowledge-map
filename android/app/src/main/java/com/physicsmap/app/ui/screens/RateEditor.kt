package com.physicsmap.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.physicsmap.app.ai.ProviderConfig
import com.physicsmap.app.ai.customRate
import com.physicsmap.app.ai.ratesAt
import com.physicsmap.app.ai.withRate
import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.TokenRates
import com.physicsmap.app.ui.theme.LocalHardwareColors
import java.math.BigDecimal

private fun Long.rateText() = BigDecimal.valueOf(this, 3).stripTrailingZeros().toPlainString()

@Composable
internal fun RateEditor(active: AiProviderProfile, onUpdate: (AiProviderProfile) -> Unit) {
    val hw = LocalHardwareColors.current
    val muted = MaterialTheme.typography.bodySmall
    val valid = ProviderConfig.addressProblem(active) == null && ProviderConfig.modelProblem(active) == null
    val custom = active.customRate
    val rate = active.ratesAt(System.currentTimeMillis(), 0)
    key(active.id, active.model, active.baseUrl, custom) {
        var editing by rememberSaveable { mutableStateOf(false) }
        SettingsCard {
            Text("当前模型单价", style = MaterialTheme.typography.titleLarge, color = hw.inkPrimary)
            if (!valid) {
                Text("请先在「口试模型」填写服务地址和模型名称。", color = hw.inkMuted, style = muted)
                return@SettingsCard
            }
            Text("${active.name} · ${active.model}", style = MaterialTheme.typography.titleMedium, color = hw.inkPrimary)
            if (rate != null) {
                val source = if (custom != null) "自定义" else "内置参考价"
                Text("$source · 美元 / 百万 tokens", style = muted, color = hw.inkMuted)
                Text("输入 ${rate.input.rateText()}  ·  缓存命中 ${rate.cached.rateText()}  ·  输出 ${rate.output.rateText()}",
                    style = MaterialTheme.typography.bodyMedium, color = hw.inkPrimary)
                if (custom == null) {
                    val note = when {
                        ProviderConfig.isDeepSeek(active) -> "显示当前时段价格。按工作日和时段估算，未扣除节假日优惠。"
                        active.model.trim() == "claude-haiku-5-5" -> "输入超过 10 万 tokens 时自动切换长文本单价。"
                        active.model.trim() in setOf("gpt-6-luna", "gpt-6.2-sol") -> "输入超过 27.2 万 tokens 时自动切换长文本单价。"
                        else -> null
                    }
                    if (note != null) Text(note, style = muted, color = hw.inkMuted)
                }
            } else {
                Text("此模型暂无内置单价。填写后即可估算后续费用。", color = hw.inkMuted, style = muted)
            }
            if (editing) {
                var input by rememberSaveable { mutableStateOf(rate?.input?.rateText().orEmpty()) }
                var cached by rememberSaveable { mutableStateOf(rate?.cached?.rateText().orEmpty()) }
                var output by rememberSaveable { mutableStateOf(rate?.output?.rateText().orEmpty()) }
                val inputRate = TokenRates.parseRate(input)
                val cachedRate = if (cached.isBlank()) inputRate else TokenRates.parseRate(cached)
                val outputRate = TokenRates.parseRate(output)
                Text("每百万 tokens 的美元单价，最多 3 位小数。固定单价仅影响本配置当前模型的新请求。缓存写入按输入价计算。",
                    color = hw.inkMuted, style = muted)
                RateField("输入", input) { input = it }
                RateField("缓存命中（留空同输入）", cached) { cached = it }
                RateField("输出", output) { output = it }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        enabled = inputRate != null && cachedRate != null && outputRate != null,
                        onClick = {
                            if (inputRate != null && cachedRate != null && outputRate != null) {
                                onUpdate(active.withRate(TokenRates(inputRate, cachedRate, outputRate)))
                                editing = false
                            }
                        },
                    ) { Text("保存单价") }
                    TextButton(onClick = { editing = false }) { Text("取消") }
                }
            } else {
                Row {
                    TextButton(onClick = { editing = true }) { Text("设置单价") }
                    if (custom != null) {
                        TextButton(onClick = { onUpdate(active.withRate(null)) }) { Text("恢复默认") }
                    }
                }
            }
        }
    }
}

@Composable
private fun RateField(label: String, value: String, onChange: (String) -> Unit) {
    OutlinedTextField(
        value, { onChange(it.replace(',', '.')) },
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        singleLine = true,
        isError = value.isNotBlank() && TokenRates.parseRate(value) == null,
    )
}
