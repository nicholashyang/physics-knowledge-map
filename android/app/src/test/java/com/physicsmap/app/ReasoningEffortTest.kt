package com.physicsmap.app

import com.physicsmap.app.ai.AiProtocolCodec
import com.physicsmap.app.ai.ChatTurn
import com.physicsmap.app.ai.ProviderConfig
import com.physicsmap.app.ai.effortOptions
import com.physicsmap.app.ai.reasoningEffort
import com.physicsmap.app.ai.withReasoningEffort
import com.physicsmap.app.data.local.EncryptedKeyStoreRepository
import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.AiProviderProtocol.*
import com.physicsmap.app.data.model.OpenAiEndpoint.RESPONSES
import com.physicsmap.app.data.model.ReasoningEffort.*
import com.physicsmap.app.viewmodel.ProviderSettings
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import okio.Buffer
import org.junit.Assert.*
import org.junit.Test

class ReasoningEffortTest {
    private val profiles = ProviderConfig.defaults()
    private fun payload(profile: AiProviderProfile, ping: Boolean = false): JsonObject {
        val request = if (ping) AiProtocolCodec.buildPingRequest(profile, "test")
            else AiProtocolCodec.buildChatRequest(profile, "test", "system", listOf(ChatTurn("user", "test")))
        val buffer = Buffer()
        request.body!!.writeTo(buffer)
        return Json.parseToJsonElement(buffer.readUtf8()).jsonObject
    }

    @Test fun everyPresetOffersAChoiceAndDefaultsPreserveTheOldRequest() {
        for (profile in profiles) for (id in ProviderConfig.models(profile)) {
            val preset = profile.copy(model = id)
            assertTrue(id, HIGH in preset.effortOptions())
            val original = payload(preset)
            assertTrue(original.keys.intersect(setOf(
                "reasoning", "reasoning_effort", "thinking", "generationConfig", "output_config",
            )).isEmpty())
            val high = preset.withReasoningEffort(HIGH)
            assertNotEquals(id, original, payload(high))
            assertEquals(id, original, payload(high.withReasoningEffort(null)))
            assertEquals(id, payload(preset, true), payload(high, true))
        }
    }

    @Test fun sendsOnlyTheSelectedProtocolsField() {
        val openai = profiles.first().withReasoningEffort(HIGH)
        val chat = payload(openai)
        assertEquals("high", chat.getValue("reasoning_effort").jsonPrimitive.content)
        assertNull(chat["reasoning"])
        val responses = payload(openai.copy(endpoint = RESPONSES))
        assertEquals("high", responses.getValue("reasoning").jsonObject.getValue("effort").jsonPrimitive.content)
        assertNull(responses["reasoning_effort"])
        val gemini = profiles.first { it.protocol == GOOGLE_GEMINI }.withReasoningEffort(XHIGH)
        val thinking = payload(gemini).getValue("generationConfig").jsonObject.getValue("thinkingConfig").jsonObject
        assertEquals("XHIGH", thinking.getValue("thinkingLevel").jsonPrimitive.content)
        val claude = profiles.first { it.protocol == ANTHROPIC_CLAUDE }.withReasoningEffort(MAX)
        assertEquals("max", payload(claude).getValue("output_config").jsonObject.getValue("effort").jsonPrimitive.content)
        val deepSeek = profiles.first { it.protocol == OPENAI_COMPATIBLE }.withReasoningEffort(NONE)
        val disabled = payload(deepSeek)
        assertEquals("disabled", disabled.getValue("thinking").jsonObject.getValue("type").jsonPrimitive.content)
        assertNull(disabled["reasoning_effort"])
        assertEquals("low", payload(deepSeek.withReasoningEffort(LOW)).getValue("reasoning_effort").jsonPrimitive.content)
        assertEquals("none", payload(deepSeek.copy(endpoint = RESPONSES)).getValue("reasoning")
            .jsonObject.getValue("effort").jsonPrimitive.content)
    }

    @Test fun ignoresUnsupportedOrStalePreferences() {
        val sol = profiles.first().copy(model = "gpt-6.2-sol", reasoningEfforts = mapOf("gpt-6.2-sol" to NONE))
        assertFalse(NONE in sol.effortOptions())
        assertNull(payload(sol)["reasoning_effort"])
        val carbon = profiles.first { it.protocol == GOOGLE_GEMINI }.copy(model = "gemini-4-carbon")
        assertFalse(XHIGH in carbon.effortOptions())
        val thirdParty = profiles.last().withReasoningEffort(HIGH).copy(baseUrl = "https://example.com")
        assertTrue(thirdParty.effortOptions().isEmpty())
        assertNull(payload(thirdParty)["reasoning_effort"])
    }

    @Test fun savesPerModelAndProfileWithoutDislodgingTheKey() = runTest {
        val store = EncryptedKeyStoreRepository(null)
        val settings = ProviderSettings(store, this) { _, _ -> error("Unexpected connection test") }
        val first = settings.current.active
        settings.changeKey(first, "secret")
        settings.edit(first.withReasoningEffort(HIGH))
        settings.edit(settings.current.active.copy(model = "gpt-5.4-mini"))
        assertNull(settings.current.active.reasoningEffort)
        settings.edit(settings.current.active.withReasoningEffort(LOW))
        settings.create(OPENAI)
        assertNull(settings.current.active.reasoningEffort)
        settings.select(first.id)
        val restored = ProviderSettings(store, this) { _, _ -> error("Unexpected connection test") }
        assertEquals(LOW, restored.current.active.reasoningEffort)
        restored.edit(restored.current.active.copy(model = first.model))
        assertEquals(HIGH, restored.current.active.reasoningEffort)
        assertEquals("secret", restored.current.key)
    }
}
