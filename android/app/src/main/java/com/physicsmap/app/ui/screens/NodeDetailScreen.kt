package com.physicsmap.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.SyncProblem
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.physicsmap.app.data.model.ConceptualBridge
import com.physicsmap.app.data.model.MasteryLevel
import com.physicsmap.app.data.model.NodeProgress
import com.physicsmap.app.data.model.PhysicsNode
import com.physicsmap.app.ui.components.HardwareCard
import com.physicsmap.app.ui.components.LatexMathView
import com.physicsmap.app.ui.components.LedDot
import com.physicsmap.app.ui.components.OledBay
import com.physicsmap.app.ui.components.MasteryLevelRing
import com.physicsmap.app.ui.theme.LocalHardwareColors
import com.physicsmap.app.ui.theme.OledSignalRed
import com.physicsmap.app.ui.theme.OledTextMuted
import com.physicsmap.app.ui.theme.OledTextPrimary

@Composable
fun NodeDetailScreen(
    node: PhysicsNode,
    progress: NodeProgress,
    progressMap: Map<String, NodeProgress>,
    bridges: List<ConceptualBridge>,
    onBack: (() -> Unit)?,
    onJumpToNode: (String) -> Unit,
    onSetMastery: (MasteryLevel) -> Unit,
    onToggleBlocking: (Boolean) -> Unit,
    onToggleFalseKnown: (Boolean) -> Unit,
    onStartOralExam: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val hw = LocalHardwareColors.current
    val relatedBridges = remember(bridges, node.id) {
        bridges.filter { node.id in it.nodeIds }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(hw.chassisBackground),
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxWidth().weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Top bar
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (onBack != null) HardwareCard(
                        modifier = Modifier.size(38.dp),
                        cornerRadius = 999.dp,
                    ) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "返回", tint = hw.inkPrimary)
                        }
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = hw.moduleAltSurface,
                            border = BorderStroke(1.dp, hw.hairline),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                            ) {
                                LedDot(active = node.tier == "core", size = 5.dp)
                                Text(
                                    text = node.tierLabel.removeSurrounding("[", "]"),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = hw.inkPrimary,
                                )
                            }
                        }
                        Surface(
                            shape = CircleShape,
                            color = hw.moduleSurface,
                            border = BorderStroke(1.dp, hw.hairline),
                        ) {
                            Text(
                                text = "目标 ${node.targetLevel}",
                                style = MaterialTheme.typography.labelSmall,
                                color = hw.inkMuted,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            )
                        }
                    }
                }
            }

            // Specimen Header + 6-slot LED mastery selector
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = node.id,
                        style = MaterialTheme.typography.displayLarge,
                        color = hw.inkPrimary,
                    )
                    Text(
                        text = node.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = hw.inkPrimary,
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        MasteryLevel.entries.forEach { lv ->
                            val selected = progress.mastery == lv
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(6.dp))
                                    .clickable { onSetMastery(lv) },
                                shape = RoundedCornerShape(6.dp),
                                color = if (selected) hw.inkPrimary else hw.moduleSurface,
                                border = BorderStroke(
                                    1.dp,
                                    if (selected && lv == MasteryLevel.L1) hw.signalRed else hw.hairline
                                ),
                            ) {
                                Column(
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    LedDot(
                                        active = selected,
                                        size = 5.dp,
                                        activeColor = if (lv == MasteryLevel.L1) hw.signalRed else Color.White,
                                        inactiveColor = hw.hairline,
                                    )
                                    Text(
                                        text = lv.shortLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (selected) hw.moduleSurface else hw.inkMuted,
                                    )
                                }
                            }
                        }
                    }

                    // Quick hardware toggles: P0 Blocking Gap & False Known
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        HardwareFlagChip(
                            label = "P0 阻塞",
                            icon = Icons.Rounded.WarningAmber,
                            active = progress.isBlockingGap,
                            onClick = { onToggleBlocking(!progress.isBlockingGap) },
                            modifier = Modifier.weight(1f),
                        )
                        HardwareFlagChip(
                            label = "伪熟练",
                            icon = Icons.Rounded.SyncProblem,
                            active = progress.isFalseKnown,
                            onClick = { onToggleFalseKnown(!progress.isFalseKnown) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }

            if (node.prerequisites.isNotEmpty() || node.unlocks.isNotEmpty() || relatedBridges.isNotEmpty()) item {
                OledBay(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        RelatedNodes("前置", node.prerequisites, progressMap, onJumpToNode)
                        RelatedNodes("后续", node.unlocks, progressMap, onJumpToNode)
                        if (relatedBridges.isNotEmpty()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                relatedBridges.forEach { br ->
                                    Surface(
                                        shape = CircleShape,
                                        color = Color(0xFF1A1C22),
                                        border = BorderStroke(1.dp, OledSignalRed.copy(alpha = 0.55f)),
                                    ) {
                                        Text(
                                            text = "${br.id} · ${br.title.substringAfter("· ").trim()}",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontSize = 10.sp,
                                            color = OledTextPrimary,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Core Topics (offline KaTeX math)
            item {
                HardwareCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        SectionTag("CORE TOPICS · 核心议题")
                        node.coreTopics.forEach { topic ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top,
                            ) {
                                Box(
                                    modifier = Modifier
                                        .padding(top = 8.dp)
                                        .size(5.dp)
                                        .clip(CircleShape)
                                        .background(hw.inkPrimary)
                                )
                                LatexMathView(
                                    content = topic,
                                    modifier = Modifier.weight(1f),
                                    textSizeSp = 13,
                                )
                            }
                        }
                    }
                }
            }

            // L2 / L3 / L4 Checkpoints
            item {
                HardwareCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        SectionTag("CHECKPOINTS · L2 / L3 / L4")
                        if (node.checkpoints.l2.isNotBlank()) CheckpointRow("L2", node.checkpoints.l2)
                        if (node.checkpoints.l3.isNotBlank()) CheckpointRow("L3", node.checkpoints.l3)
                        if (node.checkpoints.l4.isNotBlank()) CheckpointRow("L4", node.checkpoints.l4)
                    }
                }
            }

            // False Knowns Traps Alert Card
            if (node.falseKnownTraps.isNotEmpty()) {
                item {
                    HardwareCard(
                        modifier = Modifier.fillMaxWidth(),
                        borderColor = hw.signalRed.copy(alpha = 0.6f),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                LedDot(active = true, size = 6.dp)
                                Text(
                                    text = "伪熟练陷阱 · TRAPS",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = hw.signalRed,
                                )
                            }
                            node.falseKnownTraps.forEach { trap ->
                                LatexMathView(content = trap, textSizeSp = 13)
                            }
                        }
                    }
                }
            }

            // References
            if (node.references.isNotEmpty()) {
                item {
                    HardwareCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, tint = hw.inkMuted, modifier = Modifier.size(16.dp))
                                Text(
                                    text = "REFERENCES · 参考教材",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = hw.inkMuted,
                                )
                            }
                            node.references.forEach { ref ->
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = hw.moduleAltSurface,
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Text(
                                        text = ref.replace("*", ""),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = hw.inkPrimary,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Sticky Signal Red Capsule Primary CTA
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = hw.chassisBackground.copy(alpha = 0.94f),
            border = BorderStroke(1.dp, hw.hairline),
        ) {
            Button(
                onClick = onStartOralExam,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = hw.signalRed,
                    contentColor = Color.White,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .height(50.dp),
            ) {
                Icon(Icons.Rounded.GraphicEq, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "启动 AI 博士口试校准",
                    style = MaterialTheme.typography.titleMedium,
                )
            }
        }
    }
}

