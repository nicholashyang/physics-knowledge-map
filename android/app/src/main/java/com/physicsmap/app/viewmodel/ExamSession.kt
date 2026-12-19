package com.physicsmap.app.viewmodel

import com.physicsmap.app.ai.AiStreamEvent
import com.physicsmap.app.data.model.OralExamTier
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

internal data class ExamState(
    val tier: OralExamTier = OralExamTier.L1_CONCEPT,
    val model: String? = null,
    val text: String = "",
    val error: String? = null,
    val clearing: Boolean = false,
) {
    val streaming get() = model != null
}

/** Owned by one node. Calls, including stop and clear, are serialized on the UI thread. */
internal class ExamSession(private val scope: CoroutineScope) {
    private val mutable = MutableStateFlow(ExamState())
    val state = mutable.asStateFlow()
    private var job: Job? = null

    fun setTier(tier: OralExamTier) {
        if (!state.value.streaming) mutable.value = state.value.copy(tier = tier)
    }

    fun start(
        model: String,
        problem: String?,
        events: Flow<AiStreamEvent>,
        save: suspend (String) -> Unit,
    ): Boolean {
        val before = state.value
        if (before.streaming || before.clearing) return false
        if (problem != null) {
            mutable.value = before.copy(error = problem)
            return false
        }
        mutable.value = ExamState(before.tier, model)
        job = scope.launch(start = CoroutineStart.UNDISPATCHED) {
            val reply = StringBuilder()
            var completed = false
            var error: String? = null
            try {
                events.collect { event ->
                    ensureActive()
                    if (completed || error != null) return@collect
                    when (event) {
                        is AiStreamEvent.Delta -> {
                            reply.append(event.text)
                            mutable.value = state.value.copy(text = reply.toString())
                        }
                        is AiStreamEvent.Error -> error = event.message
                        AiStreamEvent.Completed -> completed = true
                    }
                }
                ensureActive()
                if (error == null) {
                    if (completed && reply.isNotBlank()) save(reply.toString())
                    else error = "没有收到完整回答，请重试"
                }
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                error = "口试记录读写失败，请检查可用空间后重试"
            } finally {
                mutable.value = state.value.copy(model = null, text = "", error = error)
            }
        }
        return true
    }

    fun stop() {
        job?.cancel()
    }

    fun clear(delete: suspend () -> Unit) {
        if (state.value.clearing) return
        mutable.value = state.value.copy(clearing = true)
        scope.launch {
            try {
                job?.cancelAndJoin()
                delete()
                mutable.value = ExamState(tier = state.value.tier)
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                mutable.value = state.value.copy(clearing = false, error = "无法清空口试记录，请重试")
            }
        }
    }
}
