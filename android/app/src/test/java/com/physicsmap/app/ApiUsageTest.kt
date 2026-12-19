package com.physicsmap.app

import com.physicsmap.app.ai.AiStreamClient
import com.physicsmap.app.ai.AiStreamEvent
import com.physicsmap.app.ai.ChatTurn
import com.physicsmap.app.ai.ProviderConfig
import com.physicsmap.app.ai.customRate
import com.physicsmap.app.ai.ratesAt
import com.physicsmap.app.ai.withRate
import com.physicsmap.app.data.local.ApiUsageEntity
import com.physicsmap.app.data.local.CallStatus
import com.physicsmap.app.data.local.EncryptedKeyStoreRepository
import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.ConnectionTestResult
import com.physicsmap.app.data.model.OpenAiEndpoint
import com.physicsmap.app.data.model.TokenRates
import com.physicsmap.app.data.model.TokenUsage
import com.physicsmap.app.viewmodel.ProviderSettings
import com.physicsmap.app.viewmodel.UsagePeriod
import com.physicsmap.app.viewmodel.UsageReport
import java.time.Instant
import java.time.ZonedDateTime
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import okhttp3.OkHttpClient
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.*
import org.junit.Test

class ApiUsageTest {
    private val openAi = ProviderConfig.defaults()[0]
    private val gemini = ProviderConfig.defaults()[1]
    private val claude = ProviderConfig.defaults()[2]
    private val deepSeek = ProviderConfig.defaults()[3]
    private val server = MockWebServer()
    private val calls = mutableListOf<ApiUsageEntity>()
    private val client = AiStreamClient(OkHttpClient.Builder().addInterceptor { chain ->
        chain.proceed(chain.request().newBuilder().url(server.url("/")).build())
    }.build()) { calls.add(it) }
    private val text = """{"choices":[{"delta":{"content":"private"}}]}"""
    private val stop = """{"choices":[{"finish_reason":"stop"}]}"""
    private val usage = """{"choices":[],"usage":{"prompt_tokens":100,"completion_tokens":10,"prompt_tokens_details":{"cached_tokens":20},"completion_tokens_details":{"reasoning_tokens":6}}}"""

    @After fun close() = server.shutdown()

    private fun events(profile: AiProviderProfile) =
        client.streamOralExam(profile, "secret", "prompt", listOf(ChatTurn("user", "question")))

    private suspend fun stream(profile: AiProviderProfile, vararg chunks: String): AiStreamEvent {
        server.enqueue(MockResponse().setHeader("Content-Type", "text/event-stream")
            .setBody(chunks.joinToString("") { "data: $it\n\n" }))
        return withTimeout(5000) { events(profile).toList().last() }
    }

    @Test fun readsTrailingChatUsageOnceAndAccountsForMissingMetadata() = runBlocking {
        assertEquals(AiStreamEvent.Completed, stream(openAi, text, stop, usage, "[DONE]"))
        assertTrue(server.takeRequest().body.readUtf8().contains("\"include_usage\":true"))
        val call = calls.single()
        assertEquals(TokenUsage(100, 10, 20, reasoningTokens = 6), call.tokens)
        assertEquals(13200L, call.estimateNanoUsd)
        assertFalse(call.probe)
        assertEquals(CallStatus.SUCCESS, call.status)
        for (s in listOf("secret", "prompt", "question", "private", "https://")) assertFalse(call.toString().contains(s))

        assertEquals(AiStreamEvent.Completed, stream(openAi, text, stop))
        assertNull(calls.last().tokens)
        assertNull(calls.last().estimateNanoUsd)
        assertTrue(stream(openAi, text, stop.replace("stop", "length"), usage, "[DONE]") is AiStreamEvent.Error)
        assertEquals(CallStatus.FAILED, calls.last().status)
        assertEquals(call.estimateNanoUsd, calls.last().estimateNanoUsd)
        assertEquals(3, calls.size)
        val totals = UsageReport(calls).total
        assertEquals(1, totals.missingUsage)
        assertEquals(2, totals.priced)
        assertEquals(26400L, totals.nanoUsd)
    }

