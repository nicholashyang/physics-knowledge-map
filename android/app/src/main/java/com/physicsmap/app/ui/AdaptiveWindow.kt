package com.physicsmap.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.physicsmap.app.ui.theme.LocalHardwareColors

internal data class PaneSplit(val listWidth: Dp, val gap: Dp, val hasHinge: Boolean = false)
internal data class Fold(val vertical: Boolean, val start: Dp, val end: Dp)
internal data class WindowLayout(
    val split: PaneSplit? = null,
    val singlePaneInsets: PaddingValues = PaddingValues(),
)

/** The same two slots are kept in composition as a flat window grows or shrinks. */
@Composable
internal fun ListDetailLayout(
    split: PaneSplit?,
    showDetail: Boolean,
    modifier: Modifier = Modifier,
    list: @Composable () -> Unit,
    detail: @Composable () -> Unit,
) {
    Row(modifier.fillMaxSize(), horizontalArrangement = Arrangement.Center) {
        if (split != null || !showDetail) {
            val width = if (split == null) Modifier.widthIn(max = 600.dp) else Modifier.width(split.listWidth)
            Box(width.fillMaxSize(), contentAlignment = Alignment.TopCenter) { list() }
        }
        if (split != null) {
            Box(Modifier.width(split.gap).fillMaxHeight(), contentAlignment = Alignment.Center) {
                if (!split.hasHinge) {
                    Box(Modifier.width(1.dp).fillMaxHeight().background(LocalHardwareColors.current.hairline))
                }
            }
        }
        if (split != null || showDetail) {
            Box(Modifier.weight(1f).fillMaxHeight(), contentAlignment = Alignment.TopCenter) { detail() }
        }
    }
}

private val minList = 280.dp
private val minDetail = 360.dp
private val gutter = 16.dp

private val LocalDialogInsets = compositionLocalOf<PaddingValues?> { null }

/** A dialog has its own window and does not inherit its parent pane's padding. */
@Composable
internal fun ConfirmationDialog(
    title: String,
    message: String,
    confirm: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    dismiss: String = "取消",
) {
    val insets = LocalDialogInsets.current
    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = if (insets == null) Modifier else Modifier.padding(insets).padding(16.dp),
        properties = DialogProperties(usePlatformDefaultWidth = insets == null),
        title = { Text(title) },
        text = { Text(message) },
        confirmButton = { TextButton(onClick = onConfirm) { Text(confirm) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text(dismiss) } },
    )
}

/** The fold, if present, is relative to the usable window, in dp. */
internal fun windowLayout(width: Dp, height: Dp, fold: Fold?, keyboard: Dp = 0.dp): WindowLayout {
    val tall = height >= 480.dp
    if (fold != null) {
        val span = if (fold.vertical) width else height
        if (fold.start > 0.dp && fold.end < span) {
            val before = (fold.start - gutter / 2).coerceAtLeast(0.dp)
            val after = (span - fold.end - gutter / 2).coerceAtLeast(0.dp)
            val split = if (fold.vertical && tall && before >= minList && after >= minDetail) {
                PaneSplit(before, width - before - after, hasHinge = true)
            } else null
            // Keep a single canvas or form entirely on one side of a separating hinge.
            val insets = when {
                fold.vertical && before >= after -> PaddingValues(end = width - before)
                fold.vertical -> PaddingValues(start = width - after)
                before >= after - keyboard -> PaddingValues(bottom = height - before)
                else -> PaddingValues(top = height - after)
            }
            return WindowLayout(split, insets)
        }
    }
    if (!tall || width < minList + minDetail + gutter) return WindowLayout()
    return WindowLayout(PaneSplit((width * 0.4f).coerceIn(minList, 360.dp), gutter))
}

@Composable
internal fun AdaptiveWindow(
    useBothSides: Boolean,
    content: @Composable ColumnScope.(PaneSplit?) -> Unit,
) {
    val posture = currentWindowAdaptiveInfo().windowPosture
    val density = LocalDensity.current
    val direction = LocalLayoutDirection.current
    val bars = WindowInsets.systemBars.union(WindowInsets.displayCutout)
    BoxWithConstraints(
        Modifier.fillMaxSize().background(LocalHardwareColors.current.chassisBackground)
            .windowInsetsPadding(bars),
    ) {
        // Hinge coordinates are in window pixels. Ignore a flat crease with no obstruction.
        val hinge = posture.hingeList.firstOrNull { it.isSeparating || it.isOccluding }
        val fold = hinge?.let {
            val bounds = it.bounds
            with(density) {
                if (it.isVertical) {
                    val left = bars.getLeft(density, direction)
                    val start = (bounds.left - left).toDp()
                    val end = (bounds.right - left).toDp()
                    if (direction == LayoutDirection.Ltr) Fold(true, start, end)
                    else Fold(true, maxWidth - end, maxWidth - start)
                } else {
                    val top = bars.getTop(density)
                    Fold(false, (bounds.top - top).toDp(), (bounds.bottom - top).toDp())
                }
            }
        }
        // Only a horizontal fold needs the keyboard height to choose the usable half.
        // For other postures the keyboard must never toggle list/detail mode.
        val ime = WindowInsets.ime
        val keyboard = if (fold?.vertical == false) with(density) {
            (ime.getBottom(density) - bars.getBottom(density)).coerceAtLeast(0).toDp()
        } else 0.dp
        val layout = windowLayout(maxWidth, maxHeight, fold, keyboard)
        val split = layout.split?.takeIf { useBothSides || !it.hasHinge }
        val insets = if (split == null) layout.singlePaneInsets else PaddingValues()
        val dialogInsets = when {
            split?.hasHinge == true -> PaddingValues(start = split.listWidth + split.gap)
            fold != null -> layout.singlePaneInsets
            else -> null
        }
        Column(
            Modifier.fillMaxSize().padding(insets).consumeWindowInsets(insets).imePadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            CompositionLocalProvider(LocalDialogInsets provides dialogInsets) { content(split) }
        }
    }
}
