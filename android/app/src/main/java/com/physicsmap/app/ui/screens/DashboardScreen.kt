package com.physicsmap.app.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SyncProblem
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.physicsmap.app.data.model.DashboardMetrics
import com.physicsmap.app.data.model.DomainStats
import com.physicsmap.app.data.model.MasteryLevel
import com.physicsmap.app.ui.components.DomainPhysicsEmblem
import com.physicsmap.app.ui.components.HardwareCard
import com.physicsmap.app.ui.components.LedDot
import com.physicsmap.app.ui.components.OledBay
import com.physicsmap.app.ui.components.SegmentedLedMeter
import com.physicsmap.app.ui.theme.LocalHardwareColors
import com.physicsmap.app.ui.theme.OledArcDim
import com.physicsmap.app.ui.theme.OledSignalRed
import com.physicsmap.app.ui.theme.OledTextMuted
import com.physicsmap.app.ui.theme.OledTextPrimary

@Composable
fun DashboardScreen(
    metrics: DashboardMetrics,
    onSearchClick: () -> Unit,
    onDomainClick: (String) -> Unit,
    onBlockingGapsClick: () -> Unit,
    onFalseKnownsClick: () -> Unit,
    modifier: Modifier = Modifier,
    onBridgesClick: () -> Unit = onSearchClick,
) {
    val hw = LocalHardwareColors.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(hw.chassisBackground),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        // Minimal hardware header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        LedDot(active = true, size = 6.dp)
                        Text(
                            text = "PKM-340 // V4.0",
                            style = MaterialTheme.typography.labelSmall,
                            color = hw.inkMuted,
                        )
                    }
                    Text(
                        text = "知识边界总览",
                        style = MaterialTheme.typography.headlineLarge,
                        color = hw.inkPrimary,
                    )
                }
                HardwareCard(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onSearchClick),
                    cornerRadius = 999.dp,
                ) {
                    IconButton(onClick = onSearchClick) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "搜索",
                            tint = hw.inkPrimary,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }
        }

        // Hero Recessed Pitch-Black OLED Telemetry Bay
        item {
            OledBay(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top,
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                LedDot(active = true, size = 6.dp, activeColor = OledSignalRed)
                                Text(
                                    text = "CALIBRATED",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = OledTextMuted,
                                )
                            }
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text(
                                    text = metrics.calibratedNodes.toString().padStart(2, '0'),
                                    style = MaterialTheme.typography.displayLarge,
                                    color = OledTextPrimary,
                                )
                                Text(
                                    text = " / ${metrics.totalNodes}",
                                    style = MaterialTheme.typography.displaySmall,
                                    color = OledTextMuted,
                                    modifier = Modifier.padding(bottom = 5.dp),
                                )
                            }
                        }

                        // Compact radial coverage gauge inside OLED bay
                        val ratio = if (metrics.totalNodes > 0) {
                            metrics.calibratedNodes.toFloat() / metrics.totalNodes.toFloat()
                        } else 0f
                        Box(
                            modifier = Modifier.size(56.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                val stroke = 4.dp.toPx()
                                val rad = (size.minDimension - stroke) / 2f
                                drawCircle(
                                    color = OledArcDim,
                                    radius = rad,
                                    style = androidx.compose.ui.graphics.drawscope.Stroke(stroke),
                                )
                                drawArc(
                                    color = if (ratio > 0f) OledSignalRed else OledTextMuted,
                                    startAngle = -90f,
                                    sweepAngle = (ratio * 360f).coerceAtLeast(if (ratio > 0f) 6f else 0f),
                                    useCenter = false,
                                    topLeft = Offset(stroke / 2f, stroke / 2f),
                                    size = Size(size.width - stroke, size.height - stroke),
                                    style = androidx.compose.ui.graphics.drawscope.Stroke(
                                        stroke,
                                        cap = androidx.compose.ui.graphics.StrokeCap.Round,
                                    ),
                                )
                            }
                            Text(
                                text = "${(ratio * 100).toInt()}%",
                                style = MaterialTheme.typography.labelSmall,
                                color = OledTextPrimary,
                            )
                        }
                    }

                    // L0–L4 discrete dot-matrix spectrum histogram (graphic-first)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Bottom,
                    ) {
                        val levels = listOf(
                            MasteryLevel.UNTESTED,
                            MasteryLevel.L0,
                            MasteryLevel.L1,
                            MasteryLevel.L2,
                            MasteryLevel.L3,
                            MasteryLevel.L4,
                        )
                        val maxCount = (metrics.levelCounts.values.maxOrNull() ?: 1).coerceAtLeast(1)
                        for (lv in levels) {
                            val count = metrics.levelCounts[lv] ?: 0
                            val litRows = if (count == 0) 0 else ((count.toFloat() / maxCount) * 6).toInt().coerceIn(1, 6)
                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(3.dp),
                            ) {
                                Text(
                                    text = "$count",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (count > 0) OledTextPrimary else OledTextMuted,
                                    fontSize = 10.sp,
                                )
                                for (row in 5 downTo 0) {
                                    val lit = row < litRows
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(4.dp)
                                            .clip(RoundedCornerShape(1.5.dp))
                                            .background(
                                                when {
                                                    !lit -> OledArcDim.copy(alpha = 0.45f)
                                                    lv == MasteryLevel.L1 -> OledSignalRed
                                                    lv == MasteryLevel.UNTESTED -> OledTextMuted
                                                    else -> OledTextPrimary
                                                }
                                            )
                                    )
                                }
                                Text(
                                    text = lv.shortLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = OledTextMuted,
                                    fontSize = 10.sp,
                                )
                            }
                        }
                    }

                    // 3-segment proportional tier bar (176 · 130 · 34)
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        ProportionalTierBar(
                            core = metrics.coreCount,
                            branch = metrics.branchCount,
                            iface = metrics.interfaceCount,
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            TierStatBadge(dotColor = OledSignalRed, count = metrics.coreCount, label = "核心")
                            TierStatBadge(dotColor = OledTextPrimary, count = metrics.branchCount, label = "分支")
                            TierStatBadge(dotColor = OledTextMuted, count = metrics.interfaceCount, label = "跨界")
                        }
                    }
                }
            }
        }

        // Twin Graphic Alert Tiles: P0 Blocking Gaps & False Knowns
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                AlertMetricTile(
                    title = "P0 阻塞",
                    count = metrics.blockingGapCount,
                    icon = Icons.Rounded.WarningAmber,
                    hasAlert = metrics.blockingGapCount > 0,
                    onClick = onBlockingGapsClick,
                    modifier = Modifier.weight(1f),
                )
                AlertMetricTile(
                    title = "伪熟练",
                    count = metrics.falseKnownCount,
                    icon = Icons.Rounded.SyncProblem,
                    hasAlert = metrics.falseKnownCount > 0,
                    onClick = onFalseKnownsClick,
                    modifier = Modifier.weight(1f),
                )
            }
        }

        // Section label for 7 strictly equal physics domains
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "七大平等物理领域",
                    style = MaterialTheme.typography.titleMedium,
                    color = hw.inkPrimary,
                )
                Text(
                    text = "7 DOMAINS · 50 MOD",
                    style = MaterialTheme.typography.labelSmall,
                    color = hw.inkMuted,
                )
            }
        }

        // 7 strictly equal domain tiles (2-column grid; last odd tile paired cleanly with compact total card)
        val stats = metrics.domainStats
        val rows = stats.chunked(2)
        items(rows.size) { rowIdx ->
            val pair = rows[rowIdx]
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                pair.forEach { ds ->
                    DomainHardwareTile(
                        stats = ds,
                        onClick = { onDomainClick(ds.domain.id) },
                        modifier = Modifier.weight(1f),
                    )
                }
                if (pair.size == 1) {
                    ConceptualBridgesTile(
                        interfaceCount = metrics.interfaceCount,
                        onClick = onBridgesClick,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        item { Spacer(modifier = Modifier.height(76.dp)) }
    }
}

@Composable
private fun ProportionalTierBar(core: Int, branch: Int, iface: Int) {
    val total = (core + branch + iface).coerceAtLeast(1).toFloat()
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(6.dp)
    ) {
        val gap = 3.dp.toPx()
        val usable = (size.width - gap * 2f).coerceAtLeast(1f)
        val wCore = usable * (core / total)
        val wBranch = usable * (branch / total)
        val wIface = usable * (iface / total)
        val r = CornerRadius(2.dp.toPx(), 2.dp.toPx())
        drawRoundRect(OledSignalRed, Offset(0f, 0f), Size(wCore, size.height), r)
        drawRoundRect(OledTextPrimary, Offset(wCore + gap, 0f), Size(wBranch, size.height), r)
        drawRoundRect(OledTextMuted, Offset(wCore + wBranch + gap * 2f, 0f), Size(wIface, size.height), r)
    }
}

