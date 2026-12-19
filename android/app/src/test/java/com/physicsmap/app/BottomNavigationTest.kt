package com.physicsmap.app

import android.graphics.Insets
import android.os.Looper
import android.view.WindowInsets
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.platform.ViewRootForTest
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getAllSemanticsNodes
import androidx.compose.ui.semantics.getOrNull
import androidx.core.view.allViews
import androidx.lifecycle.ViewModelProvider
import com.physicsmap.app.update.PhysicsMapApplication
import com.physicsmap.app.viewmodel.AppViewModel
import java.time.Duration
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@OptIn(ExperimentalComposeUiApi::class)
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w320dp-h568dp-mdpi")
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

            settle()
            applyInsets()
            assertTrue(menu().bottom <= decor.height - bottomInset)
            assertAbove(list(), menu())

            click("图谱")
            assertAbove(preview(), menu())
            click("列表模式")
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
}
