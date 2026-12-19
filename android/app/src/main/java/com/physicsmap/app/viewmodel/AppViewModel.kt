package com.physicsmap.app.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.physicsmap.app.ai.AiStreamClient
import com.physicsmap.app.ai.AiStreamEvent
import com.physicsmap.app.ai.ChatTurn
import com.physicsmap.app.ai.GradingProposalParser
import com.physicsmap.app.ai.ImageEncoder
import com.physicsmap.app.ai.OralExamPromptBuilder
import com.physicsmap.app.data.local.AppDatabase
import com.physicsmap.app.data.local.EncryptedKeyStoreRepository
import com.physicsmap.app.data.local.ExamMessageEntity
import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.AiProviderProtocol
import com.physicsmap.app.data.model.ConnectionTestResult
import com.physicsmap.app.data.model.DashboardMetrics
import com.physicsmap.app.data.model.GradingProposal
import com.physicsmap.app.data.model.KnowledgeGraph
import com.physicsmap.app.data.model.MasteryLevel
import com.physicsmap.app.data.model.NodeProgress
import com.physicsmap.app.data.model.OralExamTier
import com.physicsmap.app.data.model.ThemeMode
import com.physicsmap.app.data.repository.KnowledgeRepository
import com.physicsmap.app.ui.screens.MapFilterState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)
    val keyStore = EncryptedKeyStoreRepository(application)
    val repository = KnowledgeRepository(application, db.nodeProgressDao(), db.examMessageDao())
    private val aiClient = AiStreamClient()

    val graph: StateFlow<KnowledgeGraph> = repository.graph
    val progressMap: StateFlow<Map<String, NodeProgress>> = repository.progressMap.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyMap(),
    )
    val metrics: StateFlow<DashboardMetrics> = repository.dashboardMetrics.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        DashboardMetrics(),
    )

    private val _themeMode = MutableStateFlow(keyStore.getThemeMode())
    val themeMode: StateFlow<ThemeMode> = _themeMode.asStateFlow()

    private val _focusedNodeId = MutableStateFlow("F1.4")
    val focusedNodeId: StateFlow<String> = _focusedNodeId.asStateFlow()

    private val _mapFilter = MutableStateFlow(MapFilterState())
    val mapFilter: StateFlow<MapFilterState> = _mapFilter.asStateFlow()

    private val _activeExamTier = MutableStateFlow(OralExamTier.L1_CONCEPT)
    val activeExamTier: StateFlow<OralExamTier> = _activeExamTier.asStateFlow()

    private val _profiles = MutableStateFlow(keyStore.getProfiles())
    val profiles: StateFlow<List<AiProviderProfile>> = _profiles.asStateFlow()

    private val _activeProfileId = MutableStateFlow(keyStore.getActiveProfileId())
    val activeProfileId: StateFlow<String> = _activeProfileId.asStateFlow()

    private val _activeApiKey = MutableStateFlow(keyStore.getApiKey(_activeProfileId.value))
    val activeApiKey: StateFlow<String> = _activeApiKey.asStateFlow()

    private val _streamingText = MutableStateFlow("")
    val streamingText: StateFlow<String> = _streamingText.asStateFlow()

    private val _isStreaming = MutableStateFlow(false)
    val isStreaming: StateFlow<Boolean> = _isStreaming.asStateFlow()

    private val _examError = MutableStateFlow<String?>(null)
    val examError: StateFlow<String?> = _examError.asStateFlow()

    private val _testResult = MutableStateFlow<ConnectionTestResult?>(null)
    val testResult: StateFlow<ConnectionTestResult?> = _testResult.asStateFlow()

    private val _isTesting = MutableStateFlow(false)
    val isTesting: StateFlow<Boolean> = _isTesting.asStateFlow()

    private val _syncStatus = MutableStateFlow<String?>(null)
    val syncStatus: StateFlow<String?> = _syncStatus.asStateFlow()

    private var streamJob: Job? = null

    init {
        viewModelScope.launch {
            repository.loadInitialGraph()
        }
    }

    fun activeProfile(): AiProviderProfile =
        _profiles.value.firstOrNull { it.id == _activeProfileId.value } ?: _profiles.value.first()

    fun observeExamMessages(nodeId: String): Flow<List<ExamMessageEntity>> =
        repository.observeExamMessages(nodeId)

    fun setThemeMode(mode: ThemeMode) {
        keyStore.setThemeMode(mode)
        _themeMode.value = mode
    }

    fun selectNode(nodeId: String) {
        _focusedNodeId.value = nodeId
    }

    fun updateMapFilter(filter: MapFilterState) {
        _mapFilter.value = filter
    }

    fun setExamTier(tier: OralExamTier) {
        _activeExamTier.value = tier
    }

    fun setMastery(nodeId: String, level: MasteryLevel) {
        viewModelScope.launch {
            repository.updateNodeMastery(nodeId, level)
        }
    }

    fun toggleBlockingGap(nodeId: String, enabled: Boolean) {
        viewModelScope.launch {
            repository.toggleBlockingGap(nodeId, enabled)
        }
    }

    fun toggleFalseKnown(nodeId: String, enabled: Boolean) {
        viewModelScope.launch {
            repository.toggleFalseKnown(nodeId, enabled)
        }
    }

    fun selectProfile(id: String) {
        keyStore.setActiveProfileId(id)
        _activeProfileId.value = id
        _activeApiKey.value = keyStore.getApiKey(id)
        _testResult.value = null
    }

    fun createProfile(protocol: AiProviderProtocol) {
        val next = EncryptedKeyStoreRepository.newProfile(protocol)
        val updated = _profiles.value + next
        keyStore.saveProfiles(updated)
        _profiles.value = updated
        selectProfile(next.id)
    }

    fun deleteProfile(id: String) {
        if (_profiles.value.size <= 1) return
        val updated = _profiles.value.filterNot { it.id == id }
        keyStore.deleteProfileKey(id)
        keyStore.saveProfiles(updated)
        _profiles.value = updated
        selectProfile(updated.first().id)
    }

    fun updateProfile(profile: AiProviderProfile, apiKey: String) {
        val updated = _profiles.value.map { if (it.id == profile.id) profile else it }
        keyStore.saveProfiles(updated)
        keyStore.setApiKey(profile.id, apiKey)
        _profiles.value = updated
        if (profile.id == _activeProfileId.value) {
            _activeApiKey.value = apiKey.trim()
        }
    }

    fun testConnection() {
        val profile = activeProfile()
        val key = _activeApiKey.value
        viewModelScope.launch {
            _isTesting.value = true
            _testResult.value = aiClient.testConnection(profile, key)
            _isTesting.value = false
        }
    }

    fun sendOralExamMessage(nodeId: String, userText: String, imageUri: Uri?) {
        val node = repository.getNode(nodeId) ?: return
        val currentLevel = progressMap.value[nodeId]?.mastery ?: MasteryLevel.UNTESTED
        val tier = _activeExamTier.value
        val profile = activeProfile()
        val key = _activeApiKey.value

        _examError.value = null
        streamJob?.cancel()
        streamJob = viewModelScope.launch {
            repository.saveExamMessage(
                ExamMessageEntity(
                    nodeId = nodeId,
                    role = "user",
                    content = userText.ifBlank { "请审阅我的手写推导照片。" },
                    imageUri = imageUri?.toString(),
                    tierCode = tier.code,
                )
            )

            val encodedImg = imageUri?.let { ImageEncoder.encodeUriToBase64Jpeg(getApplication(), it) }
            val systemPrompt = OralExamPromptBuilder.buildSystemPrompt(node, currentLevel, tier)

            val priorMessages = repository.getExamMessages(nodeId).takeLast(12)
            val historyTurns = priorMessages.dropLast(1).map {
                ChatTurn(role = it.role, text = it.content)
            } + ChatTurn(
                role = "user",
                text = userText.ifBlank { "请审阅我的手写推导照片。" },
                imageBase64Jpeg = encodedImg,
            )

            _isStreaming.value = true
            _streamingText.value = ""
            val acc = StringBuilder()

            aiClient.streamOralExam(profile, key, systemPrompt, historyTurns).collect { evt ->
                when (evt) {
                    is AiStreamEvent.Delta -> {
                        acc.append(evt.text)
                        _streamingText.value = acc.toString()
                    }

                    is AiStreamEvent.Error -> {
                        _examError.value = evt.message
                        _isStreaming.value = false
                    }

                    is AiStreamEvent.Completed -> {
                        val full = acc.toString()
                        val proposal = GradingProposalParser.extract(full)
                        val gradingJson = proposal?.let {
                            """{"proposedLevel":"${it.proposedLevel.name}","isBlockingGap":${it.isBlockingGap},"isFalseKnown":${it.isFalseKnown},"falseKnownNote":"${it.falseKnownNote.replace("\"", "\\\"")}","blockingGapNote":"${it.blockingGapNote.replace("\"", "\\\"")}","summary":"${it.summary.replace("\"", "\\\"")}"}"""
                        }
                        if (full.isNotBlank()) {
                            repository.saveExamMessage(
                                ExamMessageEntity(
                                    nodeId = nodeId,
                                    role = "assistant",
                                    content = full,
                                    tierCode = tier.code,
                                    gradingJson = gradingJson,
                                )
                            )
                        }
                        _streamingText.value = ""
                        _isStreaming.value = false
                    }
                }
            }
        }
    }

    fun stopStreaming() {
        streamJob?.cancel()
        _isStreaming.value = false
    }

    fun applyGradingProposal(messageId: Long, nodeId: String, proposal: GradingProposal) {
        viewModelScope.launch {
            repository.updateNodeMastery(
                nodeId = nodeId,
                mastery = proposal.proposedLevel,
                isBlockingGap = proposal.isBlockingGap,
                isFalseKnown = proposal.isFalseKnown,
                falseKnownNote = proposal.falseKnownNote.ifBlank { null },
                blockingGapNote = proposal.blockingGapNote.ifBlank { null },
                summary = proposal.summary.ifBlank { null },
            )
            repository.markGradingApplied(messageId)
        }
    }

    fun clearExamHistory(nodeId: String) {
        viewModelScope.launch {
            repository.clearExamHistory(nodeId)
        }
    }

    fun syncFromGitHub() {
        viewModelScope.launch {
            _syncStatus.value = "正在从 GitHub 同步..."
            val res = repository.syncFromGitHub()
            _syncStatus.value = res.fold(
                onSuccess = { count -> "同步成功：$count 节点" },
                onFailure = { err -> "同步失败：${err.message}" },
            )
        }
    }
}
