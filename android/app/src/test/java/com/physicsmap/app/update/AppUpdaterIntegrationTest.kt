package com.physicsmap.app.update

import android.app.Application
import android.app.job.JobInfo
import android.app.job.JobScheduler
import android.content.ComponentName
import android.content.Context
import android.net.Uri
import androidx.room.Room
import com.physicsmap.app.data.local.AppDatabase
import com.physicsmap.app.data.local.ExamMessageEntity
import com.physicsmap.app.data.local.NodeProgressEntity
import java.io.File
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], application = Application::class)
class AppUpdaterIntegrationTest {
    private val app get() = RuntimeEnvironment.getApplication()
    private val prefs get() = app.getSharedPreferences("app_updates", Context.MODE_PRIVATE)
    private val metadata = """
        {"tag_name":"v99.0.0","draft":false,"prerelease":false,"assets":[
          {"name":"physics-knowledge-map-v99.0.0-release.apk","state":"uploaded"}
        ]}
    """.trimIndent()

    private fun updater(server: MockWebServer) = AppUpdater(app, ReleaseFeed(
        OkHttpClient.Builder().addInterceptor { chain ->
            chain.proceed(chain.request().newBuilder().url(server.url("/")).build())
        }.callTimeout(3, TimeUnit.SECONDS).build(),
    ))

    @Test fun foregroundCheckCachesOnlyTheVersionUntilManualRefreshOrExpiry() = runBlocking {
        MockWebServer().use { server ->
            server.enqueue(MockResponse().setBody(metadata))
            server.enqueue(MockResponse().setBody(metadata))
            server.enqueue(MockResponse().setResponseCode(503))
            updater(server).refresh()
            val reopened = updater(server)
            reopened.refresh()
            assertEquals("99.0.0", reopened.state.value.available)
            assertEquals(1, server.requestCount)
            prefs.edit().putLong("checked", System.currentTimeMillis() - TimeUnit.HOURS.toMillis(12)).apply()
            reopened.refresh()
            assertEquals(2, server.requestCount)
            reopened.refresh(manual = true)
            assertEquals(3, server.requestCount)
            assertFalse(reopened.state.value.busy)
            assertTrue(reopened.state.value.message.contains("暂时无法检查更新"))
            assertFalse(File(app.cacheDir, "updates").exists())
            assertTrue(app.getSystemService(JobScheduler::class.java)!!.allPendingJobs.isEmpty())
        }
    }

    @Test fun optOutSurvivesUpgradeAndStillAllowsManualChecks() = runBlocking {
        MockWebServer().use { server ->
            prefs.edit().putBoolean("automatic", false).apply()
            val check = updater(server)
            check.refresh()
            assertFalse(check.state.value.automatic)
            assertEquals(0, server.requestCount)
            server.enqueue(MockResponse().setBody(metadata))
            check.refresh(manual = true)
            assertEquals("99.0.0", check.state.value.available)
            assertEquals(1, server.requestCount)
            assertFalse(updater(server).state.value.automatic)
        }
    }

    @Test fun retiresOnlyLegacyInstallerAndPreservesExistingDataOnReopen() = runBlocking(Dispatchers.IO) {
        val scheduler = app.getSystemService(JobScheduler::class.java)!!
        val service = ComponentName(app, "com.physicsmap.app.update.UpdateJobService")
        scheduler.schedule(JobInfo.Builder(1001, service).setPeriodic(TimeUnit.HOURS.toMillis(12)).build())
        assertNotNull(scheduler.getPendingJob(1001))
        val updates = File(app.cacheDir, "updates").apply { mkdirs() }
        for (name in listOf("pending.apk", "0.3.1.apk")) File(updates, name).writeText("old installer")
        prefs.edit().putString("release", "legacy").putLong("checked", 1).putBoolean("automatic", false).apply()
        val settings = app.getSharedPreferences("pkm_secure_keystore_prefs", Context.MODE_PRIVATE)
        settings.edit().putString("opaque-entry", "preserved").commit()
        val photo = File(app.filesDir, "exam-images/exam-test.jpg")
        photo.parentFile!!.mkdirs()
        photo.writeText("photo bytes")
        val progress = NodeProgressEntity("F1.4", "L2", isBlockingGap = true, lastSummary = "旧版记录")
        val message = ExamMessageEntity(1L, "F1.4", "user", "推导", Uri.fromFile(photo).toString())
        suspend fun withDatabase(block: suspend (AppDatabase) -> Unit) {
            val db = Room.databaseBuilder(app, AppDatabase::class.java, "physics_knowledge_map.db").build()
            try {
                block(db)
            } finally {
                db.close()
            }
        }
        withDatabase { db ->
            db.nodeProgressDao().upsert(progress)
            db.examMessageDao().insert(message)
        }
        repeat(2) { AppUpdater(app).refresh() }
        assertNull(scheduler.getPendingJob(1001))
        assertTrue(updates.listFiles().isNullOrEmpty())
        assertFalse(prefs.contains("release"))
        assertEquals("preserved", settings.getString("opaque-entry", null))
        assertEquals("photo bytes", photo.readText())
        withDatabase { db ->
            assertEquals(progress, db.nodeProgressDao().getById("F1.4"))
            assertEquals(listOf(message), db.examMessageDao().getForNode("F1.4"))
        }
    }
}
