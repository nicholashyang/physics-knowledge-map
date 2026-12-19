package com.physicsmap.app.update

import android.app.Application
import android.app.job.JobInfo
import android.app.job.JobScheduler
import android.app.job.JobParameters
import android.app.job.JobService
import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.net.ConnectivityManager
import android.os.Build
import androidx.core.content.pm.PackageInfoCompat
import com.physicsmap.app.BuildConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import okio.ByteString
import okio.ByteString.Companion.toByteString
import java.io.File
import java.io.IOException
import java.util.concurrent.TimeUnit

private const val JOB_ID = 1001
private val interval = TimeUnit.HOURS.toMillis(12)

internal fun shouldFetchRelease(manual: Boolean, download: Boolean, ageMillis: Long) =
    !download && (manual || ageMillis !in 0L until interval)

internal fun canDownload(explicit: Boolean, automatic: Boolean, metered: Boolean) =
    explicit || (automatic && !metered)

internal data class ApkIdentity(
    val name: String,
    val version: String?,
    val code: Long,
    val signers: Set<ByteString>,
) {
    fun verifyUpgrade(candidate: ApkIdentity, expected: String) {
        check(candidate.name == name && candidate.version == expected && candidate.code > code) {
            "安装包或版本不匹配，无法安装"
        }
        check(signers.isNotEmpty() && candidate.signers == signers) {
            "签名不同，无法覆盖安装。请保留当前应用和数据"
        }
    }
}

class PhysicsMapApplication : Application() {
    val updates by lazy { AppUpdater(this) }
}

class UpdateJobService : JobService() {
    private var running: Job? = null

    override fun onStartJob(params: JobParameters): Boolean {
        val updater = (application as PhysicsMapApplication).updates
        running = CoroutineScope(Dispatchers.Main).launch {
            updater.refresh()
            jobFinished(params, false)
        }
        return true
    }

    override fun onStopJob(params: JobParameters): Boolean {
        running?.cancel()
        return true
    }
}

data class UpdateState(
    val automatic: Boolean,
    val message: String = "尚未检查",
    val available: String? = null,
    val busy: Boolean = false,
    val ready: Boolean = false,
    val percent: Int? = null,
)

