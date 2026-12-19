package com.physicsmap.app.update

import android.app.Application
import android.app.job.JobScheduler
import android.content.Context
import com.physicsmap.app.BuildConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.withContext
import java.io.File
import java.util.concurrent.TimeUnit

private val interval = TimeUnit.HOURS.toMillis(12)

class PhysicsMapApplication : Application() {
    val updates by lazy { AppUpdater(this) }
}

data class UpdateState(
    val automatic: Boolean,
    val message: String = "尚未检查",
    val available: String? = null,
    val busy: Boolean = false,
)

class AppUpdater internal constructor(
    private val app: Application,
    private val feed: ReleaseFeed = ReleaseFeed(),
) {
    private val prefs = app.getSharedPreferences("app_updates", Context.MODE_PRIVATE)
    private val lock = Mutex()
    private val status = MutableStateFlow(UpdateState(prefs.getBoolean("automatic", true)))
    val state = status.asStateFlow()

    fun setAutomatic(enabled: Boolean) {
        prefs.edit().putBoolean("automatic", enabled).apply()
        status.update { it.copy(automatic = enabled) }
    }

    // Retire only the previous updater's job, metadata and private package cache.
    private fun retireInstaller() {
        if (prefs.getBoolean("installer_retired", false)) return
        app.getSystemService(JobScheduler::class.java)?.cancel(1001)
        val directory = File(app.cacheDir, "updates")
        val removed = directory.listFiles().orEmpty().filter { it.isFile && it.extension == "apk" }
            .all { it.delete() }
        prefs.edit().remove("release").remove("checked").putBoolean("installer_retired", removed).apply()
    }

    suspend fun refresh(manual: Boolean = false) = withContext(Dispatchers.IO) {
        if (!lock.tryLock()) return@withContext
        try {
            retireInstaller()
            if (!manual && !status.value.automatic) return@withContext
            val age = System.currentTimeMillis() - prefs.getLong("checked", 0)
            val installed = BuildConfig.VERSION_NAME
            val available = if (!manual && age in 0L until interval && prefs.getString("installed", null) == installed) {
                prefs.getString("available", null)?.takeIf { isNewer(it, installed) }
            } else {
                status.update { it.copy(busy = true, message = "正在检查版本…") }
                feed.latest(installed).also { version ->
                    prefs.edit().putLong("checked", System.currentTimeMillis())
                        .putString("installed", installed).putString("available", version).apply()
                }
            }
            status.update {
                it.copy(available = available, message = available?.let { v -> "发现新版本 v$v" } ?: "当前已是最新版本")
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            status.update { it.copy(message = "暂时无法检查更新，可前往发布页查看") }
        } finally {
            status.update { it.copy(busy = false) }
            lock.unlock()
        }
    }
}
