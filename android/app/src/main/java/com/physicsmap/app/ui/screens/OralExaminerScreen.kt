package com.physicsmap.app.ui.screens

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import coil.compose.AsyncImage
import com.physicsmap.app.ai.GradingProposalParser
import com.physicsmap.app.data.local.ExamMessageEntity
import com.physicsmap.app.data.model.GradingProposal
import com.physicsmap.app.data.model.MasteryLevel
import com.physicsmap.app.data.model.OralExamTier
import com.physicsmap.app.data.model.PhysicsNode
import com.physicsmap.app.ui.ConfirmationDialog
import com.physicsmap.app.ui.components.HardwareCard
import com.physicsmap.app.ui.components.LatexMathView
import com.physicsmap.app.ui.components.LedDot
import com.physicsmap.app.ui.components.MasteryLevelRing
import com.physicsmap.app.ui.components.OledBay
import com.physicsmap.app.ui.theme.LocalHardwareColors
import com.physicsmap.app.ui.theme.OledArcDim
import com.physicsmap.app.ui.theme.OledSignalRed
import com.physicsmap.app.ui.theme.OledTextMuted
import com.physicsmap.app.ui.theme.OledTextPrimary
import java.io.File

@Composable
fun OralExaminerScreen(
    node: PhysicsNode,
    currentLevel: MasteryLevel,
    activeModelName: String,
    activeTier: OralExamTier,
    messages: List<ExamMessageEntity>,
    streamingText: String,
    isStreaming: Boolean,
    errorBanner: String?,
    onBack: () -> Unit,
    onTierChange: (OralExamTier) -> Unit,
    onSendMessage: (String, Uri?) -> Boolean,
    onStopStreaming: () -> Unit,
    onApplyGrading: (Long, GradingProposal) -> Unit,
    onClearHistory: () -> Unit,
    modifier: Modifier = Modifier,
    compactHeight: Boolean = false,
) {
    val hw = LocalHardwareColors.current
    val context = LocalContext.current
    var inputText by rememberSaveable(node.id) { mutableStateOf("") }
    var attachedImageUri by rememberSaveable(node.id) { mutableStateOf<Uri?>(null) }
    var pendingCameraUri by rememberSaveable(node.id) { mutableStateOf<Uri?>(null) }
    val listState = rememberLazyListState()
    var confirmClear by remember(node.id) { mutableStateOf(false) }
    if (confirmClear) ConfirmationDialog(
        title = "清空 ${node.id} 的口试记录？",
        message = "将停止当前回答，并删除这个节点的对话和已保存的照片。学习进度会保留。",
        confirm = "清空",
        onConfirm = {
            confirmClear = false
            onClearHistory()
        },
        onDismiss = { confirmClear = false },
    )

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri ->
        if (uri != null) attachedImageUri = uri
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture(),
    ) { ok ->
        if (ok && pendingCameraUri != null) {
            attachedImageUri = pendingCameraUri
        }
    }

    val voiceLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult(),
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val spoken = result.data
                ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                ?.firstOrNull()
            if (!spoken.isNullOrBlank()) {
                inputText = if (inputText.isBlank()) spoken else "$inputText $spoken"
            }
        }
    }

    LaunchedEffect(messages.size, streamingText.length) {
        val total = messages.size + (if (isStreaming) 1 else 0)
        if (total > 0) listState.animateScrollToItem(total - 1)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(hw.chassisBackground),
    ) {
        // With the keyboard and a pending photo the cover display can have less than
        // 260 dp left. Keep all three levels reachable and reserve space for the reply.
        val spacing = if (compactHeight) 4.dp else 10.dp
        OledBay(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = spacing),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = spacing),
                verticalArrangement = Arrangement.spacedBy(spacing),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        IconButton(onClick = onBack, modifier = Modifier.size(30.dp)) {
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "返回",
                                tint = OledTextPrimary,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                        Text(
                            text = node.id,
                            style = MaterialTheme.typography.displaySmall,
                            color = OledTextPrimary,
                        )
                        Surface(
                            shape = CircleShape,
                            color = Color(0xFF191B20),
                            border = BorderStroke(1.dp, Color(0xFF2B2E36)),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                LedDot(active = true, size = 5.dp, activeColor = OledSignalRed)
                                Text(
                                    text = activeModelName,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontSize = 10.sp,
                                    color = OledTextPrimary,
                                )
                            }
                        }
                    }
                    IconButton(onClick = { confirmClear = true }, enabled = messages.isNotEmpty() || isStreaming, modifier = Modifier.size(28.dp)) {
                        Icon(
                            Icons.Rounded.DeleteOutline,
                            contentDescription = "清空对话",
                            tint = OledTextMuted,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }

                // 3-node lit signal rail: ● L1 ━━ ● L2 ━━ ○ L3
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    OralExamTier.entries.forEachIndexed { index, tier ->
                        val activeIdx = OralExamTier.entries.indexOf(activeTier)
                        val isLit = index <= activeIdx
                        val isCurrent = index == activeIdx
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .clip(CircleShape)
                                .clickable(enabled = !isStreaming) { onTierChange(tier) }
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp, Alignment.CenterHorizontally),
                        ) {
                            LedDot(
                                active = isLit,
                                size = 8.dp,
                                activeColor = if (isCurrent) OledSignalRed else OledTextPrimary,
                                inactiveColor = OledArcDim,
                            )
                            Text(
                                text = if (compactHeight) tier.code else "${tier.code} ${tier.label}",
                                style = MaterialTheme.typography.labelSmall,
                                fontSize = 10.sp,
                                color = if (isCurrent) OledTextPrimary else OledTextMuted,
                            )
                        }
                        if (index < OralExamTier.entries.lastIndex) {
                            Box(
                                modifier = Modifier
                                    .width(8.dp)
                                    .height(2.dp)
                                    .background(if (index < activeIdx) OledTextPrimary else OledArcDim)
                            )
                        }
                    }
                }
            }
        }

        if (!errorBanner.isNullOrBlank()) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 4.dp),
                shape = RoundedCornerShape(6.dp),
                color = hw.signalRed.copy(alpha = 0.14f),
                border = BorderStroke(1.dp, hw.signalRed),
            ) {
                Text(
                    text = errorBanner,
                    style = MaterialTheme.typography.labelSmall,
                    color = hw.signalRed,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                )
            }
        }

        // Conversation stream
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            if (messages.isEmpty() && !isStreaming) {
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
                                LedDot(active = true, size = 6.dp)
                                Text(
                                    text = "READY // ${activeTier.code} ${activeTier.label}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = hw.inkMuted,
                                )
                            }
                            ExamText(
                                text = node.title,
                                style = MaterialTheme.typography.titleMedium,
                            )
                            Button(
                                onClick = {
                                    onSendMessage(
                                        "请以博士资格口试官的身份，从 ${activeTier.code}（${activeTier.label}）层面对节点 ${node.id}「${node.title}」向我发出第一个精准提问。",
                                        null,
                                    )
                                },
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = hw.signalRed,
                                    contentColor = Color.White,
                                ),
                            ) {
                                Text("开始 ${activeTier.code} 提问")
                            }
                        }
                    }
                }
            }

            items(messages, key = { it.id }) { msg ->
                val isUser = msg.role == "user"
                val proposal = remember(msg.gradingJson) {
                    msg.gradingJson?.let { GradingProposalParser.parse(it) }
                }
                val displayText = remember(msg.content) {
                    GradingProposalParser.stripGradingBlock(msg.content)
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = if (isUser) Alignment.End else Alignment.Start,
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    HardwareCard(
                        modifier = Modifier.fillMaxWidth(if (isUser) 0.88f else 0.96f),
                        containerColor = if (isUser) hw.moduleAltSurface else hw.moduleSurface,
                        borderColor = if (isUser) hw.inkPrimary.copy(alpha = 0.25f) else hw.hairline,
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                            ) {
                                LedDot(
                                    active = !isUser,
                                    size = 5.dp,
                                    inactiveColor = hw.inkPrimary,
                                )
                                Text(
                                    text = if (isUser) "CANDIDATE" else "EXAMINER // ${msg.tierCode}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontSize = 10.sp,
                                    color = hw.inkMuted,
                                )
                            }
                            if (!msg.imageUri.isNullOrBlank()) {
                                AsyncImage(
                                    model = Uri.parse(msg.imageUri),
                                    contentDescription = "手写推导照片",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(140.dp)
                                        .clip(RoundedCornerShape(6.dp)),
                                )
                            }
                            if (displayText.isNotBlank()) {
                                ExamText(displayText)
                            }
                        }
                    }

                    if (proposal != null) {
                        GradingConfirmationCard(
                            currentLevel = currentLevel,
                            proposal = proposal,
                            applied = msg.gradingApplied,
                            onConfirm = { onApplyGrading(msg.id, proposal) },
                            onFollowUp = {
                                onSendMessage("请围绕上述评定中的薄弱点继续追问一个更深入的验证问题。", null)
                            },
                        )
                    }
                }
            }

            if (isStreaming) {
                item {
                    HardwareCard(modifier = Modifier.fillMaxWidth(0.96f)) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            if (!compactHeight || streamingText.isBlank()) Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                LedDot(active = true, size = 6.dp)
                                Text(
                                    text = "STREAMING...",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = hw.signalRed,
                                )
                            }
                            val clean = streamingText.substringBefore("```grading_json")
                            if (clean.isNotBlank()) {
                                ExamText(clean)
                            }
                        }
                    }
                }
            }
        }

        // Attached photo preview strip
        if (attachedImageUri != null) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(hw.moduleAltSurface)
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                AsyncImage(
                    model = attachedImageUri,
                    contentDescription = "待发送草稿",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(if (compactHeight) 28.dp else 44.dp)
                        .clip(RoundedCornerShape(6.dp)),
                )
                Text(
                    text = "已附加手写推导图片",
                    style = MaterialTheme.typography.labelSmall,
                    color = hw.inkPrimary,
                    modifier = Modifier.weight(1f),
                )
                IconButton(onClick = { attachedImageUri = null }, modifier = Modifier.size(28.dp)) {
                    Icon(Icons.Rounded.Close, contentDescription = "移除图片", tint = hw.inkMuted, modifier = Modifier.size(16.dp))
                }
            }
        }

        // Tactile capsule composer bar (Camera / Gallery / Voice / Input / Send)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = hw.moduleSurface,
            border = BorderStroke(1.dp, hw.hairline),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                ComposerIconButton(
                    icon = Icons.Rounded.CameraAlt,
                    contentDescription = "拍照上传草稿推导",
                    onClick = {
                        runCatching {
                            val dir = File(context.cacheDir, "captures").apply { mkdirs() }
                            val file = File(dir, "derivation_${System.currentTimeMillis()}.jpg")
                            val uri = FileProvider.getUriForFile(
                                context,
                                "${context.packageName}.fileprovider",
                                file,
                            )
                            pendingCameraUri = uri
                            cameraLauncher.launch(uri)
                        }
                    },
                )
                ComposerIconButton(
                    icon = Icons.Rounded.Image,
                    contentDescription = "相册选择草稿图片",
                    onClick = {
                        galleryLauncher.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    },
                )
                ComposerIconButton(
                    icon = Icons.Rounded.Mic,
                    contentDescription = "语音输入",
                    onClick = {
                        runCatching {
                            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                                putExtra(
                                    RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM,
                                )
                                putExtra(RecognizerIntent.EXTRA_LANGUAGE, "zh-CN")
                                putExtra(RecognizerIntent.EXTRA_PROMPT, "说出你的物理推导或概念回答")
                            }
                            voiceLauncher.launch(intent)
                        }
                    },
                )

                Surface(
                    modifier = Modifier.weight(1f),
                    shape = CircleShape,
                    color = hw.chassisBackground,
                    border = BorderStroke(1.dp, hw.hairline),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 9.dp),
                    ) {
                        if (inputText.isEmpty()) {
                            Text(
                                text = "输入推导 / LaTeX...",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = MaterialTheme.typography.bodySmall,
                                color = hw.inkMuted,
                            )
                        }
                        BasicTextField(
                            value = inputText,
                            onValueChange = { inputText = it },
                            maxLines = if (compactHeight) 1 else 4,
                            textStyle = TextStyle(color = hw.inkPrimary, fontSize = 14.sp),
                            cursorBrush = SolidColor(hw.signalRed),
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(if (isStreaming) hw.inkPrimary else hw.signalRed)
                        .clickable {
                            if (isStreaming) {
                                onStopStreaming()
                            } else if (inputText.isNotBlank() || attachedImageUri != null) {
                                if (onSendMessage(inputText.trim(), attachedImageUri)) {
                                    inputText = ""
                                    attachedImageUri = null
                                }
                            }
                        },
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = if (isStreaming) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.Send,
                        contentDescription = if (isStreaming) "停止" else "发送",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun ExamText(
    text: String,
    style: TextStyle = MaterialTheme.typography.bodyMedium,
    onDarkSurface: Boolean = false,
) {
    if ('$' in text || '\\' in text || '`' in text || "**" in text) {
        LatexMathView(content = text, onDarkSurface = onDarkSurface, textSizeSp = style.fontSize.value.toInt())
    } else {
        Text(text, style = style, color = if (onDarkSurface) OledTextPrimary else LocalHardwareColors.current.inkPrimary)
    }
}

@Composable
private fun ComposerIconButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
) {
    val hw = LocalHardwareColors.current
    Box(
        modifier = Modifier
            .size(34.dp)
            .clip(CircleShape)
            .background(hw.moduleAltSurface)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription = contentDescription, tint = hw.inkPrimary, modifier = Modifier.size(17.dp))
    }
}

