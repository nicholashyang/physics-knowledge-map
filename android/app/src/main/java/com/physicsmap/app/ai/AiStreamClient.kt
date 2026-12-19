package com.physicsmap.app.ai

import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.ConnectionTestResult
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.channels.trySendBlocking
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.suspendCancellableCoroutine
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Response
import okhttp3.sse.EventSource
import okhttp3.sse.EventSourceListener
import okhttp3.sse.EventSources
import java.io.IOException
import java.net.SocketTimeoutException
import java.util.concurrent.TimeUnit
import kotlin.coroutines.resume

sealed interface AiStreamEvent {
    data class Delta(val text: String) : AiStreamEvent
    data class Error(val message: String) : AiStreamEvent
    data object Completed : AiStreamEvent
}

class AiStreamClient(client: OkHttpClient = OkHttpClient()) {
    // A redirect must never forward an API key or an exam transcript to another destination.
    private val http = client.newBuilder()
        .followRedirects(false)
        .followSslRedirects(false)
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(120, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    private fun failure(code: Int?, cause: Throwable? = null): String = when (code) {
        in 300..399 -> "地址发生重定向，已阻止转发密钥，请检查基础地址"
        400, 422 -> "请求格式或模型参数不受支持，请检查模型与接口（$code）"
        401 -> "认证失败，请检查密钥和服务地址（401）"
        403 -> "无权使用此服务或模型（403）"
        404 -> "接口或模型不存在，请核对地址和模型权限（404）"
        429 -> "请求过于频繁或额度不足（429）"
        in 500..599 -> "模型服务暂不可用（$code）"
        else -> when {
            cause is SocketTimeoutException -> "连接超时，请稍后重试"
            code != null && code !in 200..299 -> "服务请求失败（$code）"
            code != null -> "服务未返回可用的流式回答，请检查接口类型"
            else -> "无法连接，请检查网络和服务地址"
        }
    }

    fun streamOralExam(
        profile: AiProviderProfile,
        apiKey: String,
        systemPrompt: String,
        history: List<ChatTurn>,
    ): Flow<AiStreamEvent> = callbackFlow {
        val request = try {
            AiProtocolCodec.buildChatRequest(profile, apiKey, systemPrompt, history)
        } catch (_: IllegalArgumentException) {
            trySend(AiStreamEvent.Error(ProviderConfig.problem(profile, apiKey) ?: "请检查服务设置"))
            close()
            return@callbackFlow
        }

        val source = EventSources.createFactory(http).newEventSource(request, object : EventSourceListener() {
            private var visible = false
            private var finished = false
            private var length = 0

            private fun finish(error: String? = null) {
                if (finished) return
                finished = true
                val result = when {
                    error != null -> AiStreamEvent.Error(error)
                    !visible -> AiStreamEvent.Error("服务没有返回文本，请检查模型与接口")
                    else -> AiStreamEvent.Completed
                }
                trySendBlocking(result)
                close()
            }

            override fun onEvent(eventSource: EventSource, id: String?, type: String?, data: String) {
                if (finished) return
                val chunk = AiProtocolCodec.chunk(profile.protocol, data, type)
                if (chunk.error != null) return finish(chunk.error)
                if (!chunk.text.isNullOrEmpty()) {
                    length += chunk.text.length
                    if (length > 200_000) return finish("回答过长，已停止接收，请分段提问")
                    visible = visible || chunk.text.isNotBlank()
                    if (trySendBlocking(AiStreamEvent.Delta(chunk.text)).isFailure) return
                }
                if (chunk.done) finish()
            }

            override fun onClosed(eventSource: EventSource) {
                finish("回答传输意外结束，请重试")
            }

            override fun onFailure(eventSource: EventSource, t: Throwable?, response: Response?) {
                finish(failure(response?.code, t))
            }
        })
        awaitClose { source.cancel() }
    }

    suspend fun testConnection(profile: AiProviderProfile, apiKey: String): ConnectionTestResult {
        val request = try {
            AiProtocolCodec.buildPingRequest(profile, apiKey)
        } catch (_: IllegalArgumentException) {
            return ConnectionTestResult(false, 0L, ProviderConfig.problem(profile, apiKey) ?: "请检查服务设置")
        }
        val start = System.nanoTime()
        return suspendCancellableCoroutine { continuation ->
            val call = http.newCall(request)
            call.timeout().timeout(60, TimeUnit.SECONDS)
            continuation.invokeOnCancellation { call.cancel() }
            fun complete(error: String?) {
                val elapsed = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start)
                continuation.resume(ConnectionTestResult(error == null, elapsed, error ?: "已收到模型回复 · ${elapsed} ms"))
            }
            call.enqueue(object : Callback {
                override fun onFailure(call: Call, e: IOException) = complete(failure(null, e))

                override fun onResponse(call: Call, response: Response) {
                    val error = try {
                        response.use {
                            when {
                                !it.isSuccessful -> failure(it.code)
                                !AiProtocolCodec.hasReply(profile, it.peekBody(512 * 1024L).string()) ->
                                    "未收到有效文本，请核对接口类型、模型及输出限制"
                                else -> null
                            }
                        }
                    } catch (_: IOException) {
                        "读取模型回复失败"
                    }
                    complete(error)
                }
            })
        }
    }
}
