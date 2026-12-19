package com.physicsmap.app

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Insets
import android.net.Uri
import android.os.Looper
import android.view.WindowInsets
import androidx.compose.runtime.snapshots.Snapshot
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.platform.ViewRootForTest
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getAllSemanticsNodes
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.text.AnnotatedString
import androidx.core.view.allViews
import androidx.lifecycle.ViewModelProvider
import androidx.window.layout.FoldingFeature
import androidx.window.testing.layout.FoldingFeature
import androidx.window.testing.layout.TestWindowLayoutInfo
import androidx.window.testing.layout.WindowLayoutInfoPublisherRule
import com.physicsmap.app.ai.AiStreamEvent
import com.physicsmap.app.ai.customRate
import com.physicsmap.app.ai.reasoningEffort
import com.physicsmap.app.data.local.ApiUsageEntity
import com.physicsmap.app.data.local.CallStatus
import com.physicsmap.app.data.model.TokenUsage
import com.physicsmap.app.data.model.ReasoningEffort
import com.physicsmap.app.data.model.ThemeMode
import com.physicsmap.app.ui.components.FormulaView
import com.physicsmap.app.update.PhysicsMapApplication
import com.physicsmap.app.viewmodel.AppViewModel
import java.io.File
import java.time.Duration
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.android.controller.ActivityController
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import org.robolectric.shadows.ShadowDialog

@OptIn(ExperimentalComposeUiApi::class)
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "w720dp-h840dp-mdpi")
class FoldableNavigationTest {
    @get:Rule val windows = WindowLayoutInfoPublisherRule()
    private lateinit var controller: ActivityController<MainActivity>
    private lateinit var vm: AppViewModel
    private val graph get() = vm.graph.value
    private var originalScale = 1f

    @Before fun open() {
        originalScale = RuntimeEnvironment.getFontScale()
        (RuntimeEnvironment.getApplication() as PhysicsMapApplication).updates.setAutomatic(false)
        controller = Robolectric.buildActivity(MainActivity::class.java).setup()
        vm = ViewModelProvider(controller.get())[AppViewModel::class.java]
        runBlocking { withTimeout(5000) { vm.graph.first { it.nodes.isNotEmpty() } } }
        settle()
        val deadline = System.nanoTime() + 5_000_000_000
        while (vm.metrics.value.domainStats.isEmpty()) {
            check(System.nanoTime() < deadline) { "Dashboard did not load for ${graph.nodes.size} nodes" }
            Snapshot.sendApplyNotifications()
            shadowOf(Looper.getMainLooper()).idleFor(Duration.ofMillis(32))
            Thread.sleep(10)
        }
        settle()
    }

    @After fun close() {
        controller.pause().stop().destroy()
        RuntimeEnvironment.setFontScale(originalScale)
        shadowOf(Looper.getMainLooper()).idleFor(Duration.ofMillis(100))
    }

    private fun root() = controller.get().window.decorView.allViews.filterIsInstance<ViewRootForTest>().single()

    private fun settle() {
        // Flush writes before advancing the paused looper, including after a prior test's activity was destroyed.
        repeat(3) {
            Snapshot.sendApplyNotifications()
            shadowOf(Looper.getMainLooper()).idleFor(Duration.ofMillis(400))
            root().measureAndLayoutForTest()
        }
    }

    private fun resize(width: Int, height: Int = 840) {
        RuntimeEnvironment.setQualifiers("w${width}dp-h${height}dp-mdpi")
        controller.recreate()
        settle()
        assertEquals(width, root().view.width)
        assertEquals(height, root().view.height)
        assertTrue(vm === ViewModelProvider(controller.get())[AppViewModel::class.java])
    }

