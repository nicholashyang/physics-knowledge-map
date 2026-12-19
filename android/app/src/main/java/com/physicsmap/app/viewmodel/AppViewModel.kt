package com.physicsmap.app.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.physicsmap.app.ai.AiStreamClient
import com.physicsmap.app.ai.AiStreamEvent
import com.physicsmap.app.ai.ChatTurn
import com.physicsmap.app.ai.GradingProposalParser
import com.physicsmap.app.ai.ImageEncoder
import com.physicsmap.app.ai.OralExamPromptBuilder
import com.physicsmap.app.ai.ProviderConfig
import com.physicsmap.app.data.local.AppDatabase
import com.physicsmap.app.data.local.EncryptedKeyStoreRepository
import com.physicsmap.app.data.local.ExamMessageEntity
import com.physicsmap.app.data.model.DashboardMetrics
import com.physicsmap.app.data.model.GradingProposal
import com.physicsmap.app.data.model.KnowledgeGraph
import com.physicsmap.app.data.model.MasteryLevel
import com.physicsmap.app.data.model.NodeProgress
import com.physicsmap.app.data.model.CalibrationBackup
import com.physicsmap.app.data.model.ThemeMode
import com.physicsmap.app.data.repository.BackupProblem
import com.physicsmap.app.data.repository.KnowledgeRepository
import com.physicsmap.app.ui.screens.MapFilterState
import com.physicsmap.app.update.PhysicsMapApplication
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

data class DataTransferState(
    val busy: Boolean = false,
    val message: String? = null,
    val preview: String? = null,
    val failed: Boolean = false,
)

