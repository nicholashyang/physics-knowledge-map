package com.physicsmap.app

import android.app.Application
import android.content.Context
import com.physicsmap.app.ai.ProviderConfig
import com.physicsmap.app.data.model.AiProviderProtocol
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import com.physicsmap.app.data.local.EncryptedKeyStoreRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], application = Application::class)
class StorageIntegrationTest {
    private val context get() = RuntimeEnvironment.getApplication()

    @Test fun removingTheOldPlaintextStoreNeverWritesAnotherPlaintextKey() {
        val legacy = context.getSharedPreferences("pkm_keystore_fallback_prefs", Context.MODE_PRIVATE)
        val official = ProviderConfig.defaults().first()
        val previous = official.copy(protocol = AiProviderProtocol.OPENAI_COMPATIBLE, model = "deepseek-reasoner")
        legacy.edit().putString("api_key_${official.id}", "example-secret")
            .putString("ai_profiles_json", Json.encodeToString(listOf(previous)))
            .putString("active_profile_id", previous.id).commit()
        val store = EncryptedKeyStoreRepository(context)
        assertEquals(official, store.getProfiles().single())
        assertTrue(store.hasLegacyKey(official.id))
        assertEquals("", store.getApiKey(official))
        assertFalse(legacy.contains("api_key_${official.id}"))
        store.setApiKey(official, "new-secret")
        assertEquals("new-secret", store.getApiKey(official))
        assertFalse(legacy.all.values.any { it.toString().contains("secret") })
        if (!store.isEncrypted) assertEquals("", EncryptedKeyStoreRepository(context).getApiKey(official))
    }

    @Test fun unboundSecretsRequireConfirmationAndStayBoundAcrossRestart() {
        val prefs = context.getSharedPreferences("test-store", Context.MODE_PRIVATE)
        val official = ProviderConfig.defaults().first()
        prefs.edit().putString("api_key_${official.id}", "example").apply()
        val store = EncryptedKeyStoreRepository(prefs)
        assertTrue(store.hasLegacyKey(official.id))
        assertEquals("", store.getApiKey(official))
        store.confirmLegacyKey(official)
        val reopened = EncryptedKeyStoreRepository(prefs)
        assertFalse(reopened.hasLegacyKey(official.id))
        assertEquals("example", reopened.getApiKey(official))
        assertEquals("", reopened.getApiKey(ProviderConfig.defaults().last().copy(id = official.id)))
    }
}
