package com.physicsmap.app

import android.os.Looper
import android.net.Uri
import java.io.File
import java.util.concurrent.TimeUnit
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import androidx.lifecycle.ViewModelProvider
import com.physicsmap.app.data.local.AppDatabase
import com.physicsmap.app.data.model.AiProviderProtocol
import com.physicsmap.app.data.model.TokenRates
import com.physicsmap.app.ai.withRate
import com.physicsmap.app.viewmodel.UsagePeriod
import com.physicsmap.app.update.PhysicsMapApplication
import com.physicsmap.app.viewmodel.AppViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class AppStartupTest {
    private val app get() = RuntimeEnvironment.getApplication() as PhysicsMapApplication

    @Before fun resetTestApp() {
        app.updates.setAutomatic(false)
        // Room's process-wide singleton survives consecutive activities in the same test JVM.
        runBlocking(Dispatchers.IO) { AppDatabase.getInstance(app).clearAllTables() }
    }

    private fun awaitUi(condition: () -> Boolean) {
        val deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(8)
        while (!condition()) {
            if (System.nanoTime() > deadline) fail("UI did not settle")
            shadowOf(Looper.getMainLooper()).idle()
            Thread.sleep(10)
        }
    }

    @Test fun goesFromSettingsToLocalStreamAndConfirmsRestoreBeforeWriting() {
        val controller = Robolectric.buildActivity(MainActivity::class.java).setup()
        try {
            val vm = ViewModelProvider(controller.get())[AppViewModel::class.java]
            awaitUi { vm.graph.value.nodes.isNotEmpty() }
            MockWebServer().use { server ->
                server.enqueue(MockResponse().setBody("""{"choices":[{"message":{"content":"OK"}}],"usage":{"prompt_tokens":3,"completion_tokens":1}}"""))
                val answer = """{"choices":[{"delta":{"content":"已收到"},"finish_reason":"stop"}]}"""
                server.enqueue(MockResponse().setHeader("Content-Type", "text/event-stream").setBody("data: $answer\n\n"))
                val settings = vm.providers
                settings.changeKey(settings.current.active, "test-official-secret")
                settings.create(AiProviderProtocol.OPENAI_COMPATIBLE)
                settings.edit(settings.current.active.copy(baseUrl = server.url("/v1").toString(), model = "local"))
                settings.edit(settings.current.active.withRate(TokenRates(200, 20, 300)))
                settings.test()
                awaitUi { !settings.current.testing }
                assertTrue(settings.current.result.toString(), settings.current.result?.ok == true)
                assertTrue(vm.sendOralExamMessage("F1.4", "我的答案", null))
                awaitUi { !vm.exam("F1.4").state.value.streaming }
                assertNull(vm.exam("F1.4").state.value.error)
                assertEquals(2, server.requestCount)
                fun usage() = runBlocking { withTimeout(5000) { vm.usage.observe(UsagePeriod.ALL).first() } }
                val report = usage()
                assertEquals(2, report.total.success)
                assertEquals(1, report.total.probes)
                assertEquals(1, report.total.missingUsage)
                assertEquals(900L, report.total.nanoUsd)
                repeat(2) {
                    val request = server.takeRequest(1, TimeUnit.SECONDS)!!
                    assertNull(request.getHeader("Authorization"))
                    assertEquals("/v1/chat/completions", request.path)
                    assertFalse(request.body.readUtf8().contains("test-official-secret"))
                }
                val history = runBlocking { vm.repository.recentMessages("F1.4") }
                assertEquals(listOf("我的答案", "已收到"), history.map { it.content })
                assertTrue(runBlocking { vm.repository.recentMessages("QCD4.5") }.isEmpty())
                val file = File(app.cacheDir, "restore.json")
                val uri = Uri.fromFile(file)
                vm.exportBackup(uri)
                awaitUi { !vm.dataTransfer.value.busy }
                assertFalse(vm.dataTransfer.value.failed)
                assertFalse(file.readText().contains("test-official-secret"))
                assertFalse(file.readText().contains("estimateNanoUsd"))
                vm.clearExamHistory("F1.4")
                awaitUi { !vm.exam("F1.4").state.value.clearing }
                vm.previewBackup(uri)
                awaitUi { !vm.dataTransfer.value.busy }
                assertNotNull(vm.dataTransfer.value.preview)
                vm.decideRestore(false)
                assertTrue(runBlocking { vm.repository.recentMessages("F1.4") }.isEmpty())
                vm.previewBackup(uri)
                awaitUi { !vm.dataTransfer.value.busy }
                vm.decideRestore(true)
                awaitUi { !vm.dataTransfer.value.busy }
                assertEquals(history.map { it.content }, runBlocking { vm.repository.recentMessages("F1.4") }.map { it.content })
                assertEquals(report.calls, usage().calls)
            }
        } finally {
            controller.pause().stop().destroy()
        }
    }

    @Test fun launchesWithOfficialSettingsAndStopsBeforeSendingWithoutACredential() {
        val controller = Robolectric.buildActivity(MainActivity::class.java).setup()
        try {
            val vm = ViewModelProvider(controller.get())[AppViewModel::class.java]
            val graph = runBlocking { withTimeout(5000) { vm.graph.first { it.nodes.isNotEmpty() } } }
            assertEquals(340, graph.nodes.size)
            assertEquals(AiProviderProtocol.OPENAI, vm.providers.current.active.protocol)
            val before = runBlocking { vm.repository.recentMessages("F1.4") }
            assertFalse(vm.sendOralExamMessage("F1.4", "draft", null))
            assertNotNull(vm.exam("F1.4").state.value.error)
            assertNull(vm.exam("QCD4.5").state.value.error)
            assertEquals(before, runBlocking { vm.repository.recentMessages("F1.4") })
            shadowOf(Looper.getMainLooper()).idle()
        } finally {
            controller.pause().stop().destroy()
        }
    }
}
