@file:Suppress("DEPRECATION") // Robolectric's active-network test fixture uses NetworkInfo.

package com.physicsmap.app.update

import android.app.Application
import android.app.job.JobInfo
import android.app.job.JobScheduler
import android.content.pm.PackageInfo
import android.content.pm.Signature
import android.content.pm.SigningInfo
import android.net.ConnectivityManager
import android.net.NetworkInfo
import com.physicsmap.app.BuildConfig
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okio.ByteString.Companion.encodeUtf8
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowNetworkInfo
import java.io.File
import java.util.concurrent.TimeUnit

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], application = Application::class)
class AppUpdaterIntegrationTest {
    private val app get() = RuntimeEnvironment.getApplication()
    private val version = "99.0.0"
    private val digest = "sha256:${"apk".encodeUtf8().sha256().hex()}"
    private val metadata = """
        {"tag_name":"v$version","draft":false,"prerelease":false,"assets":[
          {"name":"physics-knowledge-map-v$version.apk","state":"uploaded","size":3,"digest":"$digest"}
        ]}
    """.trimIndent()

    private fun updater(server: MockWebServer) = AppUpdater(app, ReleaseFeed(
        OkHttpClient.Builder().addInterceptor { chain ->
            chain.proceed(chain.request().newBuilder().url(server.url("/")).build())
        }.callTimeout(3, TimeUnit.SECONDS).build(),
    ))

    @Test fun registersOnePersistentJobAndRespectsOptOutAcrossRestart() = runBlocking {
        MockWebServer().use { server ->
            val updater = updater(server)
            val scheduler = app.getSystemService(JobScheduler::class.java)!!
            updater.schedule()
            updater.schedule()
            val job = scheduler.allPendingJobs.single { it.service.className == UpdateJobService::class.java.name }
            assertTrue(job.isPersisted)
            assertEquals(JobInfo.NETWORK_TYPE_UNMETERED, job.networkType)
            assertEquals(TimeUnit.HOURS.toMillis(12), job.intervalMillis)
            updater.setAutomatic(false)
            assertNull(scheduler.getPendingJob(job.id))
            val reopened = updater(server)
            assertFalse(reopened.state.value.automatic)
            reopened.refresh()
            assertEquals(0, server.requestCount)
        }
    }

    private fun connect(type: Int) {
        val info = ShadowNetworkInfo.newInstance(NetworkInfo.DetailedState.CONNECTED, type, 0, true, true)
        shadowOf(app.getSystemService(ConnectivityManager::class.java)!!).setActiveNetworkInfo(info)
    }

    // Simulate the Android package parser. File bytes and digests still go through the real downloader.
    private fun configurePackageManager(sameSigner: Boolean) {
        val pm = shadowOf(app.packageManager)
        fun info(name: String, code: Int, signer: String) = PackageInfo().apply {
            packageName = app.packageName
            versionName = name
            longVersionCode = code.toLong()
            signatures = arrayOf(Signature(signer))
            signingInfo = SigningInfo().apply { shadowOf(this).setSignatures(arrayOf(Signature(signer))) }
        }
        pm.installPackage(info(BuildConfig.VERSION_NAME, BuildConfig.VERSION_CODE, "00"))
        val candidate = info(version, BuildConfig.VERSION_CODE + 1, if (sameSigner) "00" else "01")
        for (name in listOf("pending.apk", "$version.apk")) {
            pm.setPackageArchiveInfo(File(app.cacheDir, "updates/$name").path, candidate)
        }
    }

    @Test fun defersMeteredDownloadsThenVerifiesAgainBeforeHandingToInstaller() = runBlocking {
        MockWebServer().use { server ->
            configurePackageManager(sameSigner = true)
            connect(ConnectivityManager.TYPE_MOBILE)
            server.enqueue(MockResponse().setBody(metadata))
            server.enqueue(MockResponse().setBody("apk"))
            val check = updater(server)
            check.refresh()
            assertEquals(version, check.state.value.available)
            assertFalse(check.state.value.ready)
            assertEquals(1, server.requestCount)
            connect(ConnectivityManager.TYPE_WIFI)
            val reopened = updater(server)
            reopened.refresh()
            assertEquals(2, server.requestCount)
            assertTrue(reopened.state.value.message, reopened.state.value.ready)
            val file = checkNotNull(reopened.installerFile())
            assertEquals("apk", file.readText())
            file.writeText("bad")
            assertNull(reopened.installerFile())
            assertFalse(file.exists())
            assertFalse(reopened.state.value.ready)
        }
    }

    @Test fun rejectsWrongSigningCertificateEvenWithMatchingDownloadDigest() = runBlocking {
        MockWebServer().use { server ->
            configurePackageManager(sameSigner = false)
            connect(ConnectivityManager.TYPE_WIFI)
            server.enqueue(MockResponse().setBody(metadata))
            server.enqueue(MockResponse().setBody("apk"))
            val check = updater(server)
            check.refresh()
            assertEquals(2, server.requestCount)
            assertTrue(check.state.value.message, check.state.value.message.contains("签名"))
            assertFalse(check.state.value.ready)
            assertTrue(File(app.cacheDir, "updates").listFiles().isNullOrEmpty())
        }
    }
}
