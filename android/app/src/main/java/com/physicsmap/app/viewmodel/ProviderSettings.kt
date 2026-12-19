package com.physicsmap.app.viewmodel

import com.physicsmap.app.ai.ProviderConfig
import com.physicsmap.app.data.local.EncryptedKeyStoreRepository
import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.AiProviderProtocol
import com.physicsmap.app.data.model.ConnectionTestResult
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// One snapshot prevents a newly selected profile from ever seeing the previous profile's key.
data class ProviderState(
    val profiles: List<AiProviderProfile>,
    val active: AiProviderProfile,
    val key: String,
    val encrypted: Boolean,
    val legacyKey: Boolean = false,
    val testing: Boolean = false,
    val result: ConnectionTestResult? = null,
) {
    override fun toString() = "ProviderState(protocol=${active.protocol}, testing=$testing)"
}

class ProviderSettings(
    private val store: EncryptedKeyStoreRepository,
    private val scope: CoroutineScope,
    private val probe: suspend (AiProviderProfile, String) -> ConnectionTestResult,
) {
    private var testJob: Job? = null
    private val mutable = MutableStateFlow(store.getProfiles().let { profiles ->
        snapshot(profiles, profiles.firstOrNull { it.id == store.getActiveProfileId() } ?: profiles.first())
    })
    val state = mutable.asStateFlow()
    val current get() = state.value

    private fun snapshot(profiles: List<AiProviderProfile>, profile: AiProviderProfile) = ProviderState(
        profiles, profile, store.getApiKey(profile),
        legacyKey = store.hasLegacyKey(profile.id), encrypted = store.isEncrypted,
    )

    private fun activate(profiles: List<AiProviderProfile>, active: AiProviderProfile) {
        testJob?.cancel()
        if (current.active.id != active.id) store.setActiveProfileId(active.id)
        mutable.value = snapshot(profiles, active)
    }

    fun chooseProtocol(protocol: AiProviderProtocol) {
        if (current.active.protocol == protocol) return
        val profile = current.profiles.firstOrNull { it.protocol == protocol }
        if (profile != null) select(profile.id) else create(protocol)
    }

    fun select(id: String) {
        val profile = current.profiles.firstOrNull { it.id == id } ?: return
        if (current.active != profile) activate(current.profiles, profile)
    }

    fun create(protocol: AiProviderProtocol) {
        val next = ProviderConfig.newProfile(protocol)
        val profiles = current.profiles + next
        store.saveProfiles(profiles)
        activate(profiles, next)
    }

    fun delete(id: String) {
        if (current.profiles.size <= 1 || current.active.id != id) return
        val remaining = current.profiles.filterNot { it.id == id }
        store.deleteProfileKey(id)
        store.saveProfiles(remaining)
        activate(remaining, remaining.firstOrNull { it.protocol == current.active.protocol } ?: remaining.first())
    }

    fun edit(profile: AiProviderProfile) {
        val old = current.active
        if (profile.id != old.id || old.protocol != profile.protocol || profile == old) return
        if (ProviderConfig.scope(old) != ProviderConfig.scope(profile) ||
            (current.legacyKey && old.baseUrl != profile.baseUrl)
        ) store.deleteProfileKey(old.id)
        val next = if (old.baseUrl.trim().trimEnd('/') == profile.baseUrl.trim().trimEnd('/')) profile
            else profile.copy(customRates = emptyMap(), requestStreamUsage = false)
        val profiles = current.profiles.map { if (it.id == old.id) next else it }
        store.saveProfiles(profiles)
        activate(profiles, next)
    }

    fun changeKey(source: AiProviderProfile, key: String) {
        if (source.id != current.active.id || ProviderConfig.scope(source) != ProviderConfig.scope(current.active)) return
        store.setApiKey(current.active, key)
        activate(current.profiles, current.active)
    }

    fun confirmLegacy(source: AiProviderProfile) {
        if (source != current.active || !current.legacyKey) return
        store.confirmLegacyKey(source)
        activate(current.profiles, source)
    }

    fun test() {
        val before = current
        if (before.testing || before.legacyKey) return
        mutable.value = before.copy(testing = true, result = null)
        testJob = scope.launch {
            val result = try {
                probe(before.active, before.key)
            } catch (_: Exception) {
                ConnectionTestResult(false, 0L, "无法测试连接，请检查服务设置")
            }
            ensureActive()
            mutable.value = current.copy(testing = false, result = result)
        }
    }
}
