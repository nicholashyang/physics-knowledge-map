package com.physicsmap.app

import com.physicsmap.app.ai.AiProtocolCodec
import com.physicsmap.app.ai.AiStreamClient
import com.physicsmap.app.ai.AiStreamEvent
import com.physicsmap.app.ai.ChatTurn
import com.physicsmap.app.ai.ProviderConfig
import com.physicsmap.app.data.model.AiProviderProtocol
import com.physicsmap.app.data.model.OpenAiEndpoint
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okio.Buffer
import org.junit.Assert.*
import org.junit.Test

class OpenAiIntegrationTest {
    private val chat = ProviderConfig.defaults().first()
    private val responses = chat.copy(endpoint = OpenAiEndpoint.RESPONSES)
    private val history = listOf(ChatTurn("assistant", "previous question"), ChatTurn("user", "answer", "YWJj"))
    private fun Request.json() = Json.parseToJsonElement(Buffer().also { body!!.writeTo(it) }.readUtf8()).jsonObject

    @Test fun officialChatUsesSameTargetForProbeAndExam() {
        val ping = AiProtocolCodec.buildPingRequest(chat, " key ")
        val exam = AiProtocolCodec.buildChatRequest(chat, " key ", "instructions", history)
        assertEquals("https://api.openai.com/v1/chat/completions", exam.url.toString())
        assertEquals(exam.url, ping.url)
        assertEquals("Bearer key", ping.header("Authorization"))
        assertEquals("Bearer key", exam.header("Authorization"))
        assertEquals("text/event-stream", exam.header("Accept"))
        assertNull(ping.json()["max_tokens"])
        assertTrue(ping.json().getValue("max_completion_tokens").jsonPrimitive.content.toInt() > 8)
        assertEquals(chat.model, ping.json().getValue("model").jsonPrimitive.content)
        assertEquals("false", ping.json()["stream"].toString())
        val payload = exam.json()
        assertEquals("false", payload["store"].toString())
        assertEquals("true", payload["stream"].toString())
        val messages = payload.getValue("messages").jsonArray
        assertEquals("developer", messages.first().jsonObject.getValue("role").jsonPrimitive.content)
        val image = messages.last().jsonObject.getValue("content").jsonArray.last().jsonObject
        assertEquals("image_url", image.getValue("type").jsonPrimitive.content)
        assertEquals("data:image/jpeg;base64,YWJj", image.getValue("image_url").jsonObject.getValue("url").jsonPrimitive.content)
    }

    @Test fun responsesUsesItsOwnTextImageAndTokenFields() {
        val ping = AiProtocolCodec.buildPingRequest(responses, "key")
        val exam = AiProtocolCodec.buildChatRequest(responses, "key", "instructions", history)
        assertEquals("https://api.openai.com/v1/responses", exam.url.toString())
        assertEquals(exam.url, ping.url)
        assertNull(ping.json()["max_completion_tokens"])
        assertNotNull(ping.json()["max_output_tokens"])
        val payload = exam.json()
        assertEquals("false", payload["store"].toString())
        assertNull(payload["messages"])
        assertEquals("instructions", payload.getValue("instructions").jsonPrimitive.content)
        val parts = payload.getValue("input").jsonArray.last().jsonObject.getValue("content").jsonArray
        assertEquals("input_text", parts.first().jsonObject.getValue("type").jsonPrimitive.content)
        assertEquals("input_image", parts.last().jsonObject.getValue("type").jsonPrimitive.content)
        assertEquals("data:image/jpeg;base64,YWJj", parts.last().jsonObject.getValue("image_url").jsonPrimitive.content)
    }

    private fun client(server: MockWebServer) = AiStreamClient(
        OkHttpClient.Builder().addInterceptor { chain ->
            // This is the only transport used by the tests. Even official URLs go to loopback.
            chain.proceed(chain.request().newBuilder().url(server.url(chain.request().url.encodedPath)).build())
        }.build(),
    )

