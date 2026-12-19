package com.physicsmap.app.ui.components

import android.annotation.SuppressLint
import android.webkit.WebSettings
import android.webkit.WebView
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.physicsmap.app.data.model.MasteryLevel
import com.physicsmap.app.ui.theme.LocalHardwareColors
import com.physicsmap.app.ui.theme.OledArcDim
import com.physicsmap.app.ui.theme.OledSignalRed
import com.physicsmap.app.ui.theme.OledTextPrimary
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Recessed pitch-black OLED display bay inset into the matte hardware chassis.
 */
@Composable
fun OledBay(
    modifier: Modifier = Modifier,
    showDotGrid: Boolean = true,
    cornerRadius: Dp = 12.dp,
    content: @Composable BoxScope.() -> Unit,
) {
    val hw = LocalHardwareColors.current
    val shape = RoundedCornerShape(cornerRadius)
    Box(
        modifier = modifier
            .clip(shape)
            .background(hw.oledSurface)
            .border(BorderStroke(1.dp, hw.oledBorder), shape)
            .drawBehind {
                if (showDotGrid) {
                    val step = 14.dp.toPx()
                    var y = step / 2f
                    while (y < size.height) {
                        var x = step / 2f
                        while (x < size.width) {
                            drawCircle(
                                color = hw.oledGridDot,
                                radius = 0.9.dp.toPx(),
                                center = Offset(x, y),
                            )
                            x += step
                        }
                        y += step
                    }
                }
            },
        content = content,
    )
}

/**
 * Flat machined hardware panel with 1px hairline groove and zero soft drop shadows.
 */
@Composable
fun HardwareCard(
    modifier: Modifier = Modifier,
    containerColor: Color? = null,
    borderColor: Color? = null,
    cornerRadius: Dp = 8.dp,
    content: @Composable () -> Unit,
) {
    val hw = LocalHardwareColors.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(cornerRadius),
        color = containerColor ?: hw.moduleSurface,
        border = BorderStroke(1.dp, borderColor ?: hw.hairline),
        shadowElevation = 0.dp,
        tonalElevation = 0.dp,
        content = content,
    )
}

@Composable
fun LedDot(
    active: Boolean,
    modifier: Modifier = Modifier,
    size: Dp = 7.dp,
    activeColor: Color? = null,
    inactiveColor: Color? = null,
) {
    val hw = LocalHardwareColors.current
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(
                if (active) (activeColor ?: hw.signalRed)
                else (inactiveColor ?: hw.hairline)
            )
    )
}

/**
 * Discrete segmented LED dot/bar gauge (replaces smooth consumer progress bars).
 */
@Composable
fun SegmentedLedMeter(
    filledSegments: Int,
    totalSegments: Int = 12,
    modifier: Modifier = Modifier,
    activeColor: Color? = null,
    inactiveColor: Color? = null,
    barHeight: Dp = 6.dp,
    gap: Dp = 3.dp,
) {
    val hw = LocalHardwareColors.current
    val on = activeColor ?: hw.inkPrimary
    val off = inactiveColor ?: hw.hairline.copy(alpha = 0.55f)
    Canvas(modifier = modifier.height(barHeight)) {
        val count = totalSegments.coerceAtLeast(1)
        val gapPx = gap.toPx()
        val segW = (size.width - gapPx * (count - 1)).coerceAtLeast(1f) / count
        val r = CornerRadius(2.dp.toPx(), 2.dp.toPx())
        for (i in 0 until count) {
            drawRoundRect(
                color = if (i < filledSegments) on else off,
                topLeft = Offset(i * (segW + gapPx), 0f),
                size = Size(segW, size.height),
                cornerRadius = r,
            )
        }
    }
}

/**
 * 5-dot LED mastery indicator for compact list rows and inspect capsules.
 */
@Composable
fun MasteryDotStrip(
    level: MasteryLevel,
    modifier: Modifier = Modifier,
    onOled: Boolean = false,
) {
    val hw = LocalHardwareColors.current
    val lit = when (level) {
        MasteryLevel.UNTESTED -> 0
        MasteryLevel.L0 -> 0
        MasteryLevel.L1 -> 1
        MasteryLevel.L2 -> 2
        MasteryLevel.L3 -> 3
        MasteryLevel.L4 -> 4
    }
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        for (i in 0 until 4) {
            val active = i < lit
            val activeColor = if (level == MasteryLevel.L1) {
                if (onOled) OledSignalRed else hw.signalRed
            } else {
                if (onOled) OledTextPrimary else hw.inkPrimary
            }
            val offColor = if (onOled) OledArcDim else hw.hairline
            LedDot(
                active = active,
                size = 6.dp,
                activeColor = activeColor,
                inactiveColor = offColor,
            )
        }
    }
}

