package com.physicsmap.app.ui.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateOffsetAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.FormatListBulleted
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CenterFocusStrong
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Hub
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.physicsmap.app.data.model.ConceptualBridge
import com.physicsmap.app.data.model.MasteryLevel
import com.physicsmap.app.data.model.NodeProgress
import com.physicsmap.app.data.model.PhysicsDomain
import com.physicsmap.app.data.model.PhysicsNode
import com.physicsmap.app.graph.FractalEdgeKind
import com.physicsmap.app.graph.FractalTreeLayout
import com.physicsmap.app.ui.components.LedDot
import com.physicsmap.app.ui.components.MasteryDotStrip
import com.physicsmap.app.ui.components.MasteryLevelRing
import com.physicsmap.app.ui.components.drawMasteryLevelRing
import com.physicsmap.app.ui.theme.LocalHardwareColors
import com.physicsmap.app.ui.theme.OledArcDim
import com.physicsmap.app.ui.theme.OledGridDot
import com.physicsmap.app.ui.theme.OledPitchBlack
import com.physicsmap.app.ui.theme.OledSignalRed
import com.physicsmap.app.ui.theme.OledTextMuted
import com.physicsmap.app.ui.theme.OledTextPrimary

data class MapFilterState(
    val query: String = "",
    val selectedDomainId: String? = null,
    val selectedTier: String? = null, // "core", "branch", "interface"
    val statusFilter: String? = null, // "UNTESTED", "CALIBRATED", "BLOCKING", "FALSE_KNOWN"
    val isListMode: Boolean = false,
)