class AppUpdater internal constructor(
    private val app: Application,
    private val feed: ReleaseFeed = ReleaseFeed(),
) {
    private val prefs = app.getSharedPreferences("app_updates", Context.MODE_PRIVATE)
    private val scheduler = app.getSystemService(JobScheduler::class.java)
    private val network = app.getSystemService(ConnectivityManager::class.java)
    private val directory = File(app.cacheDir, "updates")
    private val lock = Mutex()
    private val status = MutableStateFlow(UpdateState(prefs.getBoolean("automatic", true)))
    val state = status.asStateFlow()

    fun schedule() {
        if (!status.value.automatic) {
            scheduler.cancel(JOB_ID)
        } else if (scheduler.getPendingJob(JOB_ID) == null) {
            val job = JobInfo.Builder(JOB_ID, ComponentName(app, UpdateJobService::class.java))
                .setRequiredNetworkType(JobInfo.NETWORK_TYPE_UNMETERED)
                .setPersisted(true)
                .setPeriodic(interval)
                .build()
            if (runCatching { scheduler.schedule(job) }.getOrNull() != JobScheduler.RESULT_SUCCESS) {
                status.update { it.copy(message = "后台任务不可用，打开应用时仍会检查") }
            }
        }
    }

    fun setAutomatic(enabled: Boolean) {
        prefs.edit().putBoolean("automatic", enabled).apply()
        status.update { it.copy(automatic = enabled) }
        schedule()
    }

    private fun cachedRelease(): Release? = runCatching {
        prefs.getString("release", null)?.let { Json.decodeFromString<Release>(it) }
            ?.takeIf { isNewer(it.version, BuildConfig.VERSION_NAME) }
    }.getOrNull()

    private fun apk(release: Release) = File(directory, "${release.version}.apk")

    // The job and the foreground share one writer and a validated, offline-capable download.
    suspend fun refresh(manual: Boolean = false, download: Boolean = false) = withContext(Dispatchers.IO) {
        if ((!manual && !status.value.automatic) || !lock.tryLock()) return@withContext
        val previous = status.value
        var release = cachedRelease()
        try {
            val age = System.currentTimeMillis() - prefs.getLong("checked", 0)
            val shouldCheck = shouldFetchRelease(manual, download, age)
            if (!shouldCheck && release == null) {
                directory.listFiles()?.forEach { it.delete() }
                status.update { UpdateState(it.automatic, "当前已是最新版本") }
                return@withContext
            }
            status.update { it.copy(busy = true, ready = false, message = "正在检查版本…") }
            if (shouldCheck) {
                try {
                    release = feed.latest(BuildConfig.VERSION_NAME)
                    currentCoroutineContext().ensureActive()
                    prefs.edit()
                        .putLong("checked", System.currentTimeMillis())
                        .putString("release", release?.let { Json.encodeToString(it) })
                        .apply()
                } catch (e: IOException) {
                    // An already verified update is still installable without network access.
                    if (release == null || !apk(release).isFile) throw e
                }
            }
            val next = release
            directory.listFiles()?.filter { it != next?.let(::apk) }?.forEach { it.delete() }
            if (next == null) {
                status.update { UpdateState(it.automatic, "当前已是最新版本") }
                return@withContext
            }
            val target = apk(next)
            status.update { it.copy(available = next.version, message = "发现新版本 ${next.version}") }
            if (!target.exists()) {
                fun allowed() = canDownload(download, status.value.automatic, network.isActiveNetworkMetered)
                if (!allowed()) {
                    status.update { it.copy(message = "新版 ${next.version} 可下载（${(next.size + 1048575) / 1048576} MB）") }
                    return@withContext
                }
                check(directory.isDirectory || directory.mkdirs()) { "无法创建更新目录" }
                val staging = File(directory, "pending.apk")
                val ctx = currentCoroutineContext()
                try {
                    feed.download(next, staging) { percent ->
                        ctx.ensureActive()
                        check(allowed()) { "已暂停自动下载，可稍后重试" }
                        status.update { it.copy(percent = percent, message = "正在下载 ${next.version} · $percent%") }
                    }
                    validateApk(staging, next, justDownloaded = true)
                    check(staging.renameTo(target)) { "无法保存安装包" }
                } finally {
                    staging.delete()
                }
            } else {
                validateApk(target, next)
            }
            status.update { it.copy(ready = true, message = "新版 ${next.version} 已就绪") }
        } catch (cancelled: CancellationException) {
            status.update { previous.copy(automatic = it.automatic) }
            throw cancelled
        } catch (e: Exception) {
            status.update {
                val message = when (e) {
                    is IOException -> "网络或存储异常，请稍后重试"
                    is IllegalStateException -> e.message ?: "更新失败"
                    else -> "无法验证更新，请稍后重试"
                }
                it.copy(message = message, available = release?.version, ready = false)
            }
        } finally {
            status.update { it.copy(busy = false, percent = null) }
            lock.unlock()
        }
    }

    suspend fun installerFile(): File? = withContext(Dispatchers.IO) {
        val release = cachedRelease() ?: return@withContext null
        val file = apk(release)
        try {
            validateApk(file, release)
            file
        } catch (_: Exception) {
            status.update { it.copy(ready = false, message = "安装包不可用，请重新下载") }
            null
        }
    }

    @Suppress("DEPRECATION")
    private fun validateApk(file: File, release: Release, justDownloaded: Boolean = false) {
        val pm = app.packageManager
        val flags = if (Build.VERSION.SDK_INT >= 28) PackageManager.GET_SIGNING_CERTIFICATES else PackageManager.GET_SIGNATURES
        fun PackageInfo.identity(): ApkIdentity {
            val certs = if (Build.VERSION.SDK_INT >= 28) signingInfo?.apkContentsSigners else signatures
            return ApkIdentity(
                packageName, versionName, PackageInfoCompat.getLongVersionCode(this),
                certs.orEmpty().map { it.toByteArray().toByteString() }.toSet(),
            )
        }
        try {
            if (!justDownloaded) release.verifyFile(file)
            val candidate = pm.getPackageArchiveInfo(file.path, flags) ?: error("无法读取安装包")
            val installed = pm.getPackageInfo(app.packageName, flags)
            installed.identity().verifyUpgrade(candidate.identity(), release.version)
        } catch (e: Exception) {
            file.delete()
            throw e
        }
    }
}