@Composable
private fun TierStatBadge(dotColor: Color, count: Int, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(dotColor)
        )
        Text(
            text = "$count $label",
            style = MaterialTheme.typography.labelSmall,
            color = OledTextPrimary,
        )
    }
}

@Composable
private fun AlertMetricTile(
    title: String,
    count: Int,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    hasAlert: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val hw = LocalHardwareColors.current
    HardwareCard(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick),
        borderColor = if (hasAlert) hw.signalRed.copy(alpha = 0.65f) else hw.hairline,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                    LedDot(active = hasAlert, size = 6.dp)
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = if (hasAlert) hw.signalRed else hw.inkMuted,
                        modifier = Modifier.size(15.dp),
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = hw.inkPrimary,
                )
            }
            Text(
                text = count.toString().padStart(2, '0'),
                style = MaterialTheme.typography.displaySmall,
                color = if (hasAlert) hw.signalRed else hw.inkPrimary,
            )
        }
    }
}

@Composable
private fun DomainHardwareTile(
    stats: DomainStats,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val hw = LocalHardwareColors.current
    val filled = if (stats.totalCount > 0) {
        ((stats.calibratedCount.toFloat() / stats.totalCount) * 8).toInt().coerceIn(0, 8)
    } else 0

    HardwareCard(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                DomainPhysicsEmblem(
                    domainId = stats.domain.id,
                    size = 30.dp,
                )
                Text(
                    text = stats.domain.prefix,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = hw.inkMuted,
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = shortDomainLabel(stats.domain),
                    style = MaterialTheme.typography.titleSmall,
                    color = hw.inkPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = "${stats.calibratedCount}/${stats.totalCount}",
                    style = MaterialTheme.typography.labelMedium,
                    color = hw.inkMuted,
                )
            }
            SegmentedLedMeter(
                filledSegments = filled,
                totalSegments = 8,
                activeColor = if (stats.blockingCount > 0) hw.signalRed else hw.inkPrimary,
                modifier = Modifier.fillMaxWidth(),
                barHeight = 5.dp,
            )
        }
    }
}

