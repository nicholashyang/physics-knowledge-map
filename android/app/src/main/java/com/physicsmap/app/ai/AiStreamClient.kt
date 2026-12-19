package com.physicsmap.app.ai

import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.AiProviderProtocol
import com.physicsmap.app.data.model.ConnectionTestResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.addJsonObject
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.put
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import okhttp3.sse.EventSource
import okhttp3.sse.EventSourceListener
import okhttp3.sse.EventSources
import java.util.concurrent.TimeUnit

data class ChatTurn(
    val role: String, // "user" or "assistant"
    val text: String,
    val imageBase64Jpeg: String? = null,
)

sealed interface AiStreamEvent {
    data class Delta(val text: String) : AiStreamEvent
    data class Error(val message: String) : AiStreamEvent
    data object Completed : AiStreamEvent
}

object AiProtocolCodec {
    private val jsonMediaType = "application/json; charset=utf-8".toMediaType()
    private val parser = Json { ignoreUnknownKeys = true }

    fun buildChatRequest(
        profile: AiProviderProfile,
        apiKey: String,
        systemPrompt: String,
        history: List<ChatTurn>,
    ): Request {
        val base = profile.baseUrl.trim().trimEnd('/')
        return when (profile.protocol) {
            AiProviderProtocol.GOOGLE_GEMINI -> {
                val url = "$base/models/${profile.model.trim()}:streamGenerateContent?alt=sse"
                val payload = buildGeminiPayload(systemPrompt, history)
                Request.Builder()
                    .url(url)
                    .header("x-goog-api-key", apiKey.trim())
                    .header("Accept", "text/event-stream")
                    .post(payload.toString().toRequestBody(jsonMediaType))
                    .build()
            }

            AiProviderProtocol.OPENAI_COMPATIBLE -> {
                val url = "$base/chat/completions"
                val payload = buildOpenAiPayload(profile.model.trim(), systemPrompt, history)
                val builder = Request.Builder()
                    .url(url)
                    .header("Accept", "text/event-stream")
                    .post(payload.toString().toRequestBody(jsonMediaType))
                if (apiKey.isNotBlank()) {
                    builder.header("Authorization", "Bearer ${apiKey.trim()}")
                }
                builder.build()
            }

            AiProviderProtocol.ANTHROPIC_CLAUDE -> {
                val url = "$base/messages"
                val payload = buildAnthropicPayload(profile.model.trim(), systemPrompt, history)
                Request.Builder()
                    .url(url)
                    .header("x-api-key", apiKey.trim())
                    .header("anthropic-version", "2023-06-01")
                    .header("Accept", "text/event-stream")
                    .post(payload.toString().toRequestBody(jsonMediaType))
                    .build()
            }
        }
    }

    fun buildPingRequest(profile: AiProviderProfile, apiKey: String): Request {
        val base = profile.baseUrl.trim().trimEnd('/')
        return when (profile.protocol) {
            AiProviderProtocol.GOOGLE_GEMINI -> {
                val url = "$base/models/${profile.model.trim()}:generateContent"
                val body = buildJsonObject {
                    put("contents", buildJsonArray {
                        addJsonObject {
                            put("role", "user")
                            put("parts", buildJsonArray {
                                addJsonObject { put("text", "Reply with OK.") }
                            })
                        }
                    })
                }
                Request.Builder()
                    .url(url)
                    .header("x-goog-api-key", apiKey.trim())
                    .post(body.toString().toRequestBody(jsonMediaType))
                    .build()
            }

            AiProviderProtocol.OPENAI_COMPATIBLE -> {
                val url = "$base/chat/completions"
                val body = buildJsonObject {
                    put("model", profile.model.trim())
                    put("max_tokens", 8)
                    put("messages", buildJsonArray {
                        addJsonObject {
                            put("role", "user")
                            put("content", "Reply with OK.")
                        }
                    })
                }
                val builder = Request.Builder()
                    .url(url)
                    .post(body.toString().toRequestBody(jsonMediaType))
                if (apiKey.isNotBlank()) {
                    builder.header("Authorization", "Bearer ${apiKey.trim()}")
                }
                builder.build()
            }

            AiProviderProtocol.ANTHROPIC_CLAUDE -> {
                val url = "$base/messages"
                val body = buildJsonObject {
                    put("model", profile.model.trim())
                    put("max_tokens", 8)
                    put("messages", buildJsonArray {
                        addJsonObject {
                            put("role", "user")
                            put("content", "Reply with OK.")
                        }
                    })
                }
                Request.Builder()
                    .url(url)
                    .header("x-api-key", apiKey.trim())
                    .header("anthropic-version", "2023-06-01")
                    .post(body.toString().toRequestBody(jsonMediaType))
                    .build()
            }
        }
    }

    fun buildOpenAiPayload(model: String, systemPrompt: String, history: List<ChatTurn>): JsonObject =
        buildJsonObject {
            put("model", model)
            put("stream", true)
            put("messages", buildJsonArray {
                addJsonObject {
                    put("role", "system")
                    put("content", systemPrompt)
                }
                for (turn in history) {
                    addJsonObject {
                        put("role", if (turn.role == "assistant") "assistant" else "user")
                        if (!turn.imageBase64Jpeg.isNullOrBlank()) {
                            put("content", buildJsonArray {
                                addJsonObject {
                                    put("type", "text")
                                    put("text", turn.text.ifBlank { "请审阅我的手写推导。" })
                                }
                                addJsonObject {
                                    put("type", "image_url")
                                    put("image_url", buildJsonObject {
                                        put("url", "data:image/jpeg;base64,${turn.imageBase64Jpeg}")
                                    })
                                }
                            })
                        } else {
                            put("content", turn.text)
                        }
                    }
                }
            })
        }

