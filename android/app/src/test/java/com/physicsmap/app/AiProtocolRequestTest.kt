package com.physicsmap.app

import com.physicsmap.app.ai.AiProtocolCodec
import com.physicsmap.app.ai.ChatTurn
import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.AiProviderProtocol
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AiProtocolRequestTest {

    @Test
    fun buildsGeminiRequestAndParsesSseDelta() {
        val profile = AiProviderProfile(
            id = "g1",
            name = "Gemini",
            protocol = AiProviderProtocol.GOOGLE_GEMINI,
            baseUrl = AiProviderProtocol.GOOGLE_GEMINI.defaultBaseUrl,
            model = "gemini-4-hydrogen",
        )
        val req = AiProtocolCodec.buildChatRequest(profile, "gem-key", "SYS", listOf(ChatTurn("user", "Hi")))
        assertTrue(req.url.toString().contains("gemini-4-hydrogen:streamGenerateContent?alt=sse"))
        assertEquals("gem-key", req.header("x-goog-api-key"))

        val sse = """{"candidates":[{"content":{"parts":[{"text":"量子色动力学"}]}}]}"""
        assertEquals("量子色动力学", AiProtocolCodec.parseSseDelta(AiProviderProtocol.GOOGLE_GEMINI, sse))
    }

    @Test
    fun buildsOpenAiAndAnthropicRequestsAndParsesDeltas() {
        val openAi = AiProviderProfile("o1", "OpenAI", AiProviderProtocol.OPENAI_COMPATIBLE, "https://example.com/v1", "deepseek-reasoner")
        val oReq = AiProtocolCodec.buildChatRequest(openAi, "sk-test", "SYS", listOf(ChatTurn("user", "Hi", "YWJj")))
        assertEquals("https://example.com/v1/chat/completions", oReq.url.toString())
        assertEquals("Bearer sk-test", oReq.header("Authorization"))
        assertEquals(
            "β₀",
            AiProtocolCodec.parseSseDelta(AiProviderProtocol.OPENAI_COMPATIBLE, """{"choices":[{"delta":{"content":"β₀"}}]}"""),
        )

        val claude = AiProviderProfile("c1", "Claude", AiProviderProtocol.ANTHROPIC_CLAUDE, "https://api.anthropic.com/v1", "claude-sonnet-4-5")
        val cReq = AiProtocolCodec.buildChatRequest(claude, "ant-key", "SYS", listOf(ChatTurn("user", "Hi")))
        assertEquals("https://api.anthropic.com/v1/messages", cReq.url.toString())
        assertEquals("ant-key", cReq.header("x-api-key"))
        assertEquals("2023-06-01", cReq.header("anthropic-version"))
        assertEquals(
            "路径积分",
            AiProtocolCodec.parseSseDelta(AiProviderProtocol.ANTHROPIC_CLAUDE, """{"type":"content_block_delta","delta":{"text":"路径积分"}}"""),
        )
    }
}
