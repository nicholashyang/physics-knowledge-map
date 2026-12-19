package com.physicsmap.app.ui.components

import android.annotation.SuppressLint
import android.content.Context
import android.webkit.WebView
import android.webkit.WebViewClient
import org.json.JSONObject

/** Keep KaTeX loaded while a reply streams in. Only the latest text needs typesetting. */
@SuppressLint("SetJavaScriptEnabled")
internal class MathWebView(context: Context) : WebView(context) {
    private data class Message(val text: String, val dark: Boolean, val size: Int)

    private var latest: Message? = null
    private var ready = false
    private var scheduled = false
    private val render = Runnable {
        scheduled = false
        val (text, dark, size) = latest ?: return@Runnable
        evaluateJavascript("renderMessage(${JSONObject.quote(text)}, $dark, $size)", null)
    }

    init {
        setBackgroundColor(android.graphics.Color.TRANSPARENT)
        settings.apply {
            javaScriptEnabled = true
            allowFileAccess = false
            allowContentAccess = false
            blockNetworkLoads = true
            setSupportZoom(false)
        }
        isVerticalScrollBarEnabled = false
        isHorizontalScrollBarEnabled = false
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