/**
 * 4-quadrant circular Level Ring encoding mastery visually:
 * - 待测: faint dashed circle
 * - L0: hollow dotted dim ring
 * - L1: 1/4 Signal Red arc
 * - L2: 2/4 luminous arc
 * - L3: 3/4 luminous arc
 * - L4: full 360° closed bright ring
 */
@Composable
fun MasteryLevelRing(
    level: MasteryLevel,
    modifier: Modifier = Modifier,
    size: Dp = 28.dp,
    strokeWidth: Dp = 2.6.dp,
    onOled: Boolean = true,
) {
    val hw = LocalHardwareColors.current
    Canvas(modifier = modifier.size(size)) {
        drawMasteryLevelRing(
            center = center,
            radius = (this.size.minDimension - strokeWidth.toPx()) / 2f,
            strokePx = strokeWidth.toPx(),
            level = level,
            signalRed = if (onOled) OledSignalRed else hw.signalRed,
            bright = if (onOled) OledTextPrimary else hw.inkPrimary,
            dim = if (onOled) OledArcDim else hw.hairline,
        )
    }
}

fun DrawScope.drawMasteryLevelRing(
    center: Offset,
    radius: Float,
    strokePx: Float,
    level: MasteryLevel,
    signalRed: Color,
    bright: Color,
    dim: Color,
) {
    val topLeft = Offset(center.x - radius, center.y - radius)
    val arcSize = Size(radius * 2f, radius * 2f)

    if (level == MasteryLevel.UNTESTED) {
        drawCircle(
            color = dim,
            radius = radius,
            center = center,
            style = Stroke(
                width = strokePx * 0.78f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(strokePx * 1.8f, strokePx * 1.8f)),
            ),
        )
        return
    }

    if (level == MasteryLevel.L0) {
        drawCircle(
            color = signalRed.copy(alpha = 0.55f),
            radius = radius,
            center = center,
            style = Stroke(
                width = strokePx * 0.85f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(strokePx * 1.2f, strokePx * 2.2f)),
            ),
        )
        return
    }

    val segments = level.ringSegments
    val gapDeg = if (segments == 4) 0f else 12f
    val segSweep = 90f - gapDeg

    if (segments == 4) {
        drawArc(
            color = bright,
            startAngle = -90f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = strokePx, cap = StrokeCap.Round),
        )
        return
    }

    for (q in 0 until 4) {
        val start = -90f + q * 90f + gapDeg / 2f
        val isLit = q < segments
        val arcColor = when {
            !isLit -> dim.copy(alpha = 0.65f)
            segments == 1 -> signalRed
            else -> bright
        }
        drawArc(
            color = arcColor,
            startAngle = start,
            sweepAngle = segSweep,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = strokePx, cap = StrokeCap.Round),
        )
    }
}

/**
 * 7 custom minimalist geometric/dot-matrix SVG-style physics emblems — strictly equal visual weight.
 */
