package com.physicsmap.app.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.FormatListBulleted
import androidx.compose.material.icons.rounded.Hub
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.physicsmap.app.data.model.NodeProgress
import com.physicsmap.app.data.model.PhysicsDomain
import com.physicsmap.app.data.model.PhysicsModule
import com.physicsmap.app.data.model.PhysicsNode
import com.physicsmap.app.graph.CircuitLayout
import com.physicsmap.app.graph.CircuitTiming
import com.physicsmap.app.graph.DomainCamera
import com.physicsmap.app.graph.DomainLayout
import com.physicsmap.app.graph.DomainTiming
import com.physicsmap.app.graph.MapDrag
import com.physicsmap.app.graph.MapGroup
import com.physicsmap.app.graph.Track
import com.physicsmap.app.graph.chipTracks
import com.physicsmap.app.graph.mapGroups
import com.physicsmap.app.ui.components.DomainPhysicsEmblem
import com.physicsmap.app.ui.components.drawSegmentedRing
import com.physicsmap.app.ui.theme.OledArcDim
import com.physicsmap.app.ui.theme.OledGridDot
import com.physicsmap.app.ui.theme.OledPitchBlack
import com.physicsmap.app.ui.theme.OledSignalRed
import com.physicsmap.app.ui.theme.OledTextPrimary
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

@Composable
internal fun MapOverview(
    domain: PhysicsDomain?,
    domains: List<PhysicsDomain>,
    modules: List<PhysicsModule>,
    nodes: List<PhysicsNode>,
    progress: Map<String, NodeProgress>,
    onUp: () -> Unit,
    onEnter: (MapGroup) -> Unit,
    onShowList: (Boolean) -> Unit,
    onShowDomains: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val groups = remember(domains, modules, nodes) { mapGroups(null, domains, modules, nodes) }
    val scope = rememberCoroutineScope()
    val motion = remember(scope, groups) { MapMotion(scope, groups.firstOrNull { it.id == domain?.id }) }
    val focus = motion.focus
    val activeDomain = domains.firstOrNull { it.id == focus?.id }
    val inTree by remember(motion) { derivedStateOf { motion.progress >= DomainTiming.end } }
    // Preview either side freely. Only change navigation after the finger lifts.
    LaunchedEffect(inTree, motion.touching, motion.targetOpen) {
        onShowDomains(!inTree)
        if (motion.touching || inTree != motion.targetOpen) return@LaunchedEffect
        if (inTree && domain == null && focus != null) onEnter(focus)
        if (!inTree && domain != null) onUp()
    }
    BackHandler(enabled = focus != null) { motion.settle(false) }

    // Both levels share a viewport, including when a large-font title wraps.
    val title = rememberTextMeasurer().measure("图谱\n图谱", MaterialTheme.typography.titleMedium)
    val headerHeight = with(LocalDensity.current) { maxOf(48.dp, title.size.height.toDp()) + 12.dp }
    Box(modifier.clipToBounds(), contentAlignment = Alignment.TopCenter) {
        if (inTree && activeDomain != null) {
            MapHeader(activeDomain.name, "返回领域", Modifier.height(headerHeight)) { motion.settle(false) }
        } else {
            Row(
                modifier = Modifier.padding(top = 8.dp)
                    .clip(CircleShape).background(Color(0xFF15171C)).border(1.dp, OledArcDim, CircleShape),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                IconButton(onClick = { onShowList(true) }) {
                    Icon(Icons.Rounded.Search, contentDescription = "搜索", tint = OledTextPrimary)
                }
                IconButton(onClick = { onShowList(false) }) {
                    Icon(Icons.AutoMirrored.Rounded.FormatListBulleted, contentDescription = "列表模式", tint = OledTextPrimary)
                }
            }
        }

        BoxWithConstraints(Modifier.fillMaxSize().padding(top = headerHeight).clipToBounds()) {
            val bounds = Size(maxWidth.value, maxHeight.value)
            val layout = remember(bounds) { DomainLayout(bounds) }
            val tracks = remember(layout, groups) {
                groups.map { chipTracks(it.anchor, layout.position(it.anchor), layout.diameter) }
            }
            val wires = remember(tracks) { tracks.map { it.map(::CircuitTrace) } }
            val tree = remember(layout, focus, tracks, modules) {
                if (activeDomain == null || focus == null) null else {
                    val children = mapGroups(activeDomain, domains, modules, focus.nodes)
                    ModuleBoard(layout, focus, children, tracks[groups.indexOf(focus)])
                }
            }
            // Keep the same pointer target alive when the header and the map change levels.
            Box(Modifier.fillMaxSize().mapGestures(motion, groups, layout)) {
                Canvas(Modifier.fillMaxSize()) { drawMapGrid() }
                if (inTree && tree != null) {
                    ModuleTree(tree, motion, domain?.id == tree.domain.id, onEnter)
                } else {
                    DomainMap(groups, progress, motion, layout, wires, tree)
                }
            }
        }
    }
}

