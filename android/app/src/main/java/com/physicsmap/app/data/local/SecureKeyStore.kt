package com.physicsmap.app.data.local

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.physicsmap.app.ai.ProviderConfig
import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.ThemeMode
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

// A null encrypted store deliberately means session-only storage. No plaintext writer exists.
class EncryptedKeyStoreRepository internal constructor(private var encrypted: SharedPreferences?) {
    private val json = Json { ignoreUnknownKeys = true }
    private val session = mutableMapOf<String, String?>()
    val isEncrypted: Boolean get() = encrypted != null

    constructor(context: Context) : this(openEncrypted(context)) {
        // Upgrade installations that previously fell back to ordinary preferences. Quarantine old
        // keys until the user explicitly confirms their destination. Never auto-send legacy secrets.
        val legacy = context.getSharedPreferences(FALLBACK_PREFS_NAME, Context.MODE_PRIVATE)
        val entries = legacy.all.filterValues { it is String }
        val recover = entries.filterKeys {
            it.startsWith("api_key_") || it in setOf(KEY_PROFILES, KEY_ACTIVE_PROFILE_ID, KEY_THEME_MODE)
        }.filterKeys { read(it) == null }.mapValues { it.value as String }
        if (recover.isNotEmpty()) {
            val unbound = recover.keys.filter { it.startsWith("api_key_") }
                .associate { scopePref(it.removePrefix("api_key_")) to null }
            write(recover + unbound)
        }
        if (entries.isNotEmpty()) {
            val editor = legacy.edit()
            entries.keys.filter { isEncrypted || it.startsWith("api_key_") }.forEach { editor.remove(it) }
            editor.apply()
        }
    }

    private fun read(key: String): String? {
        if (key in session) return session[key]
        return try {
            encrypted?.getString(key, null).also { session[key] = it }
        } catch (_: Exception) {
            encrypted = null
            null
        }
    }

    private fun write(values: Map<String, String?>) {
        session.putAll(values)
        val prefs = encrypted ?: return
        try {
            val editor = prefs.edit()
            values.forEach { (key, value) ->
                if (value == null) editor.remove(key) else editor.putString(key, value)
            }
            editor.apply()
        } catch (_: Exception) {
            encrypted = null
        }
    }

    fun getProfiles(): List<AiProviderProfile> {
        val raw = read(KEY_PROFILES)
        val saved = raw?.let {
            runCatching { json.decodeFromString<List<AiProviderProfile>>(it) }.getOrNull()
        }.orEmpty()
        val profiles = saved.distinctBy { it.id }.map(ProviderConfig::migrate).ifEmpty { ProviderConfig.defaults() }
        if (profiles != saved) saveProfiles(profiles)
        return profiles
    }

    fun saveProfiles(profiles: List<AiProviderProfile>) {
        write(mapOf(KEY_PROFILES to json.encodeToString(profiles)))
    }

    fun getActiveProfileId(): String? = read(KEY_ACTIVE_PROFILE_ID)
    fun setActiveProfileId(id: String) = write(mapOf(KEY_ACTIVE_PROFILE_ID to id))

    fun getApiKey(profile: AiProviderProfile): String {
        val scope = ProviderConfig.scope(profile) ?: return ""
        if (read(scopePref(profile.id)) != scope) return ""
        return read(apiKeyPref(profile.id)).orEmpty()
    }

    fun hasLegacyKey(id: String): Boolean =
        read(scopePref(id)) == null && !read(apiKeyPref(id)).isNullOrBlank()

    fun confirmLegacyKey(profile: AiProviderProfile) {
        if (hasLegacyKey(profile.id) && ProviderConfig.scope(profile) != null) {
            setApiKey(profile, read(apiKeyPref(profile.id)).orEmpty())
        }
    }

    fun setApiKey(profile: AiProviderProfile, key: String) {
        val trimmed = key.trim()
        if (trimmed.isEmpty()) return deleteProfileKey(profile.id)
        val scope = ProviderConfig.scope(profile) ?: return
        write(mapOf(apiKeyPref(profile.id) to trimmed, scopePref(profile.id) to scope))
    }

    fun deleteProfileKey(id: String) = write(mapOf(apiKeyPref(id) to null, scopePref(id) to null))

    fun getThemeMode(): ThemeMode = ThemeMode.entries.firstOrNull { it.name == read(KEY_THEME_MODE) }
        ?: ThemeMode.LIGHT_CHASSIS

    fun setThemeMode(mode: ThemeMode) = write(mapOf(KEY_THEME_MODE to mode.name))

    private fun apiKeyPref(id: String) = "api_key_$id"
    private fun scopePref(id: String) = "api_scope_$id"

    companion object {
        private const val PREFS_NAME = "pkm_secure_keystore_prefs"
        private const val FALLBACK_PREFS_NAME = "pkm_keystore_fallback_prefs"
        private const val KEY_PROFILES = "ai_profiles_json"
        private const val KEY_ACTIVE_PROFILE_ID = "active_profile_id"
        private const val KEY_THEME_MODE = "theme_mode"

        private fun openEncrypted(context: Context): SharedPreferences? = try {
            val master = MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build()
            EncryptedSharedPreferences.create(
                context, PREFS_NAME, master,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM,
            )
        } catch (_: Exception) {
            null
        }
    }
}