    @Test fun separatesResponsesCacheWritesFromReadsAndOrdinaryInput() = runBlocking {
        val profile = openAi.copy(endpoint = OpenAiEndpoint.RESPONSES)
        val delta = """{"type":"response.output_text.delta","delta":"OK"}"""
        val end = """{"type":"response.completed","response":{"usage":{"input_tokens":100,"output_tokens":3,
            "input_tokens_details":{"cached_tokens":10,"cache_write_tokens":30,"cache_write_tokens_details":{"ttl_12h_tokens":10}}}}}""".replace("\n", "")
        assertEquals(AiStreamEvent.Completed, stream(profile, delta, end))
        assertFalse(server.takeRequest().body.readUtf8().contains("stream_options"))
        assertEquals(TokenUsage(100, 3, 10, 30, 10), calls.single().tokens)
        assertEquals(12600L, calls.single().estimateNanoUsd)
        assertTrue(stream(profile, delta, end.replace("completed", "incomplete")) is AiStreamEvent.Error)
        assertEquals(12600L, calls.last().estimateNanoUsd)
    }

    @Test fun mergesClaudeStartAndLatestDeltaAndGeminiThoughtsOnlyOnce() = runBlocking {
        assertEquals(AiStreamEvent.Completed, stream(claude,
            """{"type":"message_start","message":{"usage":{"input_tokens":10,"output_tokens":1,"cache_read_input_tokens":4,"cache_creation_input_tokens":3,"cache_creation":{"ephemeral_1h_input_tokens":1}}}}""",
            """{"type":"content_block_delta","delta":{"text":"OK"}}""",
            """{"type":"message_delta","usage":{"output_tokens":3}}""",
            """{"type":"message_delta","usage":{"output_tokens":6}}""",
            """{"type":"message_stop"}"""))
        assertEquals(TokenUsage(17, 6, 4, 3, 1), calls.single().tokens)
        assertEquals(89400L, calls.single().estimateNanoUsd)
        assertEquals(AiStreamEvent.Completed, stream(gemini,
            """{"candidates":[{"content":{"parts":[{"text":"OK"}]}}],"usageMetadata":{"promptTokenCount":10,"totalTokenCount":11}}""",
            """{"candidates":[{"finishReason":"STOP"}],"usageMetadata":{"promptTokenCount":10,"cachedContentTokenCount":2,"candidatesTokenCount":4,"thoughtsTokenCount":6,"totalTokenCount":20}}"""))
        assertEquals(TokenUsage(10, 10, 2, reasoningTokens = 6), calls.last().tokens)
        assertEquals(87150L, calls.last().estimateNanoUsd)
        assertEquals(2, UsageReport(calls).byModel.size)
    }

    @Test fun probesAreBilledEvenForInvalidTextButLocalRejectionsDoNotCount() = runBlocking {
        server.enqueue(MockResponse().setBody("""{"usage":{"input_tokens":1,"output_tokens":4},"content":[]}"""))
        assertFalse(client.testConnection(claude, "secret").ok)
        assertTrue(calls.single().probe)
        assertEquals(42000L, calls.single().estimateNanoUsd)
        server.enqueue(MockResponse().setResponseCode(401))
        assertFalse(client.testConnection(openAi, "secret").ok)
        assertNull(calls.last().estimateNanoUsd)
        assertFalse(client.testConnection(openAi, "").ok)
        assertTrue(client.streamOralExam(openAi, "", "s", emptyList()).first() is AiStreamEvent.Error)
        assertEquals(2, calls.size)
    }

    @Test fun stoppingInFlightWritesOneUnpricedEntry() = runBlocking {
        val first = "data: $text\n\n"
        server.enqueue(MockResponse().setHeader("Content-Type", "text/event-stream")
            .setBody(first + "data: $stop\n\n").throttleBody(first.length.toLong(), 1, TimeUnit.SECONDS))
        assertTrue(withTimeout(5000) { events(openAi).first() } is AiStreamEvent.Delta)
        assertEquals(CallStatus.CANCELLED, calls.single().status)
        assertNull(calls.single().tokens)
    }

    @Test fun customGatewaysOptInToUsageAndNeverInheritOfficialRates() = runBlocking {
        val custom = deepSeek.copy(baseUrl = "https://gateway.example/v1")
        assertEquals(AiStreamEvent.Completed, stream(custom, text, usage, "[DONE]"))
        assertFalse(server.takeRequest().body.readUtf8().contains("stream_options"))
        assertNull(calls.single().estimateNanoUsd)
        val paid = custom.withRate(TokenRates(5, 1, 23)).copy(requestStreamUsage = true)
        assertEquals(AiStreamEvent.Completed, stream(paid, text, usage, "[DONE]"))
        assertTrue(server.takeRequest().body.readUtf8().contains("stream_options"))
        assertEquals(650L, calls.last().estimateNanoUsd)
        assertEquals(1, UsageReport(calls).total.missingPrice)
        val hit = """{"choices":[{"finish_reason":"stop"}],"usage":{"prompt_tokens":9,"completion_tokens":2,"prompt_cache_hit_tokens":8}}"""
        assertEquals(AiStreamEvent.Completed, stream(deepSeek, text, hit))
        assertEquals(TokenUsage(9, 2, 8), calls.last().tokens)
    }