private fun shortDomainLabel(domain: com.physicsmap.app.data.model.PhysicsDomain): String = when (domain.id) {
    "01_Foundations" -> "数学物理底座"
    "02_HEP_PH_QCD" -> "强相互作用 · QCD"
    "03_HEP_PH_EW_BSM" -> "电弱与 BSM"
    "04_HEP_TH_Formal" -> "形式场论 · 弦论"
    "05_Gravity_Cosmology" -> "引力与宇宙学"
    "06_Condensed_Matter" -> "凝聚态与多体"
    "07_Quantum_Physics" -> "量子物理与信息"
    else -> domain.name
}

@Composable
private fun ConceptualBridgesTile(
    interfaceCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val hw = LocalHardwareColors.current
    HardwareCard(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick),
        containerColor = hw.moduleAltSurface,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Box(
                    modifier = Modifier.size(30.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AccountTree,
                        contentDescription = "跨领域概念桥",
                        tint = hw.signalRed,
                        modifier = Modifier.size(22.dp),
                    )
                }
                Text(
                    text = "7 BR",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = hw.inkMuted,
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = "跨领域概念桥",
                    style = MaterialTheme.typography.titleSmall,
                    color = hw.inkPrimary,
                    maxLines = 1,
                )
                Text(
                    text = "$interfaceCount 接口",
                    style = MaterialTheme.typography.labelMedium,
                    color = hw.inkMuted,
                )
            }
            SegmentedLedMeter(
                filledSegments = 7,
                totalSegments = 8,
                activeColor = hw.signalRed,
                modifier = Modifier.fillMaxWidth(),
                barHeight = 5.dp,
            )
        }
    }
}