    private fun keyboard(height: Int) {
        controller.get().window.decorView.dispatchApplyWindowInsets(WindowInsets.Builder()
            .setInsets(WindowInsets.Type.statusBars(), Insets.of(0, 24, 0, 0))
            .setInsets(WindowInsets.Type.ime(), Insets.of(0, 0, 0, height))
            .setVisible(WindowInsets.Type.ime(), height > 0)
            .build())
        settle()
    }

    private fun nodes() = root().semanticsOwner.getAllSemanticsNodes(mergingEnabled = true)

    private fun lists() = nodes().filter { SemanticsActions.ScrollToIndex in it.config }.sortedBy { it.boundsInRoot.left }

    private fun readingPosition() = lists().last().config[SemanticsProperties.VerticalScrollAxisRange].value()

    private fun button(label: String) = nodes().single { n ->
        n.config.getOrNull(SemanticsProperties.ContentDescription)?.contains(label) == true &&
            SemanticsActions.OnClick in n.config
    }.boundsInRoot

    private fun checkDraft() {
        assertTrue(nodes().any { it.config.getOrNull(SemanticsProperties.EditableText)?.text == "我的推导" })
        assertTrue(button("移除图片").width > 0)
    }

    private fun hasText(text: String) = nodes().any { n ->
        n.config.getOrNull(SemanticsProperties.Text)?.any { it.text == text } == true
    }

    private fun hasDetail(id: String) = nodes().any { node ->
        // Linked nodes also display the ID, but only the detail heading isn't clickable.
        SemanticsActions.OnClick !in node.config &&
            node.config.getOrNull(SemanticsProperties.Text)?.any { it.text == id } == true
    }

    private fun click(label: String) {
        val target = nodes().firstOrNull { node ->
            SemanticsActions.OnClick in node.config &&
                (node.config.getOrNull(SemanticsProperties.ContentDescription)?.contains(label) == true ||
                    node.config.getOrNull(SemanticsProperties.Text)?.any { it.text == label } == true)
        } ?: error("Missing $label")
        assertTrue(target.config[SemanticsActions.OnClick].action!!.invoke())
        settle()
    }

    private fun edit(text: String) {
        val field = nodes().single { SemanticsActions.SetText in it.config }
        assertTrue(field.config[SemanticsActions.SetText].action!!.invoke(AnnotatedString(text)))
        settle()
    }

    private fun back() {
        controller.get().onBackPressedDispatcher.onBackPressed()
        settle()
    }

    @Test fun relatedNodesPreserveTheModuleAndReadingPositionAcrossFolds() {
        val tiles = nodes().filter { n ->
            n.config.getOrNull(SemanticsProperties.Text)?.any { it.text.contains(Regex("^\\d+/\\d+$")) } == true
        }
        assertEquals(listOf(4, 3), tiles.groupBy { it.boundsInRoot.top }.values.map { it.size })
        assertTrue(button("图谱").width > 0)
        click("图谱")
        assertTrue(button(graph.domains[1].name).center.x > 560f)
        click(graph.domains.first().name)
        resize(390)
        assertEquals(graph.domains.first().id, vm.mapFilter.value.selectedDomainId)
        resize(720)
        click(graph.modules.first { it.id == "F1" }.title)
        assertEquals(2, lists().size)
        click(graph.nodes.first { it.id == "F1.5" }.title)
        assertTrue(hasDetail("F1.5"))
        click(graph.nodes.first { it.id == "F1.4" }.title)
        assertTrue(hasDetail("F1.4"))
        resize(720, 500)
        assertEquals(2, lists().size)
        resize(720)
        assertTrue(lists().last().config[SemanticsActions.ScrollBy].action!!.invoke(0f, 48f))
        settle()
        val position = readingPosition()
        assertTrue(position > 0f)
        click("F3.5")
        assertTrue(hasDetail("F3.5"))
        assertEquals("F1", vm.mapFilter.value.selectedModuleId)
        assertEquals("F1.4", vm.focusedNodeId.value)
        resize(390)
        assertEquals(1, lists().size)
        assertTrue(hasDetail("F3.5"))
        back()
        assertTrue(hasDetail("F1.4"))
        assertEquals(position, readingPosition(), 0.01f)
        resize(840)
        assertEquals(2, lists().size)
        assertEquals(position, readingPosition(), 0.01f)
        val hinge = FoldingFeature(controller.get(), 390, 20,
            FoldingFeature.State.HALF_OPENED, FoldingFeature.Orientation.VERTICAL)
        windows.overrideWindowLayoutInfo(TestWindowLayoutInfo(listOf(hinge)))
        settle()
        assertTrue(lists().first().boundsInRoot.right <= 372f)
        assertTrue(lists().last().boundsInRoot.left >= 408f)
        assertTrue(button("设置").right <= 372f)
        val horizontal = FoldingFeature(controller.get(), 420, 0,
            FoldingFeature.State.HALF_OPENED, FoldingFeature.Orientation.HORIZONTAL)
        windows.overrideWindowLayoutInfo(TestWindowLayoutInfo(listOf(horizontal)))
        settle()
        assertEquals(1, lists().size)
        assertTrue(lists().single().boundsInRoot.bottom <= 412f)
        windows.overrideWindowLayoutInfo(TestWindowLayoutInfo())
        settle()
        back()
        click("返回领域")
    }

