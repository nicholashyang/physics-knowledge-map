package com.physicsmap.app.ui.components

import android.annotation.SuppressLint
import android.content.Context
import android.view.MotionEvent
import android.webkit.WebView
import android.webkit.WebViewClient
import org.json.JSONObject

internal open class FormulaView(context: Context, protected val nodeStyle: NodeTextStyle?) : WebView(context) {
    constructor(context: Context) : this(context, null)

    init {
        setBackgroundColor(android.graphics.Color.TRANSPARENT)
        settings.apply {
            allowFileAccess = false
            allowContentAccess = false
            blockNetworkLoads = true
            setSupportZoom(false)
        }
        isVerticalScrollBarEnabled = false
        isHorizontalScrollBarEnabled = false
        if (nodeStyle?.inClickableRow == true) {
            isFocusable = false
            importantForAccessibility = IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS
        }
    }

    // Let the Compose row handle taps on its title as well as on the surrounding area.
    override fun dispatchTouchEvent(event: MotionEvent): Boolean =
        nodeStyle?.inClickableRow != true && super.dispatchTouchEvent(event)
}

/** Keep KaTeX loaded while a reply streams in. Only the latest text needs typesetting. */
@SuppressLint("SetJavaScriptEnabled")
internal class MathWebView(context: Context, nodeStyle: NodeTextStyle?) : FormulaView(context, nodeStyle) {
    constructor(context: Context) : this(context, null)

    private data class Message(val text: String, val dark: Boolean, val size: Int)

    private var latest: Message? = null
    private var ready = false
    private var scheduled = false
    private val render = Runnable {
        scheduled = false
        val (text, dark, size) = latest ?: return@Runnable
        val style = nodeStyle?.name ?: "Body"
        evaluateJavascript("renderMessage(${JSONObject.quote(text)}, $dark, $size, \"$style\")", null)
    }

    init {
        settings.javaScriptEnabled = true
        webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView, url: String) {
                ready = true
                render.run()
            }
        }
        loadUrl("file:///android_asset/katex/math.html")
    }

    fun showMessage(text: String, dark: Boolean, size: Int) {
        val message = Message(text, dark, size)
        if (latest == message) return
        latest = message
        if (ready && !scheduled) {
            scheduled = true
            postDelayed(render, 100L)
        }
    }

    override fun destroy() {
        removeCallbacks(render)
        latest = null
        super.destroy()
    }
}
