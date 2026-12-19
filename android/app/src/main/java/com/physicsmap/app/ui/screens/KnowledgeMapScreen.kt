package com.physicsmap.app.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.FormatListBulleted
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Hub
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.physicsmap.app.data.model.MasteryLevel
import com.physicsmap.app.data.model.NodeProgress
import com.physicsmap.app.data.model.PhysicsDomain
import com.physicsmap.app.data.model.PhysicsModule
import com.physicsmap.app.data.model.PhysicsNode
import com.physicsmap.app.ui.ListDetailLayout
import com.physicsmap.app.ui.PaneSplit
import com.physicsmap.app.ui.components.LedDot
import com.physicsmap.app.ui.components.MasteryDotStrip
import com.physicsmap.app.ui.components.MasteryLevelRing
import com.physicsmap.app.ui.theme.LocalHardwareColors

data class MapFilterState(
    val query: String = "",
    val selectedDomainId: String? = null,
    val selectedTier: String? = null, // "core", "branch", "interface"
    val statusFilter: String? = null, // "UNTESTED", "CALIBRATED", "BLOCKING", "FALSE_KNOWN"
    val isListMode: Boolean = false,
    val selectedModuleId: String? = null,
) : java.io.Serializable

@Composable
internal fun KnowledgeMapScreen(
    domains: List<PhysicsDomain>,
    modules: List<PhysicsModule>,
    allNodes: List<PhysicsNode>,
    progressMap: Map<String, NodeProgress>,
    focusedNodeId: String,
    filter: MapFilterState,
    onFilterChange: (MapFilterState) -> Unit,
    onSelectNode: (String) -> Unit,
    onOpenNodeDetail: (String) -> Unit,
    split: PaneSplit?,
    readingPath: List<String>,
    onCloseNode: () -> Unit,
    detail: @Composable (PhysicsNode, (() -> Unit)?) -> Unit,
    modifier: Modifier = Modifier,
    onShowDomains: (Boolean) -> Unit = {},
) {
    val hw = LocalHardwareColors.current
    // The interactive map needs every domain for the return stroke, even while a module tree is open.
    val listDomainId = filter.selectedDomainId.takeIf { filter.isListMode }
    val mapNodes = remember(
        allNodes, progressMap, listDomainId, filter.selectedModuleId, filter.selectedTier, filter.statusFilter,
    ) {
        allNodes.filter { node ->
            val p = progressMap[node.id]
            val matchesDomain = listDomainId == null || node.domainId == listDomainId
            val matchesTier = filter.selectedTier == null || node.tier == filter.selectedTier
            val matchesStatus = when (filter.statusFilter) {
                "UNTESTED" -> (p?.mastery ?: MasteryLevel.UNTESTED) == MasteryLevel.UNTESTED
                "CALIBRATED" -> p?.mastery?.isCalibrated == true
                "BLOCKING" -> p?.isBlockingGap == true
                "FALSE_KNOWN" -> p?.isFalseKnown == true
                else -> true
            }
            matchesDomain && matchesTier && matchesStatus &&
                (filter.selectedModuleId == null || filter.selectedModuleId == node.moduleId)
        }
    }

    val filteredNodes = remember(mapNodes, filter.query) {
        val query = filter.query.trim()
        if (query.isEmpty()) mapNodes else mapNodes.filter {
            it.id.contains(query, ignoreCase = true) || it.title.contains(query, ignoreCase = true)
        }
    }
    val activeFocusNode = filteredNodes.firstOrNull { it.id == focusedNodeId } ?: filteredNodes.firstOrNull()
    val domain = domains.firstOrNull { it.id == filter.selectedDomainId }
    val moduleId = filter.selectedModuleId
    val module = modules.firstOrNull { it.id == moduleId }
    var focusSearch by remember { mutableStateOf(false) }

    fun up() {
        onFilterChange(
            when {
                moduleId != null -> filter.copy(isListMode = false, selectedModuleId = null)
                filter.isListMode -> MapFilterState(selectedDomainId = filter.selectedDomainId)
                else -> filter.copy(selectedDomainId = null)
            }
        )
    }
    if (!filter.isListMode) {
        MapOverview(
            domain = domain,
            domains = domains,
            modules = modules,
            nodes = mapNodes,
            progress = progressMap,
            onShowDomains = onShowDomains,
            onUp = ::up,
            onEnter = { group ->
                onFilterChange(
                    if (domain == null) filter.copy(selectedDomainId = group.id)
                    else filter.copy(selectedModuleId = group.id, isListMode = true)
                )
            },
            onShowList = { requestSearch ->
                focusSearch = requestSearch
                onFilterChange(filter.copy(isListMode = true))
            },
            modifier = modifier.fillMaxSize().background(hw.chassisBackground),
        )
        return
    }

    val opened = readingPath.lastOrNull()?.let { id -> allNodes.firstOrNull { it.id == id } }
    // Do not highlight a different result if editing a flag removes the open node
    // from a filtered list. The detail stays readable until the user chooses another.
    val selectedId = readingPath.firstOrNull() ?: activeFocusNode?.id
    LaunchedEffect(selectedId) {
        if (selectedId != null && selectedId != focusedNodeId) onSelectNode(selectedId)
    }
    val visible = opened ?: activeFocusNode.takeIf { split != null }
    val backInDetail = opened != null && (split == null || readingPath.size > 1)
    BackHandler { if (backInDetail) onCloseNode() else up() }
    val focusManager = LocalFocusManager.current
    fun read(id: String) {
        focusManager.clearFocus()
        onOpenNodeDetail(id)
    }

    // The directory and each detail keep their own scroll positions across pane changes.
    val pages = rememberSaveableStateHolder()
    var savedNodes by rememberSaveable { mutableStateOf(emptyList<String>()) }
    LaunchedEffect(visible?.id, readingPath) {
        // Search previews and replaced branches should not accumulate in the saved state.
        val keep = readingPath.ifEmpty { listOfNotNull(visible?.id) }
        savedNodes.filterNot { it in keep }.forEach { pages.removeState("node/$it") }
        savedNodes = keep
    }
    ListDetailLayout(
        split, showDetail = opened != null, modifier = modifier,
        list = {
            pages.SaveableStateProvider("directory") {
                Column(Modifier.fillMaxSize()) {
                    if (moduleId != null) {
                        MapHeader(module?.title ?: moduleId, "返回模块", onUp = ::up)
                    } else {
                        val search = remember { FocusRequester() }
                        LaunchedEffect(focusSearch) {
                            if (focusSearch) {
                                search.requestFocus()
                                focusSearch = false
                            }
                        }
                        MapFilters(filter, domains, mapNodes, search, onFilterChange, onSelectNode, ::up)
                    }
                    if (filteredNodes.isEmpty()) {
                        Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                            Text("没有匹配的节点", color = hw.inkMuted, style = MaterialTheme.typography.bodySmall)
                        }
                    } else {
                        CompactNodeListView(
                            nodes = filteredNodes,
                            progressMap = progressMap,
                            selectedNodeId = selectedId,
                            onNodeClick = ::read,
                            modifier = Modifier.fillMaxWidth().weight(1f),
                        )
                    }
                    if (split == null && moduleId == null && activeFocusNode != null) {
                        NodePreview(activeFocusNode, progressMap[activeFocusNode.id]) { read(activeFocusNode.id) }
                    }
                }
            }
        },
    ) {
        if (visible != null) {
            val preview = opened == null
            pages.SaveableStateProvider("node/${visible.id}") {
                Box(
                    Modifier.widthIn(max = 720.dp).fillMaxSize().pointerInput(visible.id, preview) {
                        // Touching the preview to read or scroll is an explicit choice too.
                        if (preview) {
                            awaitPointerEventScope { awaitFirstDown(false, PointerEventPass.Initial) }
                            read(visible.id)
                        }
                    },
                ) {
                    detail(visible, onCloseNode.takeIf { backInDetail })
                }
            }
        } else {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Icon(Icons.Rounded.Search, contentDescription = null, tint = hw.hairline, modifier = Modifier.size(48.dp))
            }
        }
    }
}

