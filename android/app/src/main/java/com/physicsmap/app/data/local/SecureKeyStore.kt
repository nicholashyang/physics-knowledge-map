package com.physicsmap.app.data.local

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.AiProviderProtocol
import com.physicsmap.app.data.model.ThemeMode
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.util.UUID

interface KeyStoreRepository {
    fun getProfiles(): List<AiProviderProfile>
    fun saveProfiles(profiles: List<AiProviderProfile>)
    fun getActiveProfileId(): String
    fun setActiveProfileId(id: String)
    fun getApiKey(profileId: String): String
    fun setApiKey(profileId: String, apiKey: String)
    fun deleteProfileKey(profileId: String)
    fun getThemeMode(): ThemeMode
    fun setThemeMode(mode: ThemeMode)
    fun isHardwareEncrypted(): Boolean
}

class EncryptedKeyStoreRepository(context: Context) : KeyStoreRepository {

    private val json = Json { ignoreUnknownKeys = true }
    private var encrypted = false

    private val prefs: SharedPreferences = createPrefs(context)

    private fun createPrefs(context: Context): SharedPreferences {
        return try {
            val masterKey = MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build()
            EncryptedSharedPreferences.create(
                context,
                PREFS_NAME,
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM,
            ).also { encrypted = true }
        } catch (_: Exception) {
            encrypted = false
            context.getSharedPreferences(FALLBACK_PREFS_NAME, Context.MODE_PRIVATE)
        }
    }

    override fun getProfiles(): List<AiProviderProfile> {
        val raw = prefs.getString(KEY_PROFILES, null)
        if (raw.isNullOrBlank()) {
            val defaults = defaultProfiles()
            saveProfiles(defaults)
            return defaults
        }
        return runCatching { json.decodeFromString<List<AiProviderProfile>>(raw) }
            .getOrElse {
                val defaults = defaultProfiles()
                saveProfiles(defaults)
                defaults
            }
            .ifEmpty {
                val defaults = defaultProfiles()
                saveProfiles(defaults)
                defaults
            }
    }

    override fun saveProfiles(profiles: List<AiProviderProfile>) {
        prefs.edit().putString(KEY_PROFILES, json.encodeToString(profiles)).apply()
    }

    override fun getActiveProfileId(): String {
        val stored = prefs.getString(KEY_ACTIVE_PROFILE_ID, null)
        val profiles = getProfiles()
        return if (stored != null && profiles.any { it.id == stored }) {
            stored
        } else {
            profiles.first().id.also { setActiveProfileId(it) }
        }
    }

    override fun setActiveProfileId(id: String) {
        prefs.edit().putString(KEY_ACTIVE_PROFILE_ID, id).apply()
    }

    override fun getApiKey(profileId: String): String {
        return prefs.getString(apiKeyPref(profileId), "").orEmpty()
    }

    override fun setApiKey(profileId: String, apiKey: String) {
        prefs.edit().putString(apiKeyPref(profileId), apiKey.trim()).apply()
    }

    override fun deleteProfileKey(profileId: String) {
        prefs.edit().remove(apiKeyPref(profileId)).apply()
    }

    override fun getThemeMode(): ThemeMode {
        val raw = prefs.getString(KEY_THEME_MODE, ThemeMode.LIGHT_CHASSIS.name)
        return runCatching { ThemeMode.valueOf(raw ?: ThemeMode.LIGHT_CHASSIS.name) }
            .getOrDefault(ThemeMode.LIGHT_CHASSIS)
    }

    override fun setThemeMode(mode: ThemeMode) {
        prefs.edit().putString(KEY_THEME_MODE, mode.name).apply()
    }

    override fun isHardwareEncrypted(): Boolean = encrypted

    private fun apiKeyPref(profileId: String) = "api_key_$profileId"

    companion object {
        private const val PREFS_NAME = "pkm_secure_keystore_prefs"
        private const val FALLBACK_PREFS_NAME = "pkm_keystore_fallback_prefs"
        private const val KEY_PROFILES = "ai_profiles_json"
        private const val KEY_ACTIVE_PROFILE_ID = "active_profile_id"
        private const val KEY_THEME_MODE = "theme_mode"

        fun defaultProfiles(): List<AiProviderProfile> = listOf(
            AiProviderProfile(
                id = "default_gemini",
                name = "Gemini 主力",
                protocol = AiProviderProtocol.GOOGLE_GEMINI,
                baseUrl = AiProviderProtocol.GOOGLE_GEMINI.defaultBaseUrl,
                model = "gemini-4-hydrogen",
            ),
            AiProviderProfile(
                id = "default_openai",
                name = "OpenAI 兼容",
                protocol = AiProviderProtocol.OPENAI_COMPATIBLE,
                baseUrl = AiProviderProtocol.OPENAI_COMPATIBLE.defaultBaseUrl,
                model = "deepseek-reasoner",
            ),
            AiProviderProfile(
                id = "default_claude",
                name = "Claude 深度推导",
                protocol = AiProviderProtocol.ANTHROPIC_CLAUDE,
                baseUrl = AiProviderProtocol.ANTHROPIC_CLAUDE.defaultBaseUrl,
                model = "claude-sonnet-4-5",
            ),
        )

        fun newProfile(protocol: AiProviderProtocol): AiProviderProfile = AiProviderProfile(
            id = "profile_${UUID.randomUUID().toString().take(8)}",
            name = "${protocol.shortCode} 新配置",
            protocol = protocol,
            baseUrl = protocol.defaultBaseUrl,
            model = protocol.defaultModel,
        )
    }
}