@Composable
fun KnowledgeMapScreen(
    domains: List<PhysicsDomain>,
    allNodes: List<PhysicsNode>,
    bridges: List<ConceptualBridge>,
    progressMap: Map<String, NodeProgress>,
    focusedNodeId: String,
    filter: MapFilterState,
    onFilterChange: (MapFilterState) -> Unit,
    onSelectNode: (String) -> Unit,
    onOpenNodeDetail: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val hw = LocalHardwareColors.current

    val filteredNodes = remember(allNodes, progressMap, filter) {
        allNodes.filter { node ->
            val p = progressMap[node.id]
            val matchesQuery = filter.query.isBlank() ||
                node.id.contains(filter.query, ignoreCase = true) ||
                node.title.contains(filter.query, ignoreCase = true)
            val matchesDomain = filter.selectedDomainId == null || node.domainId == filter.selectedDomainId
            val matchesTier = filter.selectedTier == null || node.tier == filter.selectedTier
            val matchesStatus = when (filter.statusFilter) {
                "UNTESTED" -> (p?.mastery ?: MasteryLevel.UNTESTED) == MasteryLevel.UNTESTED
                "CALIBRATED" -> p?.mastery?.isCalibrated == true
                "BLOCKING" -> p?.isBlockingGap == true
                "FALSE_KNOWN" -> p?.isFalseKnown == true
                else -> true
            }
            matchesQuery && matchesDomain && matchesTier && matchesStatus
        }
    }

    val activeFocusNode = remember(filteredNodes, allNodes, focusedNodeId) {
        filteredNodes.firstOrNull { it.id == focusedNodeId }
            ?: filteredNodes.firstOrNull()
            ?: allNodes.firstOrNull { it.id == focusedNodeId }
            ?: allNodes.firstOrNull()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(OledPitchBlack),
    ) {
        if (filter.isListMode) {
            CompactNodeListView(
                nodes = filteredNodes,
                progressMap = progressMap,
                selectedNodeId = activeFocusNode?.id,
                onNodeClick = {
                    onSelectNode(it)
                    onOpenNodeDetail(it)
                },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 104.dp, bottom = 148.dp),
            )
        } else {
            // Full-bleed recessed pitch-black OLED Fractal Tree Map with Auto-Focus & Level Rings
            FractalTreeCanvasView(
                allNodes = if (filter.selectedDomainId == null && filter.selectedTier == null && filter.statusFilter == null) {
                    allNodes
                } else {
                    filteredNodes.ifEmpty { allNodes }
                },
                bridges = bridges,
                progressMap = progressMap,
                focusedNodeId = activeFocusNode?.id ?: "F1.4",
                onNodeTap = onSelectNode,
                modifier = Modifier.fillMaxSize(),
            )
        }

        // Top floating hardware HUD: search + Map/List toggle + icon-coded filter chips
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
                .background(OledPitchBlack.copy(alpha = 0.86f))
                .padding(top = 12.dp, bottom = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp),
                    shape = CircleShape,
                    color = Color(0xFF15171C),
                    border = BorderStroke(1.dp, Color(0xFF2B2E36)),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "搜索",
                            tint = OledTextMuted,
                            modifier = Modifier.size(18.dp),
                        )
                        Box(modifier = Modifier.weight(1f)) {
                            if (filter.query.isEmpty()) {
                                Text(
                                    text = "搜索节点 ID / 物理概念...",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = OledTextMuted,
                                )
                            }
                            BasicTextField(
                                value = filter.query,
                                onValueChange = { q ->
                                    onFilterChange(filter.copy(query = q))
                                    val exact = allNodes.firstOrNull {
                                        it.id.equals(q.trim(), ignoreCase = true)
                                    } ?: allNodes.firstOrNull {
                                        q.length >= 2 && it.title.contains(q.trim(), ignoreCase = true)
                                    }
                                    if (exact != null) onSelectNode(exact.id)
                                },
                                singleLine = true,
                                textStyle = TextStyle(
                                    color = OledTextPrimary,
                                    fontSize = 13.sp,
                                    fontFamily = FontFamily.Monospace,
                                ),
                                cursorBrush = SolidColor(OledSignalRed),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                        if (filter.query.isNotEmpty()) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "清除",
                                tint = OledTextMuted,
                                modifier = Modifier
                                    .size(16.dp)
                                    .clickable { onFilterChange(filter.copy(query = "")) },
                            )
                        }
                    }
                }

                // Map / List toggle capsule
                Surface(
                    shape = CircleShape,
                    color = Color(0xFF15171C),
                    border = BorderStroke(1.dp, Color(0xFF2B2E36)),
                ) {
                    Row(modifier = Modifier.padding(3.dp)) {
                        ToggleIconButton(
                            selected = !filter.isListMode,
                            icon = Icons.Rounded.Hub,
                            contentDescription = "分形地图",
                            onClick = { onFilterChange(filter.copy(isListMode = false)) },
                        )
                        ToggleIconButton(
                            selected = filter.isListMode,
                            icon = Icons.AutoMirrored.Rounded.FormatListBulleted,
                            contentDescription = "列表模式",
                            onClick = { onFilterChange(filter.copy(isListMode = true)) },
                        )
                    }
                }
            }

            // Icon-coded filter chips (equal status for all 7 domains)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OledFilterChip(
                    label = "全部",
                    selected = filter.selectedDomainId == null && filter.selectedTier == null && filter.statusFilter == null,
                    onClick = {
                        onFilterChange(
                            filter.copy(selectedDomainId = null, selectedTier = null, statusFilter = null)
                        )
                    },
                )
                OledFilterChip(
                    label = "核心",
                    selected = filter.selectedTier == "core",
                    accentDot = true,
                    onClick = {
                        onFilterChange(filter.copy(selectedTier = if (filter.selectedTier == "core") null else "core"))
                    },
                )
                OledFilterChip(
                    label = "分支",
                    selected = filter.selectedTier == "branch",
                    onClick = {
                        onFilterChange(filter.copy(selectedTier = if (filter.selectedTier == "branch") null else "branch"))
                    },
                )
                OledFilterChip(
                    label = "跨界",
                    selected = filter.selectedTier == "interface",
                    onClick = {
                        onFilterChange(filter.copy(selectedTier = if (filter.selectedTier == "interface") null else "interface"))
                    },
                )
                OledFilterChip(
                    label = "P0 阻塞",
                    selected = filter.statusFilter == "BLOCKING",
                    accentDot = true,
                    onClick = {
                        onFilterChange(filter.copy(statusFilter = if (filter.statusFilter == "BLOCKING") null else "BLOCKING"))
                    },
                )
                OledFilterChip(
                    label = "伪熟练",
                    selected = filter.statusFilter == "FALSE_KNOWN",
                    accentDot = true,
                    onClick = {
                        onFilterChange(filter.copy(statusFilter = if (filter.statusFilter == "FALSE_KNOWN") null else "FALSE_KNOWN"))
                    },
                )
                for (domain in domains.sortedBy { it.order }) {
                    OledFilterChip(
                        label = domain.prefix,
                        selected = filter.selectedDomainId == domain.id,
                        onClick = {
                            val next = if (filter.selectedDomainId == domain.id) null else domain.id
                            onFilterChange(filter.copy(selectedDomainId = next))
                            if (next != null) {
                                allNodes.firstOrNull { it.domainId == next }?.let { onSelectNode(it.id) }
                            }
                        },
                    )
                }
            }
        }

        // Graphic-only Level Ring Legend (top-left below HUD)
        if (!filter.isListMode) {
            Surface(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 12.dp, top = 112.dp),
                shape = RoundedCornerShape(8.dp),
                color = OledPitchBlack.copy(alpha = 0.85f),
                border = BorderStroke(1.dp, Color(0xFF23262D)),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    listOf(
                        MasteryLevel.UNTESTED,
                        MasteryLevel.L1,
                        MasteryLevel.L2,
                        MasteryLevel.L3,
                        MasteryLevel.L4,
                    ).forEach { lv ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp),
                        ) {
                            MasteryLevelRing(level = lv, size = 12.dp, strokeWidth = 1.6.dp, onOled = true)
                            Text(
                                text = lv.shortLabel,
                                style = MaterialTheme.typography.labelSmall,
                                fontSize = 9.sp,
                                color = OledTextMuted,
                            )
                        }
                    }
                }
            }
        }

        // Floating Selected-Node Inspect Capsule directly above bottom nav bar
        if (activeFocusNode != null) {
            val p = progressMap[activeFocusNode.id]
            val mastery = p?.mastery ?: MasteryLevel.UNTESTED
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .padding(start = 14.dp, end = 14.dp, bottom = 84.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .clickable { onOpenNodeDetail(activeFocusNode.id) },
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFF15171C).copy(alpha = 0.96f),
                border = BorderStroke(1.dp, if (p?.isBlockingGap == true) OledSignalRed else Color(0xFF2E323B)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        MasteryLevelRing(
                            level = mastery,
                            size = 42.dp,
                            strokeWidth = 3.dp,
                            onOled = true,
                        )
                        Text(
                            text = mastery.shortLabel,
                            style = MaterialTheme.typography.labelSmall,
                            fontSize = 9.sp,
                            color = if (mastery == MasteryLevel.L1) OledSignalRed else OledTextPrimary,
                        )
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = activeFocusNode.id,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = OledSignalRed,
                            )
                            Text(
                                text = "←${activeFocusNode.prerequisites.size} · ${activeFocusNode.unlocks.size}→",
                                style = MaterialTheme.typography.labelSmall,
                                color = OledTextMuted,
                                fontSize = 10.sp,
                            )
                        }
                        Text(
                            text = activeFocusNode.title,
                            style = MaterialTheme.typography.titleSmall,
                            color = OledTextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        MasteryDotStrip(level = mastery, onOled = true)
                    }
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(OledSignalRed),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "打开详情",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FractalTreeCanvasView(
    allNodes: List<PhysicsNode>,
    bridges: List<ConceptualBridge>,
    progressMap: Map<String, NodeProgress>,
    focusedNodeId: String,
    onNodeTap: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val scene = remember(allNodes, bridges, focusedNodeId) {
        FractalTreeLayout.compute(
            nodes = allNodes,
            bridges = bridges,
            focusedNodeId = focusedNodeId,
            maxDepth = 3,
            maxPrimaryBranches = 10,
            maxChildrenPerBranch = 3,
            baseRadius = 118f,
        )
    }
    val placementMap = remember(scene) { scene.placements.associateBy { it.node.id } }

    var panOffset by remember { mutableStateOf(Offset.Zero) }
    var targetZoom by remember { mutableFloatStateOf(1.1f) }
    var autoFocusEnabled by remember { mutableStateOf(true) }
    var canvasSize by remember { mutableStateOf(IntSize.Zero) }

    // Smoothly auto-focus back to center whenever the selected node changes
    LaunchedEffect(focusedNodeId) {
        panOffset = Offset.Zero
        autoFocusEnabled = true
    }

    val animatedPan by animateOffsetAsState(
        targetValue = panOffset,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "fractalPan",
    )
    val animatedZoom by animateFloatAsState(
        targetValue = targetZoom,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "fractalZoom",
    )
    val textMeasurer = rememberTextMeasurer()

    Box(modifier = modifier) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .onSizeChanged { canvasSize = it }
                .pointerInput(scene.focusedNodeId) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        autoFocusEnabled = false
                        targetZoom = (targetZoom * zoom).coerceIn(0.45f, 2.8f)
                        panOffset += pan
                    }
                }
                .pointerInput(scene, animatedPan, animatedZoom, canvasSize) {
                    detectTapGestures { tapPos ->
                        val cx = canvasSize.width / 2f + animatedPan.x - 16.dp.toPx()
                        val cy = canvasSize.height / 2f + animatedPan.y - 16.dp.toPx()
                        val hit = scene.placements.minByOrNull { p ->
                            val sx = cx + p.x * animatedZoom * density
                            val sy = cy + p.y * animatedZoom * density
                            val dx = tapPos.x - sx
                            val dy = tapPos.y - sy
                            dx * dx + dy * dy
                        }
                        if (hit != null) {
                            val sx = cx + hit.x * animatedZoom * density
                            val sy = cy + hit.y * animatedZoom * density
                            val dx = tapPos.x - sx
                            val dy = tapPos.y - sy
                            val hitRadius = (30f * hit.scale.coerceAtLeast(0.6f) * animatedZoom * density).coerceAtLeast(28.dp.toPx())
                            if (dx * dx + dy * dy <= hitRadius * hitRadius) {
                                onNodeTap(hit.node.id)
                            }
                        }
                    }
                },
        ) {
            val w = size.width
            val h = size.height
            val cx = w / 2f + animatedPan.x - 16.dp.toPx()
            val cy = h / 2f + animatedPan.y - 16.dp.toPx()
            val scaleUnit = animatedZoom * density

            // 1. Subtle dot-matrix coordinate grid
            val gridStep = 22.dp.toPx()
            var gy = (cy % gridStep + gridStep) % gridStep
            while (gy < h) {
                var gx = (cx % gridStep + gridStep) % gridStep
                while (gx < w) {
                    drawCircle(OledGridDot, 0.9.dp.toPx(), Offset(gx, gy))
                    gx += gridStep
                }
                gy += gridStep
            }

            // 2. Concentric subtle fractal range rings around auto-focused origin
            for (ringIdx in 1..3) {
                val r = 118f * ringIdx * 0.92f * scaleUnit
                drawCircle(
                    color = OledArcDim.copy(alpha = 0.24f),
                    radius = r,
                    center = Offset(cx, cy),
                    style = Stroke(
                        width = 0.8.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(4.dp.toPx(), 6.dp.toPx())),
                    ),
                )
            }

            // 3. Edges: recursive fractal twigs & dashed cross-domain bridge arcs
            for (edge in scene.edges) {
                val from = placementMap[edge.fromId] ?: continue
                val to = placementMap[edge.toId] ?: continue
                val p1 = Offset(cx + from.x * scaleUnit, cy + from.y * scaleUnit)
                val p2 = Offset(cx + to.x * scaleUnit, cy + to.y * scaleUnit)

                when (edge.kind) {
                    FractalEdgeKind.PREREQUISITE -> {
                        drawLine(
                            color = OledSignalRed.copy(alpha = 0.72f),
                            start = p1,
                            end = p2,
                            strokeWidth = 1.6.dp.toPx(),
                        )
                    }

                    FractalEdgeKind.UNLOCK -> {
                        drawLine(
                            color = OledTextPrimary.copy(alpha = 0.65f),
                            start = p1,
                            end = p2,
                            strokeWidth = 1.4.dp.toPx(),
                        )
                    }

                    FractalEdgeKind.SUB_BRANCH -> {
                        val alpha = ((from.alpha + to.alpha) / 2f) * 0.45f
                        drawLine(
                            color = OledTextMuted.copy(alpha = alpha),
                            start = p1,
                            end = p2,
                            strokeWidth = 1.0.dp.toPx(),
                        )
                    }

                    FractalEdgeKind.CONCEPTUAL_BRIDGE -> {
                        val mid = Offset((p1.x + p2.x) / 2f, (p1.y + p2.y) / 2f - 28.dp.toPx())
                        val arcPath = Path().apply {
                            moveTo(p1.x, p1.y)
                            quadraticTo(mid.x, mid.y, p2.x, p2.y)
                        }
                        drawPath(
                            path = arcPath,
                            color = OledSignalRed.copy(alpha = 0.36f),
                            style = Stroke(
                                width = 1.dp.toPx(),
                                pathEffect = PathEffect.dashPathEffect(floatArrayOf(5.dp.toPx(), 5.dp.toPx())),
                            ),
                        )
                    }
                }
            }

            // 4. Optical auto-focus crosshair reticle on center node
            val reticleRad = 44.dp.toPx() * animatedZoom.coerceIn(0.8f, 1.4f)
            drawCircle(
                color = OledSignalRed.copy(alpha = 0.38f),
                radius = reticleRad,
                center = Offset(cx, cy),
                style = Stroke(width = 1.dp.toPx()),
            )
            val tick = 10.dp.toPx()
            drawLine(OledSignalRed, Offset(cx - reticleRad - tick, cy), Offset(cx - reticleRad + 4.dp.toPx(), cy), 1.3.dp.toPx())
            drawLine(OledSignalRed, Offset(cx + reticleRad - 4.dp.toPx(), cy), Offset(cx + reticleRad + tick, cy), 1.3.dp.toPx())
            drawLine(OledSignalRed, Offset(cx, cy - reticleRad - tick), Offset(cx, cy - reticleRad + 4.dp.toPx()), 1.3.dp.toPx())
            drawLine(OledSignalRed, Offset(cx, cy + reticleRad - 4.dp.toPx()), Offset(cx, cy + reticleRad + tick), 1.3.dp.toPx())

            // 5. Fractal tree nodes — EVERY node surrounded by its 4-quadrant Level Ring!
            for (p in scene.placements.sortedByDescending { it.hop }) {
                val center = Offset(cx + p.x * scaleUnit, cy + p.y * scaleUnit)
                val isFocus = p.hop == 0
                val ringRadius = (27f * p.scale * scaleUnit).coerceIn(10.dp.toPx(), 38.dp.toPx())
                val coreRadius = ringRadius * 0.78f
                val nodeProg = progressMap[p.node.id]
                val mastery = nodeProg?.mastery ?: MasteryLevel.UNTESTED

                drawCircle(
                    color = OledPitchBlack,
                    radius = ringRadius + 2.dp.toPx(),
                    center = center,
                )
                drawCircle(
                    color = if (isFocus) Color(0xFF1C1414) else Color(0xFF121419).copy(alpha = p.alpha),
                    radius = coreRadius,
                    center = center,
                )

                val strokePx = if (isFocus) 3.2.dp.toPx() else (2.2.dp.toPx() * p.scale).coerceAtLeast(1.3.dp.toPx())
                drawMasteryLevelRing(
                    center = center,
                    radius = ringRadius,
                    strokePx = strokePx,
                    level = if (isFocus && mastery == MasteryLevel.UNTESTED) MasteryLevel.L1 else mastery,
                    signalRed = OledSignalRed.copy(alpha = p.alpha),
                    bright = OledTextPrimary.copy(alpha = p.alpha),
                    dim = OledArcDim.copy(alpha = p.alpha),
                )

                if (nodeProg?.isBlockingGap == true) {
                    drawCircle(
                        color = OledSignalRed,
                        radius = 3.2.dp.toPx(),
                        center = Offset(center.x + ringRadius * 0.7f, center.y - ringRadius * 0.7f),
                    )
                }

                // Node ID label
                if (p.hop <= 2 || animatedZoom >= 1.3f) {
                    val fontSp = if (isFocus) 11.sp else if (p.hop == 1) 9.sp else 7.5.sp
                    val measured = textMeasurer.measure(
                        text = p.node.id,
                        style = TextStyle(
                            color = (if (isFocus) OledTextPrimary else OledTextPrimary.copy(alpha = p.alpha)),
                            fontSize = fontSp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = if (isFocus) FontWeight.Bold else FontWeight.Medium,
                        ),
                    )
                    drawText(
                        textLayoutResult = measured,
                        topLeft = Offset(
                            center.x - measured.size.width / 2f,
                            center.y - measured.size.height / 2f,
                        ),
                    )
                }
            }
        }

        // Right-side optical zoom / recenter / AUTO-FOCUS HUD
        Column(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Surface(
                shape = CircleShape,
                color = Color(0xFF15171C).copy(alpha = 0.9f),
                border = BorderStroke(1.dp, if (autoFocusEnabled) OledSignalRed else Color(0xFF2B2E36)),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    LedDot(active = autoFocusEnabled, size = 5.dp, activeColor = OledSignalRed)
                    Text(
                        text = "AF",
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 9.sp,
                        color = OledTextPrimary,
                    )
                }
            }
            MapControlButton(Icons.Rounded.Add, "放大") {
                targetZoom = (targetZoom * 1.25f).coerceAtMost(2.8f)
            }
            MapControlButton(Icons.Rounded.Remove, "缩小") {
                targetZoom = (targetZoom / 1.25f).coerceAtLeast(0.45f)
            }
            MapControlButton(Icons.Rounded.CenterFocusStrong, "自动聚焦") {
                panOffset = Offset.Zero
                targetZoom = 1.1f
                autoFocusEnabled = true
            }
            Surface(
                shape = RoundedCornerShape(4.dp),
                color = OledPitchBlack.copy(alpha = 0.85f),
                border = BorderStroke(1.dp, Color(0xFF23262D)),
            ) {
                Text(
                    text = "${"%.1f".format(targetZoom)}x\n${allNodes.size}",
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 9.sp,
                    color = OledTextMuted,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
                )
            }
        }
    }
}

