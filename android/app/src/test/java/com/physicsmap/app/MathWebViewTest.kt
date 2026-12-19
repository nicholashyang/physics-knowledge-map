package com.physicsmap.app

import android.app.Activity
import android.os.Looper
import com.physicsmap.app.data.repository.GraphParser
import com.physicsmap.app.ui.components.MathWebView
import java.time.Duration
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class MathWebViewTest {
    @Test fun everyBundledFormulaHasTypesetMarkupIncludingTitlesAndReferences() {
        val assets = RuntimeEnvironment.getApplication().assets
        fun read(path: String) = assets.open(path).bufferedReader().use { it.readText() }
        val graph = GraphParser.parse(read("knowledge_graph.json"))
        val formula = Regex("""(\$\$?)(.+?)\1""")
        val rendered = Regex("""<span class="katex">""")
        for (node in graph.nodes) {
            val pages = JSONObject(read("node_math/${node.id}.json"))
            val fields = listOf(node.title) + node.coreTopics + node.checkpoints.run { listOf(l2, l3, l4) } +
                node.falseKnownTraps + node.references
            var count = 0
            for (text in fields.filter { '$' in it }) {
                val html = pages.getString(text)
                val expected = formula.findAll(text).count()
                assertEquals("${node.id} $text", expected, rendered.findAll(html).count())
                assertFalse(node.id, "katex-error" in html || '$' in html)
                count += expected
            }
            assertEquals(node.id, formula.findAll(node.rawMarkdown).count(), count)
            if (node.id == "EW4.7") {
                val reference = node.references.first { "K^{(*)}" in it }
                assertTrue("K^{(*)}" in pages.getString(reference))
            }
        }
    }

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