@Composable
private fun MapFilters(
    filter: MapFilterState,
    domains: List<PhysicsDomain>,
    mapNodes: List<PhysicsNode>,
    search: FocusRequester,
    onFilterChange: (MapFilterState) -> Unit,
    onSelectNode: (String) -> Unit,
    onUp: () -> Unit,
) {
    val hw = LocalHardwareColors.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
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
                color = hw.moduleSurface,
                border = BorderStroke(1.dp, hw.hairline),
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
                        tint = hw.inkMuted,
                        modifier = Modifier.size(18.dp),
                    )
                    Box(modifier = Modifier.weight(1f)) {
                        if (filter.query.isEmpty()) {
                            Text(
                                text = "搜索节点 ID / 物理概念...",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = MaterialTheme.typography.bodySmall,
                                color = hw.inkMuted,
                            )
                        }
                        BasicTextField(
                            value = filter.query,
                            onValueChange = { q ->
                                onFilterChange(filter.copy(query = q))
                                val exact = mapNodes.firstOrNull {
                                    it.id.equals(q.trim(), ignoreCase = true)
                                } ?: mapNodes.firstOrNull {
                                    q.length >= 2 && it.title.contains(q.trim(), ignoreCase = true)
                                }
                                if (exact != null) onSelectNode(exact.id)
                            },
                            singleLine = true,
                            textStyle = TextStyle(
                                color = hw.inkPrimary,
                                fontSize = 13.sp,
                                fontFamily = FontFamily.Monospace,
                            ),
                            cursorBrush = SolidColor(hw.signalRed),
                            modifier = Modifier.fillMaxWidth().focusRequester(search),
                        )
                    }
                    if (filter.query.isNotEmpty()) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "清除",
                            tint = hw.inkMuted,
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
                color = hw.moduleSurface,
                border = BorderStroke(1.dp, hw.hairline),
            ) {
                Row(modifier = Modifier.padding(3.dp)) {
                    ToggleIconButton(
                        selected = false,
                        icon = Icons.Rounded.Hub,
                        contentDescription = "知识图谱",
                        onClick = onUp,
                    )
                    ToggleIconButton(
                        selected = true,
                        icon = Icons.AutoMirrored.Rounded.FormatListBulleted,
                        contentDescription = "列表模式",
                        onClick = { search.requestFocus() },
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
            MapFilterChip(
                label = "全部",
                selected = filter.selectedDomainId == null && filter.selectedTier == null && filter.statusFilter == null,
                onClick = { onFilterChange(MapFilterState(isListMode = filter.isListMode)) },
            )
            MapFilterChip(
                label = "核心",
                selected = filter.selectedTier == "core",
                accentDot = true,
                onClick = {
                    onFilterChange(filter.copy(selectedTier = if (filter.selectedTier == "core") null else "core"))
                },
            )
            MapFilterChip(
                label = "分支",
                selected = filter.selectedTier == "branch",
                onClick = {
                    onFilterChange(filter.copy(selectedTier = if (filter.selectedTier == "branch") null else "branch"))
                },
            )
            MapFilterChip(
                label = "跨界",
                selected = filter.selectedTier == "interface",
                onClick = {
                    onFilterChange(filter.copy(selectedTier = if (filter.selectedTier == "interface") null else "interface"))
                },
            )
            MapFilterChip(
                label = "P0 阻塞",
                selected = filter.statusFilter == "BLOCKING",
                accentDot = true,
                onClick = {
                    onFilterChange(filter.copy(statusFilter = if (filter.statusFilter == "BLOCKING") null else "BLOCKING"))
                },
            )
            MapFilterChip(
                label = "伪熟练",
                selected = filter.statusFilter == "FALSE_KNOWN",
                accentDot = true,
                onClick = {
                    onFilterChange(filter.copy(statusFilter = if (filter.statusFilter == "FALSE_KNOWN") null else "FALSE_KNOWN"))
                },
            )
            for (domain in domains.sortedBy { it.order }) {
                MapFilterChip(
                    label = domain.prefix,
                    selected = filter.selectedDomainId == domain.id,
                    onClick = {
                        val next = if (filter.selectedDomainId == domain.id) null else domain.id
                        onFilterChange(filter.copy(selectedDomainId = next, selectedModuleId = null, query = ""))
                    },
                )
            }
        }
    }
}