    @Test fun requiresRealModelTextAndDoesNotFollowRedirectsOrEchoSecrets() = runBlocking {
        MockWebServer().use { server ->
            val client = client(server)
            val key = "fake-test-secret"
            server.enqueue(MockResponse().setBody("""{"choices":[{"message":{"content":"OK"}}]}"""))
            assertTrue(client.testConnection(chat, key).ok)
            val request = server.takeRequest()
            assertEquals("/v1/chat/completions", request.path)
            assertEquals("Bearer $key", request.getHeader("Authorization"))
            server.enqueue(MockResponse().setBody("""{"status":"completed","output":[{"type":"message","content":[{"type":"output_text","text":"OK"}]}]}"""))
            assertTrue(client.testConnection(responses, key).ok)
            assertEquals("/v1/responses", server.takeRequest().path)
            for (invalid in listOf(
                "{}", "<html>OK</html>", """{"error":"$key","choices":[{"message":{"content":"ok"}}]}""", """{"error":{"message":"$key"}}""",
                """{"choices":[{"message":{"content":null}}]}""",
                """{"choices":[{"message":{"content":" "}}]}""",
                """{"choices":[{"finish_reason":"length","message":{"content":"O"}}]}""",
            )) {
                server.enqueue(MockResponse().setBody(invalid))
                val result = client.testConnection(chat, key)
                assertFalse(result.ok)
                assertFalse(result.message.contains(key))
            }
            server.enqueue(MockResponse().setResponseCode(401).setBody("server echoed $key"))
            val denied = client.testConnection(chat, key)
            assertFalse(denied.ok)
            assertTrue(denied.message.contains("401"))
            assertFalse(denied.message.contains(key))
            val before = server.requestCount
            server.enqueue(MockResponse().setResponseCode(302).setHeader("Location", server.url("/other")))
            val redirect = client.testConnection(chat, key)
            assertFalse(redirect.ok)
            assertTrue(redirect.message.contains("重定向"))
            assertEquals(before + 1, server.requestCount)
            assertFalse(client.testConnection(chat, "").ok)
            assertFalse(client.testConnection(chat.copy(baseUrl = "bad url"), key).ok)
            assertEquals(before + 1, server.requestCount)
        }
    }

    @Test fun compatibleProvidersKeepDistinctTextValidation() {
        val gemini = ProviderConfig.defaults().first { it.protocol == AiProviderProtocol.GOOGLE_GEMINI }
        val claude = ProviderConfig.defaults().first { it.protocol == AiProviderProtocol.ANTHROPIC_CLAUDE }
        assertTrue(AiProtocolCodec.hasReply(gemini, """{"candidates":[{"content":{"parts":[{"text":"OK"}]}}]}"""))
        assertFalse(AiProtocolCodec.hasReply(gemini, """{"candidates":[{"content":{"parts":[{"thought":true,"text":"reason"}]}}]}"""))
        assertTrue(AiProtocolCodec.hasReply(claude, """{"content":[{"type":"text","text":"OK"}]}"""))
        assertFalse(AiProtocolCodec.hasReply(claude, """{"content":[{"type":"thinking","text":"reason"}]}"""))
        assertFalse(AiProtocolCodec.hasReply(responses, """{"status":"incomplete","output":[]}"""))
    }

    @Test fun handlesBothStreamsAndRejectsIncompleteOrEmptyReplies() = runBlocking {
        MockWebServer().use { server ->
            val client = client(server)
            suspend fun stream(vararg payload: String, endpoint: OpenAiEndpoint = OpenAiEndpoint.CHAT): List<AiStreamEvent> {
                server.enqueue(MockResponse().setHeader("Content-Type", "text/event-stream")
                    .setBody(payload.joinToString("") { "data: $it\n\n" }))
                return withTimeout(5000) {
                    client.streamOralExam(chat.copy(endpoint = endpoint), "key", "s", history).toList()
                }
            }
            val part = """{"choices":[{"delta":{"content":"答"}}]}"""
            assertEquals(listOf(AiStreamEvent.Delta("答"), AiStreamEvent.Completed), stream(part, "[DONE]"))
            val events = stream(
                """{"type":"response.output_text.delta","delta":"推导"}""",
                """{"type":"response.completed"}""",
                endpoint = OpenAiEndpoint.RESPONSES,
            )
            assertEquals(listOf(AiStreamEvent.Delta("推导"), AiStreamEvent.Completed), events)
            assertTrue(stream("[DONE]").single() is AiStreamEvent.Error)
            assertTrue(stream(part).last() is AiStreamEvent.Error)
            assertTrue(stream(part, """{"type":"response.failed"}""").last() is AiStreamEvent.Error)
            assertTrue(stream(part, """{"error":{"message":"do not echo"}}""").last() is AiStreamEvent.Error)
            assertTrue(stream(part, "corrupt", "[DONE]").last() is AiStreamEvent.Error)
            assertTrue(stream(part, """{"choices":[{"finish_reason":"length"}]}""", "[DONE]").last() is AiStreamEvent.Error)
            assertTrue(stream(part, """{"type":"response.completed","response":{"status":"incomplete"}}""").last() is AiStreamEvent.Error)
            val many = stream(*Array(300) { part }, "[DONE]")
            assertEquals(300, many.count { it is AiStreamEvent.Delta })
            assertEquals(AiStreamEvent.Completed, many.last())
        }
    }
}
