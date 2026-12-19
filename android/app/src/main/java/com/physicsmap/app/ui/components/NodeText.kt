package com.physicsmap.app.ui.components

import android.content.res.AssetManager
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.text
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.physicsmap.app.data.model.PhysicsNode
import com.physicsmap.app.ui.theme.LocalHardwareColors
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json

internal enum class NodeTextStyle(val inClickableRow: Boolean = false) {
    Body, Heading, ListTitle(true), Preview(true), Reference,
}

private val bundledId = Regex("""[A-Z]+\d+\.\d+""")

private fun AssetManager.readNodeMath(id: String): Map<String, String> = try {
    open("node_math/$id.json").bufferedReader().use { Json.decodeFromString(it.readText()) }
} catch (_: IOException) {
    emptyMap()
} catch (_: SerializationException) {
    emptyMap()
}

// Load just the visible node. Synced nodes may have new IDs or different text under an old ID.
@Composable
internal fun rememberNodeMath(id: String): Map<String, String>? {
    if (!bundledId.matches(id)) return emptyMap()
    val assets = LocalContext.current.assets
    return key(id) {
        val math by produceState<Map<String, String>?>(null) {
            value = withContext(Dispatchers.IO) { assets.readNodeMath(id) }
        }
        math
    }
}

@Composable
internal fun NodeListTitle(node: PhysicsNode, preview: Boolean = false) {
    val math = if ('$' in node.title) rememberNodeMath(node.id) else emptyMap()
    NodeText(node.title, math, role = if (preview) NodeTextStyle.Preview else NodeTextStyle.ListTitle)
}

@Composable
internal fun NodeText(
    content: String,
    math: Map<String, String>?,
    modifier: Modifier = Modifier,
    role: NodeTextStyle = NodeTextStyle.Body,
) {
    val hw = LocalHardwareColors.current
    val style = when (role) {
        NodeTextStyle.Body -> MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp)
        NodeTextStyle.Heading -> MaterialTheme.typography.headlineMedium
        NodeTextStyle.ListTitle, NodeTextStyle.Preview -> MaterialTheme.typography.titleSmall
        NodeTextStyle.Reference -> MaterialTheme.typography.bodySmall
    }
    if ('$' !in content && '\\' !in content && '`' !in content && "**" !in content) {
        Text(
            text = if (role == NodeTextStyle.Reference) content.replace("*", "") else content,
            style = style,
            color = hw.inkPrimary,
            maxLines = if (role == NodeTextStyle.Preview) 1 else Int.MAX_VALUE,
            overflow = TextOverflow.Ellipsis,
            modifier = modifier,
        )
        return
    }

    val minHeight = with(LocalDensity.current) { style.lineHeight.toDp() }
    val label = if (role.inClickableRow) {
        Modifier.clearAndSetSemantics { text = AnnotatedString(content) }
    } else Modifier
    Box(modifier.fillMaxWidth().heightIn(min = minHeight).then(label)) {
        if (math == null) return@Box
        val size = style.fontSize.value.toInt()
        // Only HTML from the APK is trusted. Changed or new text goes through the live text renderer.
        val html = math[content]
        if (html == null) {
            LatexMathView(content = content, textSizeSp = size, nodeStyle = role)
        } else {
            key(html, hw.isDarkChassis, role, size) {
                AndroidView(
                    modifier = Modifier.fillMaxWidth(),
                    factory = { context ->
                        FormulaView(context, role).apply {
                            loadDataWithBaseURL(
                                "file:///android_asset/katex/",
                                nodePage(html, role, size, hw.isDarkChassis),
                                "text/html", "UTF-8", null,
                            )
                        }
                    },
                    onRelease = { it.destroy() },
                )
            }
        }
    }
}

private fun nodePage(html: String, role: NodeTextStyle, size: Int, dark: Boolean) = """
    <!doctype html>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="katex.min.css">
    <link rel="stylesheet" href="math.css">
    <body class="${if (dark) "dark" else ""}" data-style="$role" style="font-size:${size}px"><div id="message">$html</div></body>
""".trimIndent()
