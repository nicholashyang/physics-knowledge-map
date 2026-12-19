package com.physicsmap.app

import android.app.Activity
import android.os.Looper
import com.physicsmap.app.ui.components.MathWebView
import java.time.Duration
import org.json.JSONArray
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class MathWebViewTest {
    @Test fun keepsMultilineMathIntactAcrossPageLoadAndStreamingUpdates() {
        val controller = Robolectric.buildActivity(Activity::class.java).setup()
        val view = MathWebView(controller.get())
        controller.get().setContentView(view)
        val browser = shadowOf(view)
        fun arguments(): JSONArray {
            val script = browser.lastEvaluatedJavascript
            return JSONArray("[" + script.removePrefix("renderMessage(").removeSuffix(")") + "]")
        }

        try {
            val start = "推导 \"A\" 与 \\(B\\)：\n$$\n\\begin{aligned}\nx &= 1 \\\\\n"
            view.showMessage("推导", false, 14)
            view.showMessage(start, false, 14)
            assertNull(browser.lastEvaluatedJavascript)
            view.webViewClient.onPageFinished(view, browser.lastLoadedUrl)
            assertEquals(start, arguments().getString(0))

            val complete = start + "y &= 2\n\\end{aligned}\n$$\n</script>"
            view.showMessage(start + "y", false, 14)
            view.showMessage(complete, true, 12)
            assertEquals(start, arguments().getString(0))
            shadowOf(Looper.getMainLooper()).idleFor(Duration.ofMillis(150))
            val update = arguments()
            assertEquals(complete, update.getString(0))
            assertEquals(true, update.getBoolean(1))
            assertEquals(12, update.getInt(2))
        } finally {
            controller.pause().stop().destroy()
            view.destroy()
        }
    }
}