@Composable
private fun MapControlButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .size(36.dp)
            .clip(CircleShape)
            .clickable(onClick = onClick),
        shape = CircleShape,
        color = Color(0xFF15171C).copy(alpha = 0.92f),
        border = BorderStroke(1.dp, Color(0xFF2B2E36)),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = OledTextPrimary,
                modifier = Modifier.size(18.dp),
            )
        }
    }
}

@Composable
private fun ToggleIconButton(
    selected: Boolean,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(if (selected) OledSignalRed else Color.Transparent)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = if (selected) Color.White else OledTextMuted,
            modifier = Modifier.size(16.dp),
        )
    }
}

@Composable
private fun OledFilterChip(
    label: String,
    selected: Boolean,
    accentDot: Boolean = false,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .clip(CircleShape)
            .clickable(onClick = onClick),
        shape = CircleShape,
        color = if (selected) Color(0xFF242830) else Color(0xFF121418),
        border = BorderStroke(1.dp, if (selected) OledSignalRed else Color(0xFF2B2E36)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            if (accentDot || selected) {
                LedDot(
                    active = selected || accentDot,
                    size = 5.dp,
                    activeColor = OledSignalRed,
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = if (selected) OledTextPrimary else OledTextMuted,
            )
        }
    }
}

@Composable
private fun CompactNodeListView(
    nodes: List<PhysicsNode>,
    progressMap: Map<String, NodeProgress>,
    selectedNodeId: String?,
    onNodeClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        items(nodes, key = { it.id }) { node ->
            val p = progressMap[node.id]
            val lv = p?.mastery ?: MasteryLevel.UNTESTED
            val isSelected = node.id == selectedNodeId
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onNodeClick(node.id) },
                shape = RoundedCornerShape(8.dp),
                color = if (isSelected) Color(0xFF1C1F26) else Color(0xFF121418),
                border = BorderStroke(1.dp, if (isSelected) OledSignalRed else Color(0xFF23262D)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    MasteryLevelRing(level = lv, size = 26.dp, strokeWidth = 2.2.dp, onOled = true)
                    Text(
                        text = node.id,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isSelected) OledSignalRed else OledTextPrimary,
                        modifier = Modifier.width(56.dp),
                    )
                    Text(
                        text = node.title,
                        style = MaterialTheme.typography.bodySmall,
                        color = OledTextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        text = "←${node.prerequisites.size}·${node.unlocks.size}→",
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 10.sp,
                        color = OledTextMuted,
                    )
                }
            }
        }
    }
}
