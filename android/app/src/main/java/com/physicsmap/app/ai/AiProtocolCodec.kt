package com.physicsmap.app.ai

import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.AiProviderProtocol
import com.physicsmap.app.data.model.AiProviderProtocol.ANTHROPIC_CLAUDE
import com.physicsmap.app.data.model.AiProviderProtocol.GOOGLE_GEMINI
import com.physicsmap.app.data.model.AiProviderProtocol.OPENAI
import com.physicsmap.app.data.model.AiProviderProtocol.OPENAI_COMPATIBLE
import com.physicsmap.app.data.model.OpenAiEndpoint
import com.physicsmap.app.data.model.ReasoningEffort
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.addJsonObject
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

data class ChatTurn(val role: String, val text: String, val imageBase64Jpeg: String? = null)

internal data class StreamChunk(
    val text: String? = null,
    val done: Boolean = false,
    val error: String? = null,
    val chatFinish: Boolean = false,
)

private val JsonElement?.obj get() = this as? JsonObject
private val JsonElement?.items get() = (this as? JsonArray).orEmpty()
private val JsonElement?.text get() = (this as? JsonPrimitive)?.takeIf { it.isString }?.content
private val JsonObject.hasError get() = this["error"]?.let { it !is JsonNull } == true || this["type"].text == "error"
private val AiProviderProfile.responses get() = protocol.usesOpenAiFormat && endpoint == OpenAiEndpoint.RESPONSES

object AiProtocolCodec {
    private val jsonMediaType = "application/json; charset=utf-8".toMediaType()

    fun buildChatRequest(
        profile: AiProviderProfile,
        apiKey: String,
        systemPrompt: String,
        history: List<ChatTurn>,
    ): Request = buildRequest(profile, apiKey, systemPrompt, history, ping = false)

    fun buildPingRequest(profile: AiProviderProfile, apiKey: String): Request =
        buildRequest(profile, apiKey, "", listOf(ChatTurn("user", "Reply with OK.")), ping = true)

    private fun buildRequest(
        profile: AiProviderProfile,
        apiKey: String,
        system: String,
        history: List<ChatTurn>,
        ping: Boolean,
    ): Request {
        ProviderConfig.problem(profile, apiKey)?.let { throw IllegalArgumentException(it) }
        val base = profile.baseUrl.trim().trimEnd('/')
        val model = profile.model.trim()
        val key = apiKey.trim()
        val request = Request.Builder()
        // Keep connection probes small and independent of the oral exam's reasoning setting.
        val effort = when {
            !ping -> profile.reasoningEffort
            profile.protocol == OPENAI && model == "gpt-6-luna" -> ReasoningEffort.NONE
            else -> null
        }
        if (!ping) request.header("Accept", "text/event-stream")
        val payload = when (profile.protocol) {
            OPENAI, OPENAI_COMPATIBLE -> {
                request.url("$base/${profile.endpoint.path}")
                if (key.isNotEmpty()) request.header("Authorization", "Bearer $key")
                openAiPayload(profile, system, history, ping, effort)
            }
            GOOGLE_GEMINI -> {
                val operation = if (ping) "generateContent" else "streamGenerateContent?alt=sse"
                request.url("$base/models/$model:$operation").header("x-goog-api-key", key)
                buildGeminiPayload(system, history, effort)
            }
            ANTHROPIC_CLAUDE -> {
                request.url("$base/messages")
                    .header("x-api-key", key)
                    .header("anthropic-version", "2023-06-01")
                buildAnthropicPayload(model, system, history, ping, effort)
            }
        }
        return request.post(payload.toString().toRequestBody(jsonMediaType)).build()
    }

