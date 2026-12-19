package com.physicsmap.app.ui.screens

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.lerp
import com.physicsmap.app.graph.Track
import com.physicsmap.app.ui.theme.HardwareColors

/** Measured once in layout coordinates. Each frame reuses the same path in either direction. */
internal class CircuitTrace(private val track: Track) {
    private val path = Path().apply {
        val points = track.points
        moveTo(points.first().x, points.first().y)
        for (i in 1 until points.size) lineTo(points[i].x, points[i].y)
    }
    private val measure = PathMeasure().apply { setPath(path, false) }
    private val prefix = Path()
    private val trail = Path()

    fun draw(
        scope: DrawScope,
        hw: HardwareColors,
        fraction: Float,
        heat: Float,
        main: Boolean,
        showHead: Boolean,
    ) = with(scope) {
        if (fraction <= 0f) return@with
        val distance = measure.length * fraction
        val line = if (fraction >= 1f) path else {
            prefix.reset()
            measure.getSegment(0f, distance, prefix)
            prefix
        }
        val ink = if (main) hw.signalRed else lerp(hw.circuitTrace, hw.signalRed, heat)
        if (heat > 0f) {
            drawPath(line, hw.signalRed, alpha = 0.15f * heat, style = Stroke(6f))
        }
        drawPath(line, ink, style = Stroke(if (main) 1.9f else 1.35f + 0.5f * heat))
        val padColor = if (main) ink else lerp(hw.inkMuted, hw.signalRed, heat)
        val points = track.points
        fun pad(at: Offset, towards: Offset) {
            val delta = towards - at
            val length = delta.getDistance().coerceAtLeast(0.001f)
            val tip = at + delta * (minOf(5f, length, distance) / length)
            drawLine(padColor, at, tip, 3.5f)
        }
        pad(points.first(), points[1])
        if (fraction >= 1f) pad(points.last(), points[points.lastIndex - 1])

        if (heat > 0f && showHead) {
            val head = measure.getPosition(distance)
            val intensity = heat * (distance / 6f).coerceAtMost(1f)
            trail.reset()
            measure.getSegment((distance - 16f).coerceAtLeast(0f), distance, trail)
            drawPath(trail, lerp(hw.signalRed, hw.inkPrimary, 0.6f), alpha = intensity, style = Stroke(2f))
            val glow = Brush.radialGradient(
                listOf(hw.signalRed, hw.signalRed.copy(alpha = 0f)), center = head, radius = 13f,
            )
            drawCircle(glow, 13f, head, alpha = intensity * 0.9f)
            drawCircle(hw.inkPrimary, 2.5f, head, alpha = intensity)
        }
    }
}

internal fun DrawScope.drawBundle(
    traces: List<CircuitTrace>,
    hw: HardwareColors,
    fraction: Float = 1f,
    heat: Float = 0f,
    trunk: Boolean = false,
) {
    for ((index, trace) in traces.withIndex()) {
        val centerLane = index == traces.size / 2
        trace.draw(this, hw, fraction, heat, trunk && centerLane, centerLane)
    }
}