@Composable
private fun NodePreview(node: PhysicsNode, progress: NodeProgress?, onClick: () -> Unit) {
    val hw = LocalHardwareColors.current
    val mastery = progress?.mastery ?: MasteryLevel.UNTESTED
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp)
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = hw.moduleSurface.copy(alpha = 0.96f),
        border = BorderStroke(1.dp, if (progress?.isBlockingGap == true) hw.signalRed else hw.hairline),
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
                    onOled = false,
                )
                Text(
                    text = mastery.shortLabel,
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 9.sp,
                    color = if (mastery == MasteryLevel.L1) hw.signalRed else hw.inkPrimary,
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
                        text = node.id,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = hw.signalRed,
                    )
                    Text(
                        text = "←${node.prerequisites.size} · ${node.unlocks.size}→",
                        style = MaterialTheme.typography.labelSmall,
                        color = hw.inkMuted,
                        fontSize = 10.sp,
                    )
                }
                Text(
                    text = node.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = hw.inkPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                MasteryDotStrip(level = mastery)
            }
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(hw.signalRed),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "打开详情",
                    tint = MaterialTheme.colorScheme.onTertiary,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}

@Composable
internal fun MapHeader(title: String, backLabel: String, modifier: Modifier = Modifier, onUp: () -> Unit) {
    val hw = LocalHardwareColors.current
    Row(
        modifier = modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier.size(48.dp).clip(CircleShape).clickable(onClick = onUp),
            contentAlignment = Alignment.Center,
        ) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = backLabel, tint = hw.inkPrimary)
        }
        Text(
            title,
            color = hw.inkPrimary,
            style = MaterialTheme.typography.titleMedium,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(end = 12.dp),
        )
    }
}

