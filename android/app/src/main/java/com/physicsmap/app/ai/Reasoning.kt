package com.physicsmap.app.ai

import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.AiProviderProtocol.ANTHROPIC_CLAUDE
import com.physicsmap.app.data.model.AiProviderProtocol.GOOGLE_GEMINI
import com.physicsmap.app.data.model.AiProviderProtocol.OPENAI
import com.physicsmap.app.data.model.AiProviderProtocol.OPENAI_COMPATIBLE
import com.physicsmap.app.data.model.OpenAiEndpoint
import com.physicsmap.app.data.model.ReasoningEffort
import com.physicsmap.app.data.model.ReasoningEffort.*

private val standard = listOf(LOW, MEDIUM, HIGH)
private val extended = standard + XHIGH
private val full = extended + MAX

/** The settings picker and the request encoder must agree, even after a model or endpoint change. */
fun AiProviderProfile.effortOptions(): List<ReasoningEffort> {
    val id = model.trim()
    return when (protocol) {
        GOOGLE_GEMINI -> when (id) {
            "gemini-4-hydrogen", "gemini-4-neon", "gemini-helium" -> extended
            "gemini-4-carbon", "gemini-3.8-flash", "gemini-3.6-flash" -> standard
            else -> emptyList()
        }
        ANTHROPIC_CLAUDE -> when (id) {
            "claude-sonnet-5-5", "claude-haiku-5-5", "claude-opus-5-5",
            "claude-sonnet-5", "claude-opus-5", "claude-opus-4-7" -> full
            "claude-sonnet-4-6", "claude-opus-4-6" -> standard + MAX
            else -> emptyList()
        }
        OPENAI, OPENAI_COMPATIBLE -> if (ProviderConfig.isDeepSeek(this)) {
            if (id in ProviderConfig.models(this)) listOf(NONE, LOW, HIGH, MAX) else emptyList()
        } else when (id) {
            "gpt-6-luna" -> listOf(NONE) + full
            "gpt-6.3-astra" -> if (endpoint == OpenAiEndpoint.RESPONSES) full else extended
            "gpt-6.2-sol", "gpt-6.2-astra", "gpt-6.1-sol", "gpt-6-astra" -> full
            "gpt-5.4", "gpt-5.4-mini", "gpt-5.5" -> listOf(NONE) + extended
            else -> emptyList()
        }
    }
}

val AiProviderProfile.reasoningEffort: ReasoningEffort?
    get() = reasoningEfforts[model.trim()]?.takeIf { it in effortOptions() }

fun AiProviderProfile.withReasoningEffort(effort: ReasoningEffort?): AiProviderProfile {
    val id = model.trim()
    require(effort == null || effort in effortOptions())
    return copy(reasoningEfforts = if (effort == null) reasoningEfforts - id else reasoningEfforts + (id to effort))
}