    fun buildGeminiPayload(systemPrompt: String, history: List<ChatTurn>): JsonObject =
        buildJsonObject {
            put("systemInstruction", buildJsonObject {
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

    fun buildAnthropicPayload(model: String, systemPrompt: String, history: List<ChatTurn>): JsonObject =
        buildJsonObject {
            put("model", model)
            put("max_tokens", 2048)
            put("stream", true)
            put("system", systemPrompt)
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

    fun parseSseDelta(protocol: AiProviderProtocol, data: String): String? {
        val trimmed = data.trim()
        if (trimmed.isEmpty() || trimmed == "[DONE]") return null
        return runCatching {
            val root = parser.parseToJsonElement(trimmed).jsonObject
            when (protocol) {
                AiProviderProtocol.OPENAI_COMPATIBLE -> {
                    val choices = root["choices"] as? JsonArray ?: return null
                    val first = choices.firstOrNull()?.jsonObject ?: return null
                    first["delta"]?.jsonObject?.get("content")?.jsonPrimitive?.contentOrNull
                }

                AiProviderProtocol.GOOGLE_GEMINI -> {
                    val candidates = root["candidates"]?.jsonArray ?: return null
                    val parts = candidates.firstOrNull()?.jsonObject
                        ?.get("content")?.jsonObject
                        ?.get("parts")?.jsonArray ?: return null
                    parts.mapNotNull { it.jsonObject["text"]?.jsonPrimitive?.contentOrNull }
                        .joinToString("")
                        .ifEmpty { null }
                }

                AiProviderProtocol.ANTHROPIC_CLAUDE -> {
                    val type = root["type"]?.jsonPrimitive?.contentOrNull
                    if (type == "content_block_delta") {
                        root["delta"]?.jsonObject?.get("text")?.jsonPrimitive?.contentOrNull
                    } else {
                        null
                    }
                }
            }
        }.getOrNull()
    }
}

class AiStreamClient(
    private val client: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(120, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build(),
) {
    fun streamOralExam(
        profile: AiProviderProfile,
        apiKey: String,
        systemPrompt: String,
        history: List<ChatTurn>,
    ): Flow<AiStreamEvent> = callbackFlow {
        if (profile.protocol != AiProviderProtocol.OPENAI_COMPATIBLE && apiKey.isBlank()) {
            trySend(AiStreamEvent.Error("请先在设置中填入 ${profile.protocol.displayName} API Key"))
            close()
            return@callbackFlow
        }

        val request = AiProtocolCodec.buildChatRequest(profile, apiKey, systemPrompt, history)
        val factory = EventSources.createFactory(client)
        var completedEmitted = false

        val source: EventSource = factory.newEventSource(
            request,
            object : EventSourceListener() {
                override fun onEvent(
                    eventSource: EventSource,
                    id: String?,
                    type: String?,
                    data: String,
                ) {
                    if (data.trim() == "[DONE]") {
                        if (!completedEmitted) {
                            completedEmitted = true
                            trySend(AiStreamEvent.Completed)
                        }
                        close()
                        return
                    }
                    val delta = AiProtocolCodec.parseSseDelta(profile.protocol, data)
                    if (!delta.isNullOrEmpty()) {
                        trySend(AiStreamEvent.Delta(delta))
                    }
                }

                override fun onClosed(eventSource: EventSource) {
                    if (!completedEmitted) {
                        completedEmitted = true
                        trySend(AiStreamEvent.Completed)
                    }
                    close()
                }

                override fun onFailure(
                    eventSource: EventSource,
                    t: Throwable?,
                    response: Response?,
                ) {
                    val code = response?.code
                    val errBody = runCatching { response?.body?.string()?.take(240) }.getOrNull().orEmpty()
                    val msg = buildString {
                        if (code != null) append("HTTP $code ")
                        if (!t?.message.isNullOrBlank()) append(t?.message)
                        if (errBody.isNotBlank()) append(" $errBody")
                    }.trim().ifBlank { "连接中断" }
                    trySend(AiStreamEvent.Error(msg))
                    close()
                }
            },
        )

        awaitClose {
            source.cancel()
        }
    }

    suspend fun testConnection(profile: AiProviderProfile, apiKey: String): ConnectionTestResult =
        withContext(Dispatchers.IO) {
            if (profile.protocol != AiProviderProtocol.OPENAI_COMPATIBLE && apiKey.isBlank()) {
                return@withContext ConnectionTestResult(false, 0L, "缺少 API Key")
            }
            val start = System.currentTimeMillis()
            val req = AiProtocolCodec.buildPingRequest(profile, apiKey)
            runCatching {
                client.newCall(req).execute().use { resp ->
                    val latency = System.currentTimeMillis() - start
                    if (resp.isSuccessful) {
                        ConnectionTestResult(true, latency, "OK · ${latency}ms")
                    } else {
                        ConnectionTestResult(false, latency, "HTTP ${resp.code}")
                    }
                }
            }.getOrElse { err ->
                val latency = System.currentTimeMillis() - start
                ConnectionTestResult(false, latency, err.message ?: "连接失败")
            }
        }
}