    @Test fun interruptedStreamsDoNotBillProvisionalCounters() = runBlocking {
        val partial = """{"candidates":[{"content":{"parts":[{"text":"partial"}]}}],"usageMetadata":{"promptTokenCount":20,"totalTokenCount":21}}"""
        assertTrue(stream(gemini, partial) is AiStreamEvent.Error)
        assertTrue(stream(claude, """{"type":"message_start","message":{"usage":{"input_tokens":100,"output_tokens":1}}}""") is AiStreamEvent.Error)
        val intermediate = """{"choices":[{"delta":{"content":"partial"}}],"usage":{"prompt_tokens":8,"completion_tokens":1}}"""
        assertTrue(stream(openAi, intermediate) is AiStreamEvent.Error)
        assertEquals(3, calls.size)
        assertTrue(calls.all { it.tokens == null && it.estimateNanoUsd == null })
    }

    @Test fun malformedCountsNeverBreakAReplyOrProduceNegativeFees() = runBlocking {
        for (invalid in listOf("-1", "true", "101", "0.3", "99999999999999999999999")) {
            assertEquals(AiStreamEvent.Completed, stream(openAi, text, stop, usage.replace(":20", ":$invalid"), "[DONE]"))
            assertNull(calls.last().tokens)
            assertNull(calls.last().estimateNanoUsd)
        }
    }

    @Test fun priceOverridesAreScopedAndPersistAcrossProfileReload() = runBlocking {
        val store = EncryptedKeyStoreRepository(null)
        val settings = ProviderSettings(store, this) { _, _ -> ConnectionTestResult(true, 1, "ok") }
        val free = TokenRates(0, 0, 0)
        settings.edit(openAi.withRate(free))
        assertEquals(free, store.getProfiles().first().customRate)
        settings.edit(settings.current.active.copy(model = "gpt-5.4-mini"))
        assertNull(settings.current.active.customRate)
        settings.edit(settings.current.active.copy(model = openAi.model))
        assertEquals(0L, settings.current.active.ratesAt(1, 5)?.estimate(TokenUsage(5, 5)))
        settings.select(deepSeek.id)
        settings.edit(deepSeek.withRate(free))
        settings.edit(settings.current.active.copy(baseUrl = "https://another.example/v1"))
        assertNull(settings.current.active.customRate)
        assertEquals(3L, TokenRates.parseRate("0.003"))
        for (invalid in listOf("", "5.0001", "-2", "1e2", "NaN", "100000")) assertNull(TokenRates.parseRate(invalid))
    }

    @Test fun appliesPriceTiersAndLocalCalendarBoundaries() {
        for (profile in ProviderConfig.defaults()) {
            for (preset in ProviderConfig.models(profile)) {
                assertNotNull(profile.copy(model = preset).ratesAt(0, 1))
            }
        }
        assertEquals(100L, openAi.ratesAt(0, 272000)?.input)
        assertEquals(200L, openAi.ratesAt(0, 272001)?.input)
        assertEquals(500L, claude.copy(model = "claude-haiku-5-5").ratesAt(0, 100001)?.input)
        assertEquals(300L, deepSeek.ratesAt(Instant.parse("2026-12-18T01:00:00Z").toEpochMilli(), 1)?.input)
        assertEquals(150L, deepSeek.ratesAt(Instant.parse("2026-12-19T01:00:00Z").toEpochMilli(), 1)?.input)
        val day = ZonedDateTime.parse("2026-03-08T05:00:00-04:00[America/New_York]")
        val (start, end) = UsagePeriod.TODAY.range(day)
        assertEquals(TimeUnit.HOURS.toMillis(23), end - start)
        assertEquals(Instant.parse("2026-03-01T05:00:00Z").toEpochMilli(), UsagePeriod.MONTH.range(day).first)
    }
}