/** Cache both sides of a transition while its direction changes. */
private class ModuleBoard(
    hub: DomainLayout,
    val domain: MapGroup,
    val groups: List<MapGroup>,
    lanes: List<Track>,
) {
    val middle = hub.middle
    val layout = CircuitLayout(hub.size, domain.direction, groups.size, domain.id.hashCode())
    private val pin = lanes.getOrNull(lanes.size / 2)?.points?.last() ?: hub.position(domain.anchor)
    val timing = CircuitTiming(layout, domain.direction)
    val camera = DomainCamera(hub, domain.anchor, pin, layout, timing)
    val wires = layout.branches.map { it.tracks.map(::CircuitTrace) }
}

private class MapMotion(private val scope: CoroutineScope, initial: MapGroup?) {
    var progress by mutableFloatStateOf(if (initial != null) 1f else 0f)
        private set
    var focus by mutableStateOf(initial)
        private set
    var targetOpen by mutableStateOf(initial != null)
        private set
    var touching by mutableStateOf(false)
        private set
    private var playback: Job? = null

    fun pause() {
        playback?.cancel()
        touching = true
    }

    fun follow(drag: MapDrag) {
        focus = drag.focus
        progress = drag.progress
    }

    fun select(group: MapGroup) {
        if (focus != group) progress = 0f
        focus = group
        settle(true, fullDuration = 1000)
    }

    fun settle(open: Boolean, fullDuration: Int = 440) {
        playback?.cancel()
        touching = false
        targetOpen = open && focus != null
        val target = if (targetOpen) 1f else 0f
        val duration = (abs(target - progress) * fullDuration).roundToInt()
        if (duration == 0) {
            progress = target
            if (!targetOpen) focus = null
            return
        }
        playback = scope.launch {
            animate(progress, target, animationSpec = tween(duration, easing = LinearEasing)) { value, _ ->
                progress = value
            }
            if (!targetOpen) focus = null
        }
    }
}

private fun Modifier.mapGestures(motion: MapMotion, groups: List<MapGroup>, layout: DomainLayout) =
    pointerInput(motion, groups, layout) {
        val slop = minOf(viewConfiguration.touchSlop, 5.dp.toPx())
        awaitEachGesture {
            val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
            val resume = motion.targetOpen
            val drag = MapDrag(groups, layout, motion.focus, motion.progress, resume)
            motion.pause()
            var dragging = false
            var open = resume
            try {
                while (true) {
                    val event = awaitPointerEvent(PointerEventPass.Initial)
                    val change = event.changes.singleOrNull() ?: break
                    if (change.id != down.id || change.isConsumed) break
                    val delta = change.position - down.position
                    if (delta.getDistance() >= slop) dragging = true
                    if (dragging) {
                        drag.move(delta / density)
                        motion.follow(drag)
                        change.consume()
                    }
                    if (!change.pressed) {
                        if (dragging) open = drag.releaseOpen()
                        break
                    }
                }
            } finally {
                motion.settle(open)
            }
        }
    }