    @Test fun searchKeepsTheDirectoryAndOnlyOpensExplicitChoicesOnTheCover() {
        resize(840)
        click("图谱")
        click("搜索")
        assertTrue(lists().first().config[SemanticsActions.ScrollBy].action!!.invoke(0f, 180f))
        settle()
        val directoryPosition = lists().first().config[SemanticsProperties.VerticalScrollAxisRange].value()
        assertTrue(directoryPosition > 0f)
        click(graph.nodes.first { it.id == "F1.6" }.title)
        resize(390)
        assertTrue(hasDetail("F1.6"))
        resize(840)
        assertEquals(directoryPosition, lists().first().config[SemanticsProperties.VerticalScrollAxisRange].value(), 0.01f)
        edit("无匹配内容")
        assertTrue(hasText("没有匹配的节点"))
        edit("F1.4")
        resize(656, 640)
        keyboard(290)
        assertEquals(2, lists().size)
        assertTrue(lists().all { it.boundsInRoot.height > 0f && it.boundsInRoot.bottom <= 350f })
        keyboard(0)
        assertTrue(hasDetail("F1.4"))
        resize(390)
        assertEquals(1, lists().size)
        assertEquals("F1.4", vm.mapFilter.value.query)
        click("打开详情")
        resize(656)
        assertEquals(280f, lists().first().boundsInRoot.width, 1f)
        assertEquals(360f, lists().last().boundsInRoot.width, 1f)
        resize(655)
        assertEquals(1, lists().size)
        assertTrue(hasDetail("F1.4"))
        resize(720)
        assertEquals(2, lists().size)
        click("F3.5")
        assertEquals("F1.4", vm.mapFilter.value.query)
        assertEquals("F1.4", vm.focusedNodeId.value)
        back()
        assertTrue(hasDetail("F1.4"))
        click("启动 AI 博士口试校准")
        assertTrue(button("发送").height > 0)
    }

    @Test fun bundledEwNodesOpenWithTypesetTitlesAndBodyWithoutJavascript() {
        click("图谱")
        click("搜索")
        for (id in listOf("EW4.3", "EW4.4")) {
            edit(id)
            val title = graph.nodes.single { it.id == id }.title
            val deadline = System.nanoTime() + 5_000_000_000L
            while (true) {
                settle()
                val pages = controller.get().window.decorView.allViews.filterIsInstance<FormulaView>()
                    .filterNot { it.settings.javaScriptEnabled }
                    .mapNotNull { shadowOf(it).lastLoadDataWithBaseURL?.data }.toList()
                fun hasPage(style: String, phrase: String) = pages.any {
                    "data-style=\"$style\"" in it && phrase in it && "katex-html" in it && '$' !in it
                }
                val body = if (id == "EW4.3") "永久电偶极矩" else "缪子反常磁矩"
                val heading = title.substringBefore('（')
                if (hasPage("Body", body) && ('$' !in title ||
                    hasPage("ListTitle", heading) && hasPage("Heading", heading))) break
                check(System.nanoTime() < deadline) { "Missing pre-rendered content for $id" }
                Thread.sleep(10)
            }
            assertTrue(hasText(title))
            assertTrue(hasDetail(id))
        }
    }

