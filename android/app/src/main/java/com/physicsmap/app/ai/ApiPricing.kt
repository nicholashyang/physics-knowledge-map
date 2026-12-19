package com.physicsmap.app.ai

import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.AiProviderProtocol.*
import com.physicsmap.app.data.model.TokenRates
import java.time.Instant
import java.time.ZoneOffset

val AiProviderProfile.customRate get() = customRates[model.trim()]

fun AiProviderProfile.withRate(rate: TokenRates?): AiProviderProfile {
    val key = model.trim()
    return copy(customRates = if (rate == null) customRates - key else customRates + (key to rate))
}

// Standard paid rates checked 2026-12-19. See README for the providers' price sheets.
// Never infer official pricing from the model name alone on a third-party gateway.
fun AiProviderProfile.ratesAt(startedAt: Long, inputTokens: Long): TokenRates? {
    customRate?.let { return it }
    val base = baseUrl.trim().trimEnd('/')
    val id = model.trim()
    if (protocol == OPENAI_COMPATIBLE) {
        if (base !in setOf("https://api.deepseek.com", "https://api.deepseek.com/v1")) return null
        // Public holidays can lower the actual charge during a weekday peak.
        val utc = Instant.ofEpochMilli(startedAt).atOffset(ZoneOffset.UTC)
        val peak = utc.dayOfWeek.value <= 5 && (utc.hour in 1..3 || utc.hour in 6..9)
        return when (id) {
            "deepseek-flash" -> if (peak) TokenRates(300, 6, 1200) else TokenRates(150, 3, 600)
            "deepseek-v4-pro" -> if (peak) TokenRates(1320, 44, 3960) else TokenRates(660, 22, 1980)
            else -> null
        }
    }
    if (base != protocol.defaultBaseUrl) return null
    val long = inputTokens > 272_000
    return when (protocol) {
        OPENAI -> when (id) {
            "gpt-6-luna" -> if (long) TokenRates(200, 20, 750, 250, 500) else TokenRates(100, 10, 500, 125, 250)
            "gpt-6.2-sol" -> if (long) TokenRates(4000, 200, 15000, 5000, 10000) else TokenRates(2000, 100, 10000, 2500, 5000)
            "gpt-5.4-mini" -> TokenRates(750, 75, 4500)
            else -> null
        }
        GOOGLE_GEMINI -> when (id) {
            "gemini-4-hydrogen" -> TokenRates(1500, 75, 7500)
            "gemini-4-carbon" -> TokenRates(4000, 200, 20000)
            "gemini-4-neon" -> TokenRates(3000, 150, 15000)
            else -> null
        }
        ANTHROPIC_CLAUDE -> when (id) {
            "claude-sonnet-5-5" -> TokenRates(2000, 100, 10000, 2500, 4000)
            "claude-haiku-5-5" -> if (inputTokens > 100_000) TokenRates(500, 50, 2500, 625, 1000)
                else TokenRates(100, 10, 500, 125, 200)
            "claude-opus-5-5" -> TokenRates(4000, 200, 20000, 5000, 8000)
            else -> null
        }
        else -> null
    }
}