@Composable
private fun SectionTag(text: String) {
    val hw = LocalHardwareColors.current
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        LedDot(active = false, size = 5.dp, inactiveColor = hw.inkPrimary)
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = hw.inkMuted,
        )
    }
}

@Composable
private fun CheckpointRow(levelCode: String, text: String) {
    val hw = LocalHardwareColors.current
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Surface(
            shape = RoundedCornerShape(4.dp),
            color = hw.oledSurface,
        ) {
            Text(
                text = levelCode,
                style = MaterialTheme.typography.labelSmall,
                color = OledTextPrimary,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            )
        }
        LatexMathView(content = text, modifier = Modifier.weight(1f), textSizeSp = 13)
    }
}

@Composable
private fun HardwareFlagChip(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    active: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val hw = LocalHardwareColors.current
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(6.dp),
        color = if (active) hw.signalRed.copy(alpha = 0.12f) else hw.moduleSurface,
        border = BorderStroke(1.dp, if (active) hw.signalRed else hw.hairline),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            LedDot(active = active, size = 6.dp)
            Spacer(Modifier.width(6.dp))
            Icon(icon, contentDescription = null, tint = if (active) hw.signalRed else hw.inkMuted, modifier = Modifier.size(15.dp))
            Spacer(Modifier.width(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = if (active) hw.signalRed else hw.inkPrimary,
            )
        }
    }
}

@Composable
private fun RelatedNodes(
    label: String,
    ids: List<String>,
    progress: Map<String, NodeProgress>,
    onJump: (String) -> Unit,
) {
    if (ids.isEmpty()) return
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text("$label ${ids.size}", style = MaterialTheme.typography.labelSmall, color = OledTextMuted)
        Row(
            modifier = Modifier.weight(1f).horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            for (id in ids) {
                Row(
                    modifier = Modifier.clip(CircleShape).background(Color(0xFF1A1C22))
                        .clickable { onJump(id) }.padding(horizontal = 10.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    MasteryLevelRing(
                        level = progress[id]?.mastery ?: MasteryLevel.UNTESTED,
                        size = 16.dp,
                        strokeWidth = 2.dp,
                    )
                    Text(id, style = MaterialTheme.typography.labelMedium, color = OledTextPrimary)
                }
            }
        }
    }
}