    @Test fun examKeepsDraftPhotoAndSingleInFlightReply() {
        click("测试")
        edit("我的推导")
        click("相册选择草稿图片")
        val activity = shadowOf(controller.get())
        val pick = activity.nextStartedActivityForResult
        val photo = File(controller.get().cacheDir, "draft.png")
        photo.outputStream().use {
            Bitmap.createBitmap(32, 32, Bitmap.Config.ARGB_8888).compress(Bitmap.CompressFormat.PNG, 100, it)
        }
        activity.receiveResult(pick.intent, Activity.RESULT_OK, Intent().setData(Uri.fromFile(photo)))
        settle()
        checkDraft()

        val resume = CompletableDeferred<Unit>()
        var requests = 0
        val saved = mutableListOf<String>()
        assertTrue(vm.exam("F1.4").start("local", null, flow {
            requests++
            emit(AiStreamEvent.Delta("推导中"))
            resume.await()
            emit(AiStreamEvent.Delta("，完成"))
            emit(AiStreamEvent.Completed)
        }) { saved.add(it) })
        settle()
        resize(390)
        checkDraft()
        assertTrue(hasText("推导中"))
        keyboard(320)
        assertTrue(button("移除图片").bottom <= 520f)
        keyboard(0)
        RuntimeEnvironment.setFontScale(1.5f)
        resize(320, 568)
        keyboard(290)
        assertTrue("Stop button clipped: ${button("停止")}", button("停止").height >= 40f)
        assertTrue(button("停止").bottom <= 278f)
        assertTrue(lists().single().boundsInRoot.height >= 40f)
        keyboard(0)
        RuntimeEnvironment.setFontScale(originalScale)
        resize(960)
        checkDraft()
        assertTrue(hasText("推导中"))
        resume.complete(Unit)
        settle()
        assertEquals(listOf("推导中，完成"), saved)
        assertEquals(1, requests)
        assertEquals(720f, lists().single().boundsInRoot.width, 1f)
        back()
    }

    @Test fun usageReportFollowsPeriodAndKeepsHistoricalCostAfterRateChanges() {
        val sample = ApiUsageEntity(startedAt = 1L, provider = "OpenAI", model = "gpt-6-luna",
            probe = false, status = CallStatus.SUCCESS, tokens = TokenUsage(700, 60), estimateNanoUsd = 100_000)
        runBlocking { vm.usage.record(sample) }
        fun awaitText(text: String) {
            val deadline = System.nanoTime() + 5_000_000_000
            while (!hasText(text)) {
                check(System.nanoTime() < deadline) { "Missing $text" }
                Thread.sleep(10)
                settle()
            }
        }
        click("设置")
        click("API 用量与费用")
        click("今天")
        awaitText("这段时间还没有请求")
        click("全部")
        awaitText("$0.0001")
        resize(390)
        awaitText("$0.0001")
        click("设置单价")
        assertTrue(lists().last().config[SemanticsActions.ScrollBy].action!!.invoke(0f, 520f))
        settle()
        val field = nodes().first { SemanticsActions.SetText in it.config }
        assertTrue(field.config[SemanticsActions.SetText].action!!.invoke(AnnotatedString("3.5")))
        settle()
        click("保存单价")
        assertEquals(3500L, vm.providers.current.active.customRate?.input)
        assertTrue(lists().last().config[SemanticsActions.ScrollBy].action!!.invoke(0f, -800f))
        settle()
        assertTrue(hasText("$0.0001"))
        click("恢复默认")
        assertNull(vm.providers.current.active.customRate)
        back()
        assertTrue(hasText("口试模型"))
    }

