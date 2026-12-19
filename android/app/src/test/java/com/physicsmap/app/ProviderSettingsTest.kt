package com.physicsmap.app

import com.physicsmap.app.ai.ProviderConfig
import com.physicsmap.app.data.local.EncryptedKeyStoreRepository
import com.physicsmap.app.data.model.AiProviderProtocol.*
import com.physicsmap.app.data.model.ConnectionTestResult
import com.physicsmap.app.data.model.OpenAiEndpoint
import com.physicsmap.app.viewmodel.ProviderSettings
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test

class ProviderSettingsTest {
    private val ok = ConnectionTestResult(true, 1L, "ok")

    @Test fun separatesBuiltInProfilesAndCustomDestinations() = runTest {
        val store = EncryptedKeyStoreRepository(null)
        val settings = ProviderSettings(store, this) { _, _ -> ok }
        val official = settings.current.active
        assertEquals(OPENAI, official.protocol)
        assertEquals("https://api.openai.com/v1", official.baseUrl)
        assertEquals("gpt-6-luna", official.model)
        assertTrue(ProviderConfig.models(official).none { it.startsWith("deepseek") || it == "o3-mini" })
        assertFalse(settings.current.encrypted)
        settings.changeKey(official, "secret-one")
        assertFalse(settings.current.toString().contains("secret-one"))
        settings.chooseProtocol(OPENAI_COMPATIBLE)
        val other = settings.current.active
        assertEquals("https://api.deepseek.com", other.baseUrl)
        assertEquals("", settings.current.key)
        settings.changeKey(other, "other-key")
        settings.chooseProtocol(OPENAI)
        assertEquals("secret-one", settings.current.key)
        settings.changeKey(other, "stale")
        settings.edit(other.copy(model = "stale"))
        assertEquals(official, settings.current.active)
        assertEquals("secret-one", settings.current.key)
        settings.chooseProtocol(OPENAI_COMPATIBLE)
        assertEquals("other-key", settings.current.key)
        settings.edit(other.copy(baseUrl = "https://example.org/v1"))
        assertEquals("", settings.current.key)
        settings.changeKey(other, "stale")
        assertEquals("", settings.current.key)
        val custom = settings.current.active
        settings.changeKey(custom, "custom-key")
        settings.edit(custom.copy(baseUrl = "https://example.org/v1/"))
        assertEquals("custom-key", settings.current.key)
        settings.edit(custom.copy(baseUrl = "https://example.org/v2"))
        assertEquals("", settings.current.key)
        settings.create(OPENAI)
        assertEquals("", settings.current.key)
        settings.changeKey(settings.current.active, "private")
        val created = settings.current.active
        settings.delete(created.id)
        assertEquals("", store.getApiKey(created))
        assertEquals("secret-one", settings.current.key)
        assertEquals("", EncryptedKeyStoreRepository(null).getApiKey(official))
    }

    @Test fun editsAndSelectionCancelStaleTestResults() = runTest {
        val settings = ProviderSettings(EncryptedKeyStoreRepository(null), this) { _, _ ->
            delay(50)
            ok
        }
        val initial = settings.current.active
        settings.changeKey(initial, "key")
        settings.test()
        assertTrue(settings.current.testing)
        delay(10)
        settings.edit(initial.copy(model = "new-model"))
        delay(100)
        assertNull(settings.current.result)
        assertFalse(settings.current.testing)
        settings.test()
        delay(100)
        assertEquals(ok, settings.current.result)
        settings.changeKey(settings.current.active, "replacement")
        assertNull(settings.current.result)
        settings.test()
        delay(10)
        settings.chooseProtocol(GOOGLE_GEMINI)
        delay(100)
        assertNull(settings.current.result)
        assertFalse(settings.current.testing)
    }

    @Test fun migratesOldDefaultsWithoutOverwritingCustomProviders() {
        val old = ProviderConfig.defaults().first().copy(
            name = "OpenAI 兼容", protocol = OPENAI_COMPATIBLE, model = "deepseek-reasoner",
        )
        val corrected = ProviderConfig.migrate(old)
        assertEquals(OPENAI, corrected.protocol)
        assertEquals(OPENAI.defaultModel, corrected.model)
        assertEquals(corrected, ProviderConfig.migrate(corrected))
        assertEquals(OPENAI.defaultModel, ProviderConfig.migrate(old.copy(model = "o3-mini")).model)
        val custom = old.copy(baseUrl = "https://proxy.example.org/custom/v1", name = "proxy")
        assertEquals(custom, ProviderConfig.migrate(custom))
        val full = custom.copy(baseUrl = "https://proxy.example.org/custom/v1/responses/")
        assertEquals(custom.copy(endpoint = OpenAiEndpoint.RESPONSES), ProviderConfig.migrate(full))
        val mixed = old.copy(name = "Gemini 主力", model = "gemini-4-hydrogen")
        assertEquals(corrected, ProviderConfig.migrate(mixed))
        assertEquals("my provider", ProviderConfig.migrate(old.copy(name = "my provider")).name)
        val previous = old.copy(model = "my-model", baseUrl = "https://api.openai.com/v1/responses/")
        assertEquals(OpenAiEndpoint.RESPONSES, ProviderConfig.migrate(previous).endpoint)
        assertEquals("my-model", ProviderConfig.migrate(previous).model)
        val claude = ProviderConfig.defaults().first { it.protocol == ANTHROPIC_CLAUDE }
        assertEquals(claude, ProviderConfig.migrate(claude.copy(model = "claude-sonnet-4-5")))
        assertEquals("claude-opus-5-5", ProviderConfig.migrate(claude.copy(model = "claude-opus-4-1")).model)
    }

    @Test fun blocksUnsafeAddressesAndInvalidInputs() {
        val official = ProviderConfig.defaults().first()
        val custom = official.copy(protocol = OPENAI_COMPATIBLE)
        assertNotNull(ProviderConfig.problem(official, ""))
        assertNotNull(ProviderConfig.problem(official.copy(baseUrl = "https://api.openai.com.example.net/v1"), "secret"))
        assertNotNull(ProviderConfig.problem(official.copy(model = "deepseek-chat"), "secret"))
        assertNotNull(ProviderConfig.problem(official.copy(model = ""), "secret"))
        assertNotNull(ProviderConfig.problem(official, "Bearer example"))
        for (url in listOf(
            "not a url", "https:/example.org", "http://example.org", "https://user@example.org", "https://api.openai.com/v1",
            "https://example.org?key=x", "https://example.org/#fragment", "https://example.org/v1/chat/completions",
        )) assertNotNull(ProviderConfig.problem(custom.copy(baseUrl = url), "secret"))
        val local = custom.copy(baseUrl = "http://127.0.0.1:11434/v1")
        assertNull(ProviderConfig.problem(local, ""))
        assertNotNull(ProviderConfig.problem(local, "secret"))
        assertNull(ProviderConfig.scope(local))
    }
}