@Composable
fun DomainPhysicsEmblem(
    domainId: String,
    modifier: Modifier = Modifier,
    size: Dp = 32.dp,
    tint: Color? = null,
    accent: Color? = null,
) {
    val hw = LocalHardwareColors.current
    val strokeColor = tint ?: hw.inkPrimary
    val dotColor = accent ?: hw.signalRed
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val s = Stroke(width = 1.7.dp.toPx(), cap = StrokeCap.Round)
        val cx = w / 2f
        val cy = h / 2f

        when (domainId) {
            "01_Foundations" -> {
                // Integral curve + coordinate cross
                val p = Path().apply {
                    moveTo(w * 0.68f, h * 0.16f)
                    cubicTo(w * 0.44f, h * 0.12f, w * 0.56f, h * 0.88f, w * 0.32f, h * 0.84f)
                }
                drawPath(p, strokeColor, style = s)
                drawLine(strokeColor.copy(alpha = 0.45f), Offset(w * 0.16f, cy), Offset(w * 0.84f, cy), strokeWidth = 1.1.dp.toPx())
                drawCircle(dotColor, radius = 2.4.dp.toPx(), center = Offset(cx, cy))
            }

            "02_HEP_PH_QCD" -> {
                // Color triangle + 3 quark vertices
                val p1 = Offset(cx, h * 0.18f)
                val p2 = Offset(w * 0.2f, h * 0.78f)
                val p3 = Offset(w * 0.8f, h * 0.78f)
                val tri = Path().apply {
                    moveTo(p1.x, p1.y); lineTo(p2.x, p2.y); lineTo(p3.x, p3.y); close()
                }
                drawPath(tri, strokeColor, style = s)
                drawCircle(strokeColor, 2.5.dp.toPx(), p1)
                drawCircle(strokeColor, 2.5.dp.toPx(), p2)
                drawCircle(dotColor, 2.8.dp.toPx(), p3)
            }

            "03_HEP_PH_EW_BSM" -> {
                // Mexican-hat symmetry breaking potential curve
                val p = Path().apply {
                    moveTo(w * 0.12f, h * 0.22f)
                    cubicTo(w * 0.22f, h * 0.92f, w * 0.38f, h * 0.88f, cx, h * 0.54f)
                    cubicTo(w * 0.62f, h * 0.88f, w * 0.78f, h * 0.92f, w * 0.88f, h * 0.22f)
                }
                drawPath(p, strokeColor, style = s)
                drawCircle(dotColor, 2.5.dp.toPx(), Offset(w * 0.30f, h * 0.77f))
                drawCircle(strokeColor, 2.2.dp.toPx(), Offset(w * 0.70f, h * 0.77f))
            }

            "04_HEP_TH_Formal" -> {
                // Torus / closed string loop
                drawOval(
                    color = strokeColor,
                    topLeft = Offset(w * 0.12f, h * 0.28f),
                    size = Size(w * 0.76f, h * 0.44f),
                    style = s,
                )
                drawOval(
                    color = strokeColor.copy(alpha = 0.7f),
                    topLeft = Offset(w * 0.32f, h * 0.40f),
                    size = Size(w * 0.36f, h * 0.20f),
                    style = Stroke(1.3.dp.toPx()),
                )
                drawCircle(dotColor, 2.4.dp.toPx(), Offset(w * 0.78f, h * 0.50f))
            }

            "05_Gravity_Cosmology" -> {
                // Curved spacetime grid horizon
                drawCircle(strokeColor, w * 0.34f, Offset(cx, cy), style = Stroke(1.2.dp.toPx()))
                val p1 = Path().apply {
                    moveTo(w * 0.12f, h * 0.52f)
                    quadraticTo(cx, h * 0.82f, w * 0.88f, h * 0.52f)
                }
                val p2 = Path().apply {
                    moveTo(w * 0.18f, h * 0.38f)
                    quadraticTo(cx, h * 0.62f, w * 0.82f, h * 0.38f)
                }
                drawPath(p1, strokeColor, style = s)
                drawPath(p2, strokeColor.copy(alpha = 0.6f), style = Stroke(1.2.dp.toPx()))
                drawCircle(dotColor, 2.5.dp.toPx(), Offset(cx, h * 0.46f))
            }

            "06_Condensed_Matter" -> {
                // 3x3 crystal dot lattice
                val coords = listOf(0.22f, 0.5f, 0.78f)
                for (r in coords.indices) {
                    for (c in coords.indices) {
                        val pt = Offset(w * coords[c], h * coords[r])
                        if (r == 1 && c == 1) {
                            drawCircle(dotColor, 3.0.dp.toPx(), pt)
                        } else {
                            drawCircle(strokeColor, 2.2.dp.toPx(), pt)
                        }
                    }
                }
                drawLine(strokeColor.copy(alpha = 0.35f), Offset(w * 0.22f, h * 0.22f), Offset(w * 0.78f, h * 0.22f), 1.dp.toPx())
                drawLine(strokeColor.copy(alpha = 0.35f), Offset(w * 0.22f, h * 0.78f), Offset(w * 0.78f, h * 0.78f), 1.dp.toPx())
                drawLine(strokeColor.copy(alpha = 0.35f), Offset(w * 0.22f, h * 0.22f), Offset(w * 0.22f, h * 0.78f), 1.dp.toPx())
                drawLine(strokeColor.copy(alpha = 0.35f), Offset(w * 0.78f, h * 0.22f), Offset(w * 0.78f, h * 0.78f), 1.dp.toPx())
            }

            else -> {
                // 07_Quantum_Physics: Bloch sphere + state vector
                val rad = w * 0.34f
                drawCircle(strokeColor, rad, Offset(cx, cy), style = s)
                drawOval(
                    color = strokeColor.copy(alpha = 0.5f),
                    topLeft = Offset(cx - rad, cy - rad * 0.32f),
                    size = Size(rad * 2f, rad * 0.64f),
                    style = Stroke(1.1.dp.toPx()),
                )
                val tipX = cx + (cos(-PI / 4.0) * rad * 0.9f).toFloat()
                val tipY = cy + (sin(-PI / 4.0) * rad * 0.9f).toFloat()
                drawLine(strokeColor, Offset(cx, cy), Offset(tipX, tipY), 1.6.dp.toPx())
                drawCircle(dotColor, 2.8.dp.toPx(), Offset(tipX, tipY))
            }
        }
    }
}