    @Test fun settingsRememberTheSectionAndOfferOnlySupportedEfforts() {
        resize(960)
        click("设置")
        assertEquals(2, lists().size)
        assertEquals(360f, lists().first().boundsInRoot.width, 1f)
        assertEquals(584f, lists().last().boundsInRoot.width, 1f)
        click("口试模型")
        click("高")
        assertEquals(ReasoningEffort.HIGH, vm.providers.current.active.reasoningEffort)
        val settingsFold = FoldingFeature(controller.get(), 430, 24,
            FoldingFeature.State.HALF_OPENED, FoldingFeature.Orientation.VERTICAL)
        windows.overrideWindowLayoutInfo(TestWindowLayoutInfo(listOf(settingsFold)))
        settle()
        assertTrue(lists().last().boundsInRoot.left >= 450f)
        click("连接详情")
        click("删除配置")
        val dialog = ShadowDialog.getLatestDialog().window!!.decorView.allViews
            .filterIsInstance<ViewRootForTest>().single()
        dialog.measureAndLayoutForTest()
        val dialogTexts = dialog.semanticsOwner.getAllSemanticsNodes(mergingEnabled = true)
            .filter { SemanticsProperties.Text in it.config }
        val dialogLeft = (root().view.width - dialog.view.width) / 2f
        assertTrue("Dialog crossed hinge: left=$dialogLeft bounds=${dialogTexts.map { it.boundsInRoot }}",
            dialogTexts.all { !it.boundsInRoot.isEmpty && dialogLeft + it.boundsInRoot.left >= 450f })
        val cancel = dialogTexts.single { it.config[SemanticsProperties.Text].any { label -> label.text == "取消" } }
        assertTrue(cancel.config[SemanticsActions.OnClick].action!!.invoke())
        settle()
        windows.overrideWindowLayoutInfo(TestWindowLayoutInfo())
        settle()
        click("连接详情")
        click("显示密钥")
        assertTrue(button("隐藏密钥").width > 0)
        resize(390)
        assertTrue(button("显示密钥").width > 0)
        assertTrue(hasText("推理强度"))
        back()
        assertTrue(hasText("应用更新"))
        click("深色")
        assertEquals(ThemeMode.NOTHING_DARK, vm.themeMode.value)
        resize(720)
        click("数据与同步")
        click("应用更新")
        assertTrue(hasText("检查更新"))
        assertFalse(hasText("立即下载"))
        click("查看发布页")
        val page = shadowOf(controller.get()).nextStartedActivity
        assertEquals(Intent.ACTION_VIEW, page.action)
        assertEquals("https://github.com/nicholashyang/physics-knowledge-map/releases/latest", page.dataString)
        assertNull(page.type)
        resize(320, 568)
        back()
        RuntimeEnvironment.setFontScale(1.5f)
        resize(320, 568)
        click("口试模型")
        resize(656, 620)
        click("Gemini")
        assertTrue(hasText("超高"))
        assertFalse(hasText("关闭"))
        click("gemini-4-carbon")
        assertFalse(hasText("超高"))
        click("Claude")
        assertTrue(hasText("最大"))
        click("兼容")
        assertTrue(hasText("关闭"))
        assertFalse(hasText("中"))
        click("OpenAI")
        assertTrue(hasText("最大"))
        click("gpt-5.4-mini")
        assertFalse(hasText("最大"))
        click("低")
        click("gpt-6-luna")
        assertEquals(ReasoningEffort.HIGH, vm.providers.current.active.reasoningEffort)
        click("默认")
        assertNull(vm.providers.current.active.reasoningEffort)
    }
}
