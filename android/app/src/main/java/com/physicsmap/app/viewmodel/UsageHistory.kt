package com.physicsmap.app.viewmodel

import com.physicsmap.app.data.local.ApiUsageDao
import com.physicsmap.app.data.local.ApiUsageEntity
import com.physicsmap.app.data.local.CallStatus
import java.time.ZonedDateTime
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch

internal enum class UsagePeriod(val label: String) {
    TODAY("今天"), MONTH("本月"), ALL("全部");

    fun range(now: ZonedDateTime): Pair<Long, Long> {
        if (this == ALL) return 0L to Long.MAX_VALUE
        val date = now.toLocalDate()
        val from = if (this == MONTH) date.withDayOfMonth(1) else date
        val until = if (this == MONTH) from.plusMonths(1) else from.plusDays(1)
        return from.atStartOfDay(now.zone).toInstant().toEpochMilli() to
            until.atStartOfDay(now.zone).toInstant().toEpochMilli()
    }
}

internal class UsageTotals(calls: List<ApiUsageEntity>) {
    val count = calls.size
    val success = calls.count { it.status == CallStatus.SUCCESS }
    val failed = calls.count { it.status == CallStatus.FAILED }
    val cancelled = count - success - failed
    val probes = calls.count { it.probe }
    val missingUsage = calls.count { it.tokens == null }
    val missingPrice = calls.count { it.tokens != null && it.estimateNanoUsd == null }
    val priced = count - missingUsage - missingPrice
    val nanoUsd = calls.sumOf { it.estimateNanoUsd ?: 0L }.takeIf { priced > 0 }
    val input = calls.sumOf { it.tokens?.inputTokens ?: 0L }
    val output = calls.sumOf { it.tokens?.outputTokens ?: 0L }
    val cached = calls.sumOf { it.tokens?.cachedTokens ?: 0L }
    val reasoning = calls.sumOf { it.tokens?.reasoningTokens ?: 0L }
}

internal class UsageReport(val calls: List<ApiUsageEntity>, val warning: String? = null) {
    val total = UsageTotals(calls)
    val byModel = calls.groupBy { it.provider to it.model }.mapValues { UsageTotals(it.value) }
}

internal class UsageHistory(private val dao: ApiUsageDao, private val scope: CoroutineScope) {
    private val warning = MutableStateFlow<String?>(null)

    suspend fun record(entry: ApiUsageEntity) {
        try {
            dao.insert(entry)
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            // Losing an accounting entry must not discard a valid exam reply.
            warning.value = "部分用量未能保存，请检查设备可用空间。"
        }
    }

    fun clear() {
        scope.launch {
            try {
                dao.clear()
                warning.value = null
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                warning.value = "未能清空用量记录，请重试。"
            }
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    fun observe(period: UsagePeriod): Flow<UsageReport> = flow {
        // Recompute local calendar boundaries across midnight and time-zone changes.
        while (true) {
            emit(period.range(ZonedDateTime.now()))
            delay(60_000)
        }
    }.distinctUntilChanged()
        .flatMapLatest { (start, end) -> dao.observe(start, end) }
        .combine(warning) { calls, error -> UsageReport(calls, error) }
        .catch { emit(UsageReport(emptyList(), "无法读取用量记录，请重新打开此页。")) }
        .flowOn(Dispatchers.Default)
}