    private fun openAiPayload(
        profile: AiProviderProfile,
        system: String,
        history: List<ChatTurn>,
        ping: Boolean,
        effort: ReasoningEffort?,
    ): JsonObject = buildJsonObject {
        val official = profile.protocol == OPENAI
        val responses = profile.responses
        val model = profile.model.trim()
        put("model", model)
        put("stream", !ping)
        if (official) put("store", false)
        if (!ping && !responses && (official || ProviderConfig.isDeepSeek(profile) || profile.requestStreamUsage)) {
            put("stream_options", buildJsonObject { put("include_usage", true) })
        }
        if (ping) {
            // Custom Chat Completions servers vary in their support for token limits.
            if (responses) put("max_output_tokens", 512)
            else if (official) put("max_completion_tokens", 512)
        }
        if (effort != null) {
            val value = effort.name.lowercase()
            when {
                responses -> put("reasoning", buildJsonObject { put("effort", value) })
                ProviderConfig.isDeepSeek(profile) && effort == ReasoningEffort.NONE ->
                    put("thinking", buildJsonObject { put("type", "disabled") })
                else -> put("reasoning_effort", value)
            }
        }
        if (responses && system.isNotBlank()) put("instructions", system)
        put(if (responses) "input" else "messages", buildJsonArray {
            if (!responses && system.isNotBlank()) addJsonObject {
                put("role", if (official) "developer" else "system")
                put("content", system)
            }
            for (turn in history) addJsonObject {
                val assistant = turn.role == "assistant"
                put("role", if (assistant) "assistant" else "user")
                if (!assistant && !turn.imageBase64Jpeg.isNullOrBlank()) {
                    val url = "data:image/jpeg;base64,${turn.imageBase64Jpeg}"
                    put("content", buildJsonArray {
                        addJsonObject {
                            put("type", if (responses) "input_text" else "text")
                            put("text", turn.text.ifBlank { "请审阅我的手写推导。" })
                        }
                        addJsonObject {
                            put("type", if (responses) "input_image" else "image_url")
                            if (responses) put("image_url", url)
                            else put("image_url", buildJsonObject { put("url", url) })
                        }
                    })
                } else put("content", turn.text)
            }
        })
    }

    fun buildGeminiPayload(
        systemPrompt: String,
        history: List<ChatTurn>,
        effort: ReasoningEffort? = null,
    ): JsonObject =
        buildJsonObject {
            if (effort != null) put("generationConfig", buildJsonObject {
                put("thinkingConfig", buildJsonObject { put("thinkingLevel", effort.name) })
            })
            if (systemPrompt.isNotBlank()) put("systemInstruction", buildJsonObject {
                put("parts", buildJsonArray {
                    addJsonObject { put("text", systemPrompt) }
                })
            })
            put("contents", buildJsonArray {
                for (turn in history) {
                    addJsonObject {
                        put("role", if (turn.role == "assistant") "model" else "user")
                        put("parts", buildJsonArray {
                            if (turn.text.isNotBlank() || turn.imageBase64Jpeg.isNullOrBlank()) {
                                addJsonObject { put("text", turn.text.ifBlank { "请审阅我的手写推导。" }) }
                            }
                            if (!turn.imageBase64Jpeg.isNullOrBlank()) {
                                addJsonObject {
                                    put("inline_data", buildJsonObject {
                                        put("mime_type", "image/jpeg")
                                        put("data", turn.imageBase64Jpeg)
                                    })
                                }
                            }
                        })
                    }
                }
            })
        }

    fun buildAnthropicPayload(
        model: String,
        systemPrompt: String,
        history: List<ChatTurn>,
        ping: Boolean = false,
        effort: ReasoningEffort? = null,
    ): JsonObject =
        buildJsonObject {
            if (effort != null) put("output_config", buildJsonObject { put("effort", effort.name.lowercase()) })
            put("model", model)
            put("max_tokens", if (ping) 512 else 4096)
            put("stream", !ping)
            if (systemPrompt.isNotBlank()) put("system", systemPrompt)
            put("messages", buildJsonArray {
                for (turn in history) {
                    addJsonObject {
                        put("role", if (turn.role == "assistant") "assistant" else "user")
                        if (!turn.imageBase64Jpeg.isNullOrBlank()) {
                            put("content", buildJsonArray {
                                addJsonObject {
                                    put("type", "image")
                                    put("source", buildJsonObject {
                                        put("type", "base64")
                                        put("media_type", "image/jpeg")
                                        put("data", turn.imageBase64Jpeg)
                                    })
                                }
                                addJsonObject {
                                    put("type", "text")
                                    put("text", turn.text.ifBlank { "请审阅我的手写推导。" })
                                }
                            })
                        } else {
                            put("content", turn.text)
                        }
                    }
                }
            })
        }

    private fun geminiText(root: JsonObject): String? {
        val parts = root["candidates"].items.firstOrNull().obj?.get("content").obj?.get("parts").items
        return parts.mapNotNull { part ->
            part.obj?.takeIf { it["thought"] != JsonPrimitive(true) }?.get("text").text
        }.joinToString("").ifEmpty { null }
    }

    fun hasReply(profile: AiProviderProfile, body: String): Boolean = hasReply(profile, body, null)