@Composable
private fun DomainMap(
    groups: List<MapGroup>,
    progress: Map<String, NodeProgress>,
    motion: MapMotion,
    layout: DomainLayout,
    wires: List<List<CircuitTrace>>,
    tree: ModuleBoard?,
) {
    val focus = tree?.domain
    val diameter = layout.diameter.dp
    fun power() = DomainTiming.power(motion.progress)
    fun zoom() = DomainTiming.zoom(motion.progress)
    fun magnification() = 1f + (DomainTiming.chargedScale - 1f) * power() + 0.12f * zoom()
    fun translation(): Offset {
        if (tree == null) return Offset.Zero
        return tree.camera.position(motion.progress) - layout.position(tree.domain.anchor) * magnification()
    }
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize().graphicsLayer { alpha = 1f - zoom() }) {
            val scale = density * magnification()
            val origin = center + translation() * density
            withTransform({
                translate(origin.x, origin.y)
                scale(scale, scale, Offset.Zero)
            }) {
                for ((index, group) in groups.withIndex()) {
                    drawBundle(wires[index])
                    if (group == focus) {
                        drawBundle(wires[index], power(), heat = (1f - zoom() * 2).coerceAtLeast(0f))
                    }
                }
            }
        }
        Box(
            Modifier.size(diameter * 0.72f)
                .graphicsLayer {
                    val delta = translation() * density
                    translationX = delta.x
                    translationY = delta.y
                    scaleX = magnification()
                    scaleY = scaleX
                }
                .graphicsLayer { alpha = 1f - zoom() }
                .background(OledPitchBlack, ChipShape).border(1.5.dp, TraceColor, ChipShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(Icons.Rounded.Hub, contentDescription = null, tint = OledSignalRed, modifier = Modifier.size(diameter * 0.39f))
        }
        for (group in groups) {
            val active = group == focus
            val calibrated = group.nodes.count { progress[it.id]?.mastery?.isCalibrated == true }
            DomainIcon(
                id = group.id,
                description = group.title,
                diameter = diameter,
                energy = { if (active) ((power() - 0.82f) / 0.18f).coerceIn(0f, 1f) else 0f },
                fraction = calibrated.toFloat() / group.nodes.size,
                onClick = { motion.select(group) },
                modifier = Modifier.graphicsLayer {
                    val offset = (layout.position(group.anchor) * magnification() + translation()) * density
                    translationX = offset.x
                    translationY = offset.y
                    val rootScale = (tree?.layout?.rootSize ?: diameter.value) / diameter.value
                    scaleX = if (active) {
                        (1f + 0.14f * power()) * (1f - zoom()) + rootScale * zoom()
                    } else magnification()
                    scaleY = scaleX
                }.graphicsLayer { alpha = if (active) 1f else 1f - zoom() },
            )
        }
    }
}

@Composable
private fun DomainIcon(
    id: String,
    description: String,
    diameter: Dp,
    energy: () -> Float,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    fraction: Float = 0f,
) {
    Box(
        modifier.size(diameter)
            .clip(CircleShape)
            .drawBehind {
                val power = energy()
                drawRect(lerp(Color(0xFF171A20), Color(0xFF351819), power))
                val stroke = 2.5.dp.toPx()
                drawSegmentedRing(
                    center = center,
                    radius = (size.minDimension - stroke) / 2,
                    strokePx = stroke,
                    fraction = fraction,
                    track = lerp(TraceColor, OledSignalRed, power),
                    highlight = lerp(OledTextPrimary, OledSignalRed, power),
                )
            }
            .semantics { contentDescription = description }
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        DomainPhysicsEmblem(id, size = diameter * 0.58f, tint = OledTextPrimary, accent = OledSignalRed)
    }
}

private val TraceColor = Color(0xFF656B76)
private val ChipShape = CutCornerShape(topStart = 7.dp, bottomEnd = 7.dp)

private fun DrawScope.drawMapGrid() {
    val step = 22.dp.toPx()
    var y = center.y % step
    while (y < size.height) {
        var x = center.x % step
        while (x < size.width) {
            drawCircle(OledGridDot, 0.9.dp.toPx(), Offset(x, y))
            x += step
        }
        y += step
    }
}