@Composable
fun GradingConfirmationCard(
    currentLevel: MasteryLevel,
    proposal: GradingProposal,
    applied: Boolean,
    onConfirm: () -> Unit,
    onFollowUp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OledBay(modifier = modifier.fillMaxWidth(0.96f)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    LedDot(active = true, size = 6.dp, activeColor = OledSignalRed)
                    Text(
                        text = "CALIBRATION TELEMETRY",
                        style = MaterialTheme.typography.labelSmall,
                        color = OledTextMuted,
                    )
                }
                if (applied) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        Icon(Icons.Rounded.Check, contentDescription = null, tint = OledSignalRed, modifier = Modifier.size(14.dp))
                        Text("已写入", style = MaterialTheme.typography.labelSmall, color = OledSignalRed)
                    }
                }
            }

            // Visual transition gauge: current ━━▶ proposed
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                    MasteryLevelRing(level = currentLevel, size = 34.dp, strokeWidth = 2.6.dp, onOled = true)
                    Text(currentLevel.shortLabel, style = MaterialTheme.typography.labelSmall, fontSize = 10.sp, color = OledTextMuted)
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(2.dp)
                        .background(OledSignalRed)
                )
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                    MasteryLevelRing(level = proposal.proposedLevel, size = 38.dp, strokeWidth = 3.dp, onOled = true)
                    Text(proposal.proposedLevel.shortLabel, style = MaterialTheme.typography.labelSmall, fontSize = 10.sp, color = OledTextPrimary)
                }
            }

            if (proposal.summary.isNotBlank()) {
                ExamText(
                    text = proposal.summary,
                    style = MaterialTheme.typography.bodySmall,
                    onDarkSurface = true,
                )
            }

            if (proposal.isFalseKnown || proposal.isBlockingGap) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    if (proposal.isBlockingGap) {
                        Surface(shape = CircleShape, color = OledSignalRed.copy(alpha = 0.2f), border = BorderStroke(1.dp, OledSignalRed)) {
                            Text("P0 阻塞", style = MaterialTheme.typography.labelSmall, fontSize = 10.sp, color = OledSignalRed, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                        }
                    }
                    if (proposal.isFalseKnown) {
                        Surface(shape = CircleShape, color = OledSignalRed.copy(alpha = 0.2f), border = BorderStroke(1.dp, OledSignalRed)) {
                            Text("伪熟练", style = MaterialTheme.typography.labelSmall, fontSize = 10.sp, color = OledSignalRed, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Button(
                    onClick = onConfirm,
                    enabled = !applied,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = OledSignalRed,
                        contentColor = Color.White,
                        disabledContainerColor = Color(0xFF2B2E36),
                        disabledContentColor = OledTextMuted,
                    ),
                    modifier = Modifier.weight(1f),
                ) {
                    Text(if (applied) "已写入档案" else "确认写入档案", style = MaterialTheme.typography.labelMedium)
                }
                OutlinedButton(
                    onClick = onFollowUp,
                    shape = CircleShape,
                    border = BorderStroke(1.dp, Color(0xFF3A3D45)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = OledTextPrimary),
                    modifier = Modifier.weight(0.75f),
                ) {
                    Text("继续追问", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}