    internal fun hasReply(profile: AiProviderProfile, body: String, usage: UsageReader?): Boolean {
        val root = runCatching { Json.parseToJsonElement(body).obj }.getOrNull() ?: return false
        usage?.accept(root, root["type"].text)
        if (root.hasError) return false
        return when (profile.protocol) {
            GOOGLE_GEMINI -> root["candidates"].items.firstOrNull().obj?.get("finishReason").text in setOf(null, "STOP") &&
                !geminiText(root).isNullOrBlank()
            ANTHROPIC_CLAUDE -> root["stop_reason"].text !in setOf("max_tokens", "refusal") && root["content"].items.any {
                it.obj?.get("type").text == "text" && !it.obj?.get("text").text.isNullOrBlank()
            }
            OPENAI, OPENAI_COMPATIBLE -> if (profile.responses) {
                root["status"].text == "completed" && root["output"].items.any { item ->
                    item.obj?.get("type").text == "message" && item.obj?.get("content").items.any {
                        it.obj?.get("type").text == "output_text" && !it.obj?.get("text").text.isNullOrBlank()
                    }
                }
            } else {
                val choice = root["choices"].items.firstOrNull().obj
                choice?.get("finish_reason").text in setOf(null, "stop") &&
                    !choice?.get("message").obj?.get("content").text.isNullOrBlank()
            }
        }
    }

    fun parseSseDelta(protocol: AiProviderProtocol, data: String): String? =
        chunk(protocol, data).text

    internal fun chunk(
        protocol: AiProviderProtocol, data: String, event: String? = null, usage: UsageReader? = null,
    ): StreamChunk {
        if (data.trim() == "[DONE]") return StreamChunk(done = true)
        val root = runCatching { Json.parseToJsonElement(data).obj }.getOrNull()
        val type = root?.get("type").text ?: event
        // Intermediate counters can cover only part of an answer. A dropped stream must not
        // turn these counters into a final charge. Usage-only frames have no candidate/choice.
        if (root != null && usage != null) {
            val partial = when (protocol) {
                GOOGLE_GEMINI -> root["candidates"].items.firstOrNull().obj?.let { it["finishReason"].text == null }
                OPENAI, OPENAI_COMPATIBLE -> root["choices"].items.firstOrNull().obj?.let { it["finish_reason"].text == null }
                ANTHROPIC_CLAUDE -> false
            }
            if (partial != true) usage.accept(root, type)
        }
        if (event == "error" || type in setOf("error", "response.failed", "response.incomplete") || root?.hasError == true) {
            return StreamChunk(error = "服务未能完成回答，请检查模型、额度或稍后重试")
        }
        if (root == null) return if (data.isBlank() || event == "ping") StreamChunk()
            else StreamChunk(error = "回答格式异常，未保存不完整的评定")
        return when (protocol) {
            OPENAI, OPENAI_COMPATIBLE -> when (type) {
                "response.output_text.delta" -> StreamChunk(root["delta"].text)
                "response.refusal.delta", "response.refusal.done" -> StreamChunk(error = "模型拒绝了此次请求，请调整提问后重试")
                "response.completed" -> {
                    val response = root["response"].obj
                    if (response?.hasError == true || response?.get("status").text !in setOf(null, "completed")) {
                        StreamChunk(error = "服务未能完成回答，请重试")
                    } else StreamChunk(done = true)
                }
                else -> {
                    val choice = root["choices"].items.firstOrNull().obj
                    val finish = choice?.get("finish_reason").text
                    if (finish != null && finish != "stop") {
                        StreamChunk(error = "回答被截断，未保存不完整的评定", chatFinish = true)
                    } else StreamChunk(choice?.get("delta").obj?.get("content").text, chatFinish = finish == "stop")
                }
            }
            GOOGLE_GEMINI -> {
                val finish = root["candidates"].items.firstOrNull().obj?.get("finishReason").text
                if (finish != null && finish != "STOP") StreamChunk(error = "Gemini 未能完成回答")
                else StreamChunk(geminiText(root), done = finish == "STOP")
            }
            ANTHROPIC_CLAUDE -> when (type) {
                "content_block_delta" -> StreamChunk(root["delta"].obj?.get("text").text)
                "message_stop" -> StreamChunk(done = true)
                "message_delta" -> if (root["delta"].obj?.get("stop_reason").text in setOf("max_tokens", "refusal")) {
                    StreamChunk(error = "回答被截断，未保存不完整的评定")
                } else StreamChunk()
                else -> StreamChunk()
            }
        }
    }
}