@Composable
private fun ModuleTree(
    tree: ModuleBoard,
    motion: MapMotion,
    entered: Boolean,
    onEnter: (MapGroup) -> Unit,
) {
    val layout = tree.layout
    val middle = tree.middle
    val timing = tree.timing
    fun time() = timing.end * DomainTiming.modules(motion.progress)
    Box(
        Modifier.fillMaxSize().graphicsLayer {
            val shift = (tree.camera.position(motion.progress) - tree.camera.destination) * density
            translationX = shift.x
            translationY = shift.y
        },
        contentAlignment = Alignment.Center,
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val scale = density
            val origin = center - middle * scale
            val current = time()
            withTransform({
                translate(origin.x, origin.y)
                scale(scale, scale, Offset.Zero)
            }) {
                for ((i, branch) in timing.branches.withIndex()) {
                    val power = branch.power(current)
                    if (power <= 0f) continue
                    drawBundle(tree.wires[i], power, heat = 1f - branch.reveal(current), trunk = i in layout.trunk)
                }
            }
        }
        DomainIcon(
            id = tree.domain.id,
            description = "收起${tree.domain.title}",
            diameter = layout.rootSize.dp,
            energy = { 1f },
            onClick = { motion.settle(false) },
            modifier = Modifier.graphicsLayer {
                val offset = (layout.root - middle) * density
                translationX = offset.x
                translationY = offset.y
            },
        )
        val labelSize = layout.labelSize
        val fontSize = with(LocalDensity.current) {
            minOf(15.dp, labelSize.width.dp * 0.21f, labelSize.height.dp * 0.36f).toSp()
        }
        tree.groups.forEachIndexed { i, group ->
            val stage = timing.branches[i]
            val arrived by remember(tree, i) { derivedStateOf { time() > stage.arrival } }
            if (!arrived) return@forEachIndexed
            val branch = layout.branches[i]
            val offset = branch.label - middle
            val port = branch.tracks[branch.tracks.size / 2].points.last() - branch.label
            val pivot = TransformOrigin(0.5f + port.x / labelSize.width, 0.5f + port.y / labelSize.height)
            Box(
                modifier = Modifier
                    .size(labelSize.width.dp, labelSize.height.dp)
                    .graphicsLayer {
                        translationX = offset.x * density
                        translationY = offset.y * density
                    }
                    .graphicsLayer {
                        val reveal = stage.reveal(time())
                        transformOrigin = pivot
                        alpha = reveal
                        scaleX = 0.62f + reveal * 0.38f
                        scaleY = scaleX
                    }
                    .clip(ChipShape)
                    .drawBehind {
                        val reveal = stage.reveal(time())
                        drawRect(lerp(Color(0xFF9E3028), Color(0xFF191C22), reveal))
                        drawCircle(TraceColor, 1.6.dp.toPx(), Offset(8.dp.toPx(), 8.dp.toPx()))
                    }
                    .border(1.dp, TraceColor, ChipShape)
                    .semantics { contentDescription = group.title }
                    .clickable(enabled = entered && motion.targetOpen) { onEnter(group) },
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = group.caption(),
                    fontSize = fontSize,
                    lineHeight = fontSize * 1.25f,
                    color = OledTextPrimary,
                    fontWeight = FontWeight.Medium,
                    maxLines = 2,
                    textAlign = TextAlign.Center,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

private fun MapGroup.caption(): String = when (id) {
    "F1" -> "规范场论"
    "F2" -> "几何拓扑"
    "F3" -> "高阶物理"
    "F4" -> "随机物理"
    "F5" -> "对称性\n与格点"
    "F6" -> "数学方法"
    "F7" -> "经典力学"
    "F8" -> "电磁学\n与光学"
    "F9" -> "热力学\n统计力学"
    "F10" -> "计算物理"
    "QCD1" -> "微扰\nQCD"
    "QCD2" -> "多圈振幅"
    "QCD3" -> "有效场论"
    "QCD4" -> "强子结构"
    "QCD5" -> "唯象计算"
    "QCD6" -> "对撞机\n前沿"
    "QCD7" -> "致密物质"
    "QCD8" -> "核与强子"
    "EW1" -> "电弱理论"
    "EW2" -> "味物理\n与中微子"
    "EW3" -> "新物理"
    "EW4" -> "精密检验"
    "EW5" -> "自然性\n与匹配"
    "EW6" -> "运动学\n与探测器"
    "TH1" -> "非微扰\n场论"
    "TH2" -> "共形场论\n与超对称"
    "TH3" -> "弦论全息"
    "TH4" -> "散射振幅"
    "TH5" -> "拓扑缺陷"
    "TH6" -> "全息引力"
    "TH7" -> "经典场论"
    "COS1" -> "广义\n相对论"
    "COS2" -> "宇宙暴胀"
    "COS3" -> "暗物质"
    "COS4" -> "引力波"
    "COS5" -> "暗能量"
    "COS6" -> "恒星星系"
    "CM1" -> "能带多体"
    "CM2" -> "拓扑物态"
    "CM3" -> "非平衡\n多体"
    "CM4" -> "量子物质"
    "CM5" -> "量子输运"
    "CM6" -> "固体物理"
    "QP1" -> "量子基础"
    "QP2" -> "量子信息"
    "QP3" -> "量子光学"
    "QP4" -> "容错计算"
    "QP5" -> "量子多体"
    "QP6" -> "量子力学"
    "QP7" -> "原子分子\n与激光"
    else -> title
}
