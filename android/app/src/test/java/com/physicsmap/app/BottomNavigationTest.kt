package com.physicsmap.app

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Insets
import android.os.Looper
import android.os.SystemClock
import android.view.InputDevice
import android.view.MotionEvent
import android.view.WindowInsets
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.ViewRootForTest
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getAllSemanticsNodes
import androidx.compose.ui.semantics.getOrNull
import androidx.core.view.allViews
import androidx.lifecycle.ViewModelProvider
import com.physicsmap.app.data.model.ThemeMode
import com.physicsmap.app.ui.theme.DarkHardwareColors
import com.physicsmap.app.ui.theme.HardwareColors
import com.physicsmap.app.ui.theme.LightHardwareColors
import com.physicsmap.app.update.PhysicsMapApplication
import com.physicsmap.app.viewmodel.AppViewModel
import java.time.Duration
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import org.robolectric.shadows.ShadowChoreographer

@OptIn(ExperimentalComposeUiApi::class)
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w320dp-h568dp-notnight-mdpi")
class BottomNavigationTest {
    @Test fun bottomControlsLeaveRoomForContentOnSmallScreens() {
        val bottomInset = 48
        val imeHeight = 290
        val originalScale = RuntimeEnvironment.getFontScale()
        RuntimeEnvironment.setFontScale(1.5f)
        (RuntimeEnvironment.getApplication() as PhysicsMapApplication).updates.setAutomatic(false)
        val controller = Robolectric.buildActivity(MainActivity::class.java).setup()
        try {
            val activity = controller.get()
            val vm = ViewModelProvider(activity)[AppViewModel::class.java]
            runBlocking { withTimeout(5000) { vm.graph.first { it.nodes.isNotEmpty() } } }
            val decor = activity.window.decorView
            val root = decor.allViews.filterIsInstance<ViewRootForTest>().single()

            fun settle() {
                // Advance the navigation transition and lay out the new destination.
                repeat(2) {
                    shadowOf(Looper.getMainLooper()).idleFor(Duration.ofMillis(300))
                    root.measureAndLayoutForTest()
                }
            }
            fun applyInsets(ime: Int = 0) {
                decor.dispatchApplyWindowInsets(WindowInsets.Builder()
                    .setInsets(WindowInsets.Type.statusBars(), Insets.of(0, 24, 0, 0))
                    .setInsets(WindowInsets.Type.navigationBars(), Insets.of(0, 0, 0, bottomInset))
                    .setInsets(WindowInsets.Type.ime(), Insets.of(0, 0, 0, ime))
                    .setVisible(WindowInsets.Type.ime(), ime > 0)
                    .build())
                settle()
            }
            fun nodes() = root.semanticsOwner.getAllSemanticsNodes(mergingEnabled = true)
            fun button(label: String) = nodes().first {
                it.config.getOrNull(SemanticsProperties.ContentDescription)?.contains(label) == true &&
                    SemanticsActions.OnClick in it.config
            }
            fun click(label: String) {
                assertTrue(button(label).config[SemanticsActions.OnClick].action!!.invoke())
                settle()
            }
            fun list() = nodes().single { SemanticsActions.ScrollToIndex in it.config }.boundsInRoot
            fun menu() = button("图谱").parent!!.boundsInRoot
            fun preview() = button("打开详情").boundsInRoot
            fun assertAbove(content: Rect, bar: Rect) {
                assertTrue("Expected $content above $bar", !content.isEmpty && !bar.isEmpty && content.bottom <= bar.top)
            }
            fun frame() = Bitmap.createBitmap(root.view.width, root.view.height, Bitmap.Config.ARGB_8888).also {
                root.view.draw(Canvas(it))
            }
            fun checkMapTheme(mode: ThemeMode, expected: HardwareColors) {
                val before = vm.mapFilter.value
                vm.setThemeMode(mode)
                settle()
                assertEquals(before, vm.mapFilter.value)
                // Check the board itself, independently of the header and bottom bar.
                val bitmap = frame()
                val height = bitmap.height / 3
                val pixels = IntArray(bitmap.width * height)
                bitmap.getPixels(pixels, 0, bitmap.width, 0, height, bitmap.width, height)
                for (color in listOf(expected.chassisBackground, expected.moduleSurface, expected.inkPrimary)) {
                    assertTrue("Missing $color in $mode for $before", color.toArgb() in pixels)
                }
                if (!before.isListMode) {
                    assertTrue(expected.circuitTrace.toArgb() in pixels)
                    assertTrue(expected.signalRed.toArgb() in pixels)
                }
                val bar = menu()
                assertEquals(expected.chassisBackground.toArgb(), bitmap.getPixel(0, bar.center.y.toInt()))
                val barPixels = IntArray(bitmap.width * bar.height.toInt())
                bitmap.getPixels(barPixels, 0, bitmap.width, 0, bar.top.toInt(), bitmap.width, bar.height.toInt())
                assertTrue(expected.inkPrimary.toArgb() in barPixels)
            }

            settle()
            applyInsets()
            assertEquals("PKM", activity.getString(R.string.app_name))
            assertTrue(button("测试 ${vm.focusedNodeId.value}").boundsInRoot.width > 0)
            assertTrue(menu().bottom <= decor.height - bottomInset)
            assertAbove(list(), menu())

            click("图谱")
            checkMapTheme(ThemeMode.NOTHING_DARK, DarkHardwareColors)
            checkMapTheme(ThemeMode.LIGHT_CHASSIS, LightHardwareColors)
            val graph = vm.graph.value
            val first = graph.domains.first()
            val module = graph.modules.first { it.id == first.moduleIds.first() }
            for (item in graph.domains) assertAbove(button(item.name).boundsInRoot, menu())
            assertTrue(nodes().none { it.config.getOrNull(SemanticsProperties.Text)?.isNotEmpty() == true })
            val center = Offset(root.view.width / 2f, menu().top / 2f)

            // Control each frame so a reverse swipe really interrupts the running pulse.
            val wasPaused = ShadowChoreographer.isPaused()
            val delay = ShadowChoreographer.getFrameDelay()
            try {
                ShadowChoreographer.setPaused(true)
                ShadowChoreographer.setFrameDelay(Duration.ofMillis(20))
                fun advance(frames: Int) = repeat(frames) {
                    shadowOf(Looper.getMainLooper()).idleFor(Duration.ofMillis(20))
                    root.measureAndLayoutForTest()
                }
                val titles = graph.modules.filter { it.id in first.moduleIds }.map { it.title }.toSet()
                fun visibleModules() = nodes().count { node ->
                    node.config.getOrNull(SemanticsProperties.ContentDescription)?.any { it in titles } == true
                }
                val top = button(first.name).boundsInRoot.center
                val bottom = button(graph.domains[3].name).boundsInRoot.center
                val origin = Offset(center.x, (top.y + bottom.y) / 2f)
                val stroke = top - origin
                val initial = frame()
                val finger = Touch(root, origin)
                fun scrub(fraction: Float) {
                    finger.move(origin + stroke * fraction)
                    advance(3)
                }
                scrub(0.22f)
                val wire = frame()
                assertTrue(!initial.sameAs(wire))
                advance(65)
                assertTrue("The wire moved during a hold", wire.sameAs(frame()))
                scrub(0.76f)
                val partial = frame()
                assertTrue(visibleModules() in 1 until first.moduleIds.size)
                assertTrue(nodes().any { it.config.getOrNull(SemanticsProperties.Text)?.firstOrNull()?.text == "测试" })
                advance(65)
                assertTrue("The modules moved during a hold", partial.sameAs(frame()))
                scrub(1.03f)
                assertEquals(first.moduleIds.size, visibleModules())
                assertNull(vm.mapFilter.value.selectedDomainId)
                scrub(0.76f)
                assertTrue("A module changed on the return path", partial.sameAs(frame()))
                scrub(0.22f)
                assertTrue("The wire failed to retrace its path", wire.sameAs(frame()))
                scrub(0f)
                finger.up()
                advance(25)
                assertTrue(initial.sameAs(frame()))
                assertNull(vm.mapFilter.value.selectedDomainId)

                val interrupted = Touch(root, origin)
                interrupted.move(origin + stroke * 0.8f)
                advance(3)
                interrupted.cancel()
                advance(30)
                assertTrue(initial.sameAs(frame()))
                gesture(root, center, Offset(0f, -28f))
                advance(25)
                assertNull(vm.mapFilter.value.selectedDomainId)
                assertTrue(button(first.name).config[SemanticsActions.OnClick].action!!.invoke())
                advance(8)
                assertEquals(0, visibleModules())
                assertNull(vm.mapFilter.value.selectedDomainId)
                val hold = Touch(root, origin)
                advance(2)
                val paused = frame()
                advance(65)
                assertTrue("Pressing the moving map should pause it", paused.sameAs(frame()))
                hold.up()
                advance(12)
                assertEquals(first.id, vm.mapFilter.value.selectedDomainId)
                assertTrue(visibleModules() in 1 until first.moduleIds.size)
                gesture(root, center, Offset(0f, 86f))
                advance(30)
                assertNull(vm.mapFilter.value.selectedDomainId)

                gesture(root, button(first.name).boundsInRoot.center)
                advance(55)
                assertEquals(first.id, vm.mapFilter.value.selectedDomainId)
                assertEquals(first.moduleIds.size, visibleModules())
                val reverse = Touch(root, origin)
                reverse.move(origin - stroke * 0.24f)
                advance(3)
                val folding = frame()
                assertTrue(visibleModules() in 1 until first.moduleIds.size)
                advance(65)
                assertTrue(folding.sameAs(frame()))
                reverse.move(origin - stroke * 0.8f)
                advance(3)
                assertEquals(0, visibleModules())
                assertTrue(nodes().none { it.config.getOrNull(SemanticsProperties.Text)?.isNotEmpty() == true })
                reverse.move(origin - stroke * 0.24f)
                advance(3)
                assertTrue(folding.sameAs(frame()))
                reverse.move(origin - stroke)
                reverse.up()
                advance(50)
                assertNull(vm.mapFilter.value.selectedDomainId)
                assertEquals(0, visibleModules())
                for (item in graph.domains) assertAbove(button(item.name).boundsInRoot, menu())
            } finally {
                ShadowChoreographer.setFrameDelay(delay)
                ShadowChoreographer.setPaused(wasPaused)
            }

            gesture(root, center, Offset(0f, -86f))
            settle()
            assertEquals(first.id, vm.mapFilter.value.selectedDomainId)
            assertNull(vm.mapFilter.value.selectedModuleId)
            checkMapTheme(ThemeMode.NOTHING_DARK, DarkHardwareColors)
            checkMapTheme(ThemeMode.SYSTEM, LightHardwareColors)
            val firstButton = button(module.title)
            gesture(root, firstButton.boundsInRoot.center)
            settle()
            assertEquals(module.id, vm.mapFilter.value.selectedModuleId)
            assertTrue(vm.mapFilter.value.isListMode)
            checkMapTheme(ThemeMode.LIGHT_CHASSIS, LightHardwareColors)
            assertAbove(list(), menu())
            val members = graph.nodes.filter { it.moduleId == module.id }
            val row = nodes().first { node ->
                node.config.getOrNull(SemanticsProperties.Text)?.any { it.text == members.first().title } == true
            }
            assertTrue(row.config[SemanticsActions.OnClick].action!!.invoke())
            settle()
            assertEquals(members.first().id, vm.focusedNodeId.value)
            click("返回")
            assertAbove(list(), menu())
            activity.onBackPressedDispatcher.onBackPressed()
            settle()
            assertTrue(button(module.title).boundsInRoot.width > 0)
            gesture(root, center, Offset(0f, 86f))
            settle()
            assertNull(vm.mapFilter.value.selectedDomainId)

            for (item in graph.domains.drop(1)) {
                val origin = Offset(center.x, (button("搜索").boundsInRoot.bottom + menu().top) / 2)
                val toIcon = button(item.name).boundsInRoot.center - origin
                val swipe = toIcon * (90f / toIcon.getDistance())
                gesture(root, origin, swipe)
                settle()
                assertEquals(item.id, vm.mapFilter.value.selectedDomainId)
                gesture(root, origin, -swipe)
                settle()
                assertNull(vm.mapFilter.value.selectedDomainId)
            }
            click(first.name)
            click("返回领域")
            assertNull(vm.mapFilter.value.selectedDomainId)
            click(first.name)
            activity.onBackPressedDispatcher.onBackPressed()
            settle()
            assertNull(vm.mapFilter.value.selectedDomainId)
            click("列表模式")
            checkMapTheme(ThemeMode.NOTHING_DARK, DarkHardwareColors)
            checkMapTheme(ThemeMode.LIGHT_CHASSIS, LightHardwareColors)
            assertAbove(list(), preview())
            assertAbove(preview(), menu())

            applyInsets(ime = imeHeight)
            assertAbove(list(), preview())
            assertTrue(preview().bottom <= decor.height - imeHeight)
            applyInsets()
            assertAbove(preview(), menu())

            click("设置")
            assertAbove(list(), menu())

            click("图谱")
            click("打开详情")
            val startExam = nodes().first { node ->
                node.config.getOrNull(SemanticsProperties.Text)?.any { it.text.contains("启动 AI") } == true
            }
            assertAbove(list(), startExam.boundsInRoot)
            assertTrue(startExam.boundsInRoot.bottom <= decor.height - bottomInset)

            assertTrue(startExam.config[SemanticsActions.OnClick].action!!.invoke())
            settle()
            applyInsets(ime = imeHeight)
            val send = button("发送").boundsInRoot
            assertTrue("Send button clipped to $send", send.height >= 40f && send.bottom <= decor.height - imeHeight)
        } finally {
            controller.pause().stop().destroy()
            RuntimeEnvironment.setFontScale(originalScale)
        }
    }

    private class Touch(private val root: ViewRootForTest, private var at: Offset) {
        private val start = SystemClock.uptimeMillis()

        init { send(MotionEvent.ACTION_DOWN) }

        fun move(to: Offset) {
            at = to
            send(MotionEvent.ACTION_MOVE)
        }

        fun up() = send(MotionEvent.ACTION_UP)
        fun cancel() = send(MotionEvent.ACTION_CANCEL)

        private fun send(action: Int) {
            val event = MotionEvent.obtain(start, SystemClock.uptimeMillis(), action, at.x, at.y, 0)
            event.source = InputDevice.SOURCE_TOUCHSCREEN
            root.view.dispatchTouchEvent(event)
            event.recycle()
        }
    }

    private fun gesture(root: ViewRootForTest, from: Offset, drag: Offset = Offset.Zero) {
        val main = shadowOf(Looper.getMainLooper())
        val finger = Touch(root, from)
        if (drag != Offset.Zero) {
            for (i in 1..4) {
                main.idleFor(Duration.ofMillis(45))
                finger.move(from + drag * (i / 4f))
            }
        }
        main.idleFor(Duration.ofMillis(80))
        finger.up()
    }
}