@Composable
private fun ToggleIconButton(
    selected: Boolean,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
) {
    val hw = LocalHardwareColors.current
    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(if (selected) hw.signalRed else Color.Transparent)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = if (selected) MaterialTheme.colorScheme.onTertiary else hw.inkMuted,
            modifier = Modifier.size(16.dp),
        )
    }
}

@Composable
private fun MapFilterChip(
    label: String,
    selected: Boolean,
    accentDot: Boolean = false,
    onClick: () -> Unit,
) {
    val hw = LocalHardwareColors.current
    Surface(
        modifier = Modifier
            .clip(CircleShape)
            .clickable(onClick = onClick),
        shape = CircleShape,
        color = if (selected) hw.moduleAltSurface else hw.moduleSurface,
        border = BorderStroke(1.dp, if (selected) hw.signalRed else hw.hairline),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            if (accentDot || selected) {
                LedDot(active = true, size = 5.dp)
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = if (selected) hw.inkPrimary else hw.inkMuted,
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
    val hw = LocalHardwareColors.current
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
                color = if (isSelected) hw.moduleAltSurface else hw.moduleSurface,
                border = BorderStroke(1.dp, if (isSelected) hw.signalRed else hw.hairline),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    MasteryLevelRing(level = lv, size = 26.dp, strokeWidth = 2.2.dp, onOled = false)
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = node.title,
                            style = MaterialTheme.typography.titleSmall,
                            color = hw.inkPrimary,
                        )
                        Text(
                            text = "${node.id}  ·  ${lv.shortLabel}",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isSelected) hw.signalRed else hw.inkMuted,
                        )
                    }
                    Icon(
                        Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = hw.inkMuted,
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
        }
    }
}
