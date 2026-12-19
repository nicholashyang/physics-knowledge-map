package com.physicsmap.app.ai

import com.physicsmap.app.data.model.AiProviderProtocol
import com.physicsmap.app.data.model.AiProviderProtocol.*
import com.physicsmap.app.data.model.TokenUsage
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.longOrNull

/** One reader per request. Stream counters are cumulative snapshots, never increments. */
internal class UsageReader(private val protocol: AiProviderProtocol) {
    @Volatile var tokens: TokenUsage? = null
        private set
    private var claudeStart: JsonObject? = null

    fun accept(root: JsonObject, type: String?) {
        try {
            val usage = root.obj("usage")
            val snapshot = when (protocol) {
                OPENAI, OPENAI_COMPATIBLE -> {
                    val response = root.obj("response")
                    if (response != null && type !in setOf("response.completed", "response.failed", "response.incomplete")) return
                    openAi(response?.obj("usage") ?: usage ?: return)
                }
                GOOGLE_GEMINI -> gemini(root.obj("usageMetadata") ?: return)
                ANTHROPIC_CLAUDE -> when (type) {
                    "message_start" -> {
                        // The first output count is provisional. Wait for the cumulative message_delta.
                        claudeStart = root.obj("message")?.obj("usage")
                        return
                    }
                    "message_delta" -> {
                        if (usage?.containsKey("output_tokens") != true) return
                        claude(JsonObject(claudeStart.orEmpty() + usage))
                    }
                    else -> claude(usage ?: return)
                }
            }
            require(snapshot.cachedTokens + snapshot.writeTokens <= snapshot.inputTokens)
            require(snapshot.longWriteTokens <= snapshot.writeTokens)
            require(snapshot.reasoningTokens <= snapshot.outputTokens)
            tokens = snapshot
        } catch (_: IllegalArgumentException) {
            // Bad or incomplete accounting metadata must never invalidate the model's text.
            tokens = null
        }
    }

    private fun openAi(usage: JsonObject): TokenUsage {
        val chat = "prompt_tokens" in usage
        val input = usage.obj(if (chat) "prompt_tokens_details" else "input_tokens_details")
        val output = usage.obj(if (chat) "completion_tokens_details" else "output_tokens_details")
        return TokenUsage(
            inputTokens = usage.count(if (chat) "prompt_tokens" else "input_tokens"),
            outputTokens = usage.count(if (chat) "completion_tokens" else "output_tokens"),
            cachedTokens = input?.optional("cached_tokens") ?: usage.optional("prompt_cache_hit_tokens") ?: 0,
            writeTokens = input?.optional("cache_write_tokens") ?: 0,
            longWriteTokens = input?.obj("cache_write_tokens_details")?.optional("ttl_12h_tokens") ?: 0,
            reasoningTokens = output?.optional("reasoning_tokens") ?: 0,
        )
    }

    private fun gemini(usage: JsonObject): TokenUsage {
        val input = usage.count("promptTokenCount") + (usage.optional("toolUsePromptTokenCount") ?: 0)
        val thoughts = usage.optional("thoughtsTokenCount") ?: 0
        val output = usage.optional("totalTokenCount")?.minus(input)
            ?: (usage.count("candidatesTokenCount") + thoughts)
        return TokenUsage(input, output, usage.optional("cachedContentTokenCount") ?: 0, reasoningTokens = thoughts)
    }

    private fun claude(usage: JsonObject): TokenUsage {
        val reads = usage.optional("cache_read_input_tokens") ?: 0
        val writes = usage.optional("cache_creation_input_tokens") ?: 0
        return TokenUsage(
            inputTokens = usage.count("input_tokens") + reads + writes,
            outputTokens = usage.count("output_tokens"),
            cachedTokens = reads,
            writeTokens = writes,
            longWriteTokens = usage.obj("cache_creation")?.optional("ephemeral_1h_input_tokens") ?: 0,
        )
    }

    private fun JsonObject.obj(key: String) = get(key) as? JsonObject
    private fun JsonObject.optional(key: String) = if (key in this) count(key) else null
    private fun JsonObject.count(key: String): Long {
        val field = get(key) as? JsonPrimitive
        val value = requireNotNull(field?.takeUnless { it.isString }?.longOrNull)
        require(value in 0..Int.MAX_VALUE.toLong())
        return value
    }
}