/**
 * Offline bundled KaTeX WebView renderer (uses file:///android_asset/katex/).
 * Falls back to clean monospace Compose text in @Preview inspection mode.
 */
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun LatexMathView(
    content: String,
    modifier: Modifier = Modifier,
    onDarkSurface: Boolean = false,
    textSizeSp: Int = 14,
) {
    val hw = LocalHardwareColors.current
    val useDark = onDarkSurface || hw.isDarkChassis
    val fgHex = if (useDark) "#F4F5F7" else "#111315"
    val bgHex = if (useDark) "#0B0C0E" else "#FFFFFF"
    val codeBgHex = if (useDark) "#191B20" else "#E8EAEE"
    val accentHex = if (useDark) "#FF3B30" else "#D92D20"

    if (LocalInspectionMode.current) {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .background(if (useDark) hw.oledSurface else hw.moduleSurface, RoundedCornerShape(6.dp))
                .padding(8.dp),
        ) {
            Text(
                text = content,
                style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                color = if (useDark) hw.oledOnSurface else hw.inkPrimary,
            )
        }
        return
    }

    val escaped = content
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace(Regex("\\*\\*(.+?)\\*\\*"), "<strong>$1</strong>")
        .replace(Regex("`([^`]+)`"), "<code>$1</code>")
        .replace("\n", "<br/>")

    val html = """
        <!DOCTYPE html>
        <html>
        <head>
          <meta charset="utf-8" />
          <meta name="viewport" content="width=device-width, initial-scale=1.0" />
          <link rel="stylesheet" href="file:///android_asset/katex/katex.min.css" />
          <script src="file:///android_asset/katex/katex.min.js"></script>
          <script src="file:///android_asset/katex/auto-render.min.js"></script>
          <style>
            html, body {
              margin: 0; padding: 2px 0;
              background: transparent;
              color: $fgHex;
              font-family: -apple-system, 'Noto Sans SC', sans-serif;
              font-size: ${textSizeSp}px;
              line-height: 1.6;
              word-wrap: break-word;
            }
            code {
              font-family: 'Source Code Pro', monospace;
              background: $codeBgHex;
              padding: 1px 4px;
              border-radius: 3px;
              font-size: 0.9em;
            }
            strong { color: $fgHex; font-weight: 700; }
            .katex-display { overflow-x: auto; overflow-y: hidden; margin: 8px 0; }
            .katex-error { color: $accentHex; }
          </style>
        </head>
        <body>
          <div id="math-root">$escaped</div>
          <script>
            document.addEventListener("DOMContentLoaded", function() {
              if (typeof renderMathInElement === "function") {
                renderMathInElement(document.getElementById("math-root"), {
                  delimiters: [
                    {left: "$$", right: "$$", display: true},
                    {left: "\\[", right: "\\]", display: true},
                    {left: "$", right: "$", display: false},
                    {left: "\\(", right: "\\)", display: false}
                  ],
                  throwOnError: false
                });
              }
            });
          </script>
        </body>
        </html>
    """.trimIndent()

    AndroidView(
        modifier = modifier.fillMaxWidth(),
        factory = { ctx ->
            WebView(ctx).apply {
                setBackgroundColor(android.graphics.Color.TRANSPARENT)
                settings.apply {
                    javaScriptEnabled = true
                    allowFileAccess = true
                    cacheMode = WebSettings.LOAD_NO_CACHE
                    setSupportZoom(false)
                }
                isVerticalScrollBarEnabled = false
                isHorizontalScrollBarEnabled = false
            }
        },
        update = { webView ->
            webView.tag = bgHex
            webView.loadDataWithBaseURL(
                "file:///android_asset/katex/",
                html,
                "text/html",
                "utf-8",
                null,
            )
        },
    )
}