class AppViewModel(application: Application, private val savedState: SavedStateHandle) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)
    private val keyStore = EncryptedKeyStoreRepository(application)
    val repository = KnowledgeRepository(application, db)
    internal val usage = UsageHistory(db.apiUsageDao(), viewModelScope)
    private val aiClient = AiStreamClient(recordUsage = usage::record)
    private val updates = getApplication<PhysicsMapApplication>().updates
    val updateState = updates.state

    fun setAutomaticUpdate(enabled: Boolean) {
        updates.setAutomatic(enabled)
        if (enabled) checkUpdate()
    }

    fun checkUpdate() {
        viewModelScope.launch { updates.refresh(manual = true) }
    }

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

    val focusedNodeId = savedState.getStateFlow("focusedNodeId", "F1.4")
    val mapFilter = savedState.getStateFlow("mapFilter", MapFilterState())

    val providers = ProviderSettings(keyStore, viewModelScope, aiClient::testConnection)
    private val sessions = mutableMapOf<String, ExamSession>()
    internal fun exam(nodeId: String) = sessions.getOrPut(nodeId) { ExamSession(viewModelScope) }

    private val transfer = MutableStateFlow(DataTransferState())
    val dataTransfer = transfer.asStateFlow()
    private var pending: CalibrationBackup? = null

    init {
        viewModelScope.launch {
            repository.loadInitialGraph()
        }
    }

    fun observeExamMessages(nodeId: String): Flow<List<ExamMessageEntity>> =
        repository.observeExamMessages(nodeId)

    fun setThemeMode(mode: ThemeMode) {
        keyStore.setThemeMode(mode)
        _themeMode.value = mode
    }

    fun selectNode(nodeId: String) {
        savedState["focusedNodeId"] = nodeId
    }

    fun updateMapFilter(filter: MapFilterState) {
        savedState["mapFilter"] = filter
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

    fun sendOralExamMessage(nodeId: String, userText: String, imageUri: Uri?): Boolean {
        val node = repository.getNode(nodeId) ?: return false
        val currentLevel = progressMap.value[nodeId]?.mastery ?: MasteryLevel.UNTESTED
        val session = exam(nodeId)
        val tier = session.state.value.tier
        val provider = providers.current
        val profile = provider.active
        val problem = if (provider.legacyKey) "请先在设置中确认旧密钥的归属或重新输入密钥"
            else ProviderConfig.problem(profile, provider.key)
        val text = userText.ifBlank { "请审阅我的手写推导照片。" }
        val events = flow {
            val encoded = imageUri?.let { ImageEncoder.encodeUriToBase64Jpeg(getApplication(), it) }
            if (imageUri != null && encoded == null) {
                emit(AiStreamEvent.Error("无法读取照片，请重新选择。消息尚未发送"))
                return@flow
            }
            val history = repository.recentMessages(nodeId).map { ChatTurn(it.role, it.content) } +
                ChatTurn("user", text, encoded)
            repository.saveExamMessage(
                ExamMessageEntity(nodeId = nodeId, role = "user", content = text, tierCode = tier.code),
                image = encoded,
            )
            val prompt = OralExamPromptBuilder.buildSystemPrompt(node, currentLevel, tier)
            emitAll(aiClient.streamOralExam(profile, provider.key, prompt, history))
        }
        return session.start(profile.model, problem, events) { answer ->
            val proposal = GradingProposalParser.extract(answer)
            repository.saveExamMessage(
                ExamMessageEntity(
                    nodeId = nodeId, role = "assistant", content = answer, tierCode = tier.code,
                    gradingJson = proposal?.let { Json.encodeToString(it) },
                )
            )
        }
    }

    fun applyGradingProposal(messageId: Long, nodeId: String, proposal: GradingProposal) {
        viewModelScope.launch { repository.applyGrading(messageId, nodeId, proposal) }
    }

    fun clearExamHistory(nodeId: String) {
        exam(nodeId).clear { repository.clearExamHistory(nodeId) }
    }

    private fun transferData(label: String, failure: String, action: suspend () -> DataTransferState) {
        if (transfer.value.busy || pending != null) return
        transfer.value = DataTransferState(busy = true, message = label)
        viewModelScope.launch {
            transfer.value = try {
                action()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                DataTransferState(message = (e as? BackupProblem)?.message ?: failure, failed = true)
            }
        }
    }

    fun exportBackup(uri: Uri) = transferData("正在备份…", "未能保存备份，请检查文件位置和剩余空间") {
        val missing = repository.backups.write(uri)
        DataTransferState(message = if (missing == 0) "备份已保存" else "备份已保存，$missing 张旧照片无法读取，已跳过")
    }

    fun previewBackup(uri: Uri) = transferData("正在检查备份…", "备份无法读取或格式不正确，未写入任何数据") {
        val backup = repository.backups.read(uri)
        val omitted = backup.messages.count { it.imageMissing }
        pending = backup
        DataTransferState(preview = buildString {
            append("此备份包含 ${backup.nodes.size} 条进度、${backup.messages.size} 条口试记录")
            append("和 ${backup.messages.count { it.imageBase64Jpeg != null }} 张照片。")
            if (omitted > 0) append("另有 $omitted 张旧照片在备份时不可用。")
            append("\n\n同一节点的进度将被覆盖，口试记录会合并去重。其他节点的进度和服务设置会保留。")
        })
    }

    fun decideRestore(confirm: Boolean) {
        val backup = pending ?: return
        pending = null
        transfer.value = DataTransferState()
        if (!confirm) return
        transferData("正在恢复…", "恢复失败，原有数据已保留") {
            val added = repository.backups.restore(backup)
            DataTransferState(message = "恢复完成，更新 ${backup.nodes.size} 条进度，新增 $added 条口试记录")
        }
    }

    fun syncFromGitHub() = transferData("正在从 GitHub 同步图谱…", "同步失败，已保留本地图谱") {
        repository.syncFromGitHub().fold(
            onSuccess = { DataTransferState(message = "同步成功，共 $it 个节点") },
            onFailure = { err ->
                val reason = err.message?.takeIf { it.startsWith("图谱") || it.startsWith("远端图谱") }
                DataTransferState(message = reason ?: "同步失败，请检查网络或远端文件。已保留本地图谱", failed = true)
            },
        )
    }
}
