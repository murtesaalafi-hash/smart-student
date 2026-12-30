package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.*
import com.example.ui.components.*
import com.example.ui.localization.LocalExtendedStrings
import com.example.ui.localization.localizedGradeLabel
import com.example.ui.theme.*

@Composable
fun AiChatScreen(
    profile: StudentProfile,
    courses: List<Course>,
    activeConversation: AiConversationSession?,
    allConversations: List<AiConversationSession>,
    context: AiLearningContext,
    scope: AiQuestionScope,
    isGenerating: Boolean,
    isOfflineMode: Boolean,
    syncStatus: AiSyncStatus,
    onBack: () -> Unit,
    onSendMessage: (String) -> Unit,
    onRetryLast: () -> Unit,
    onSelectScope: (AiQuestionScope) -> Unit,
    onClearContext: () -> Unit,
    onToggleOfflineMode: (Boolean) -> Unit,
    onNewConversation: () -> Unit,
    onSelectConversation: (String) -> Unit,
    onDeleteConversation: (String) -> Unit,
    onClearConversation: () -> Unit,
    onOpenCitationCourse: (courseId: String, lessonId: String?) -> Unit,
    showOuterFrame: Boolean = true,
    bottomInsetPadding: Dp = 8.dp,
) {
    val palette = LocalSmartPalette.current
    val ext = LocalExtendedStrings.current
    val appLanguage = LocalAppLanguage.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val activeBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val boldBorder = palette.softBorder
    val clipboard = LocalClipboardManager.current
    var inputText by remember { mutableStateOf("") }
    var showHistoryDialog by remember { mutableStateOf(false) }
    var showOverflowMenu by remember { mutableStateOf(false) }
    var copiedMessageId by remember { mutableStateOf<String?>(null) }

    val messages = activeConversation?.messages.orEmpty()
    val listState = rememberLazyListState()

    BackHandler { onBack() }

    LaunchedEffect(messages.size, isGenerating) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem((messages.size - 1).coerceAtLeast(0))
        }
    }

    val innerContent: @Composable () -> Unit = {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(if (isClassicLight) SoftCanvas else Color.Transparent)
                .padding(bottom = bottomInsetPadding),
        ) {
            val headerBg = if (isClassicLight) GlassMint else palette.card
            val headerBorder = boldBorder
            val actionShape = RoundedCornerShape(SmartButtonCorner)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(headerBg)
                    .statusBarsPadding(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        shape = actionShape,
                        color = if (isClassicLight) PureWhite else palette.glassMint,
                        border = BorderStroke(SmartBorderWidth, boldBorder),
                        onClick = onBack,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("ai_back_button"),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.ChevronLeft,
                                contentDescription = ext.backLabel,
                                tint = palette.textPrimary,
                                modifier = Modifier.size(26.dp),
                            )
                        }
                    }

                    Spacer(Modifier.width(10.dp))

                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(RoundedCornerShape(3.dp))
                                .background(if (isOfflineMode) GoldAccent else SuccessGreen),
                        )
                        Column {
                            Text(
                                text = ext.aiTutorTitle,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                ),
                                color = palette.textPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = "${localizedGradeLabel(profile.grade, appLanguage)} • ${ext.aiTutorSubtitle}",
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.textSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }

                    Surface(
                        shape = actionShape,
                        color = if (isClassicLight) PureWhite else palette.glassMint,
                        border = BorderStroke(SmartBorderWidth, boldBorder),
                        onClick = { onToggleOfflineMode(!isOfflineMode) },
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("ai_offline_toggle"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = if (isOfflineMode) Icons.Rounded.CloudOff else Icons.Rounded.OfflinePin,
                                contentDescription = if (isOfflineMode) ext.offlineLabel else ext.onlineLabel,
                                tint = activeBlue,
                                modifier = Modifier.size(16.dp),
                            )
                            Spacer(Modifier.width(5.dp))
                            Text(
                                text = if (isOfflineMode) ext.offlineLabel else ext.onlineLabel,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                color = activeBlue,
                            )
                        }
                    }

                    Spacer(Modifier.width(8.dp))

                    Box {
                        Surface(
                            shape = actionShape,
                            color = if (isClassicLight) PureWhite else palette.glassMint,
                            border = BorderStroke(SmartBorderWidth, boldBorder),
                            onClick = { showOverflowMenu = true },
                            modifier = Modifier.size(48.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.MoreVert,
                                    contentDescription = "Chat options",
                                    tint = palette.textPrimary,
                                )
                            }
                        }
                        DropdownMenu(
                            expanded = showOverflowMenu,
                            onDismissRequest = { showOverflowMenu = false },
                        ) {
                            DropdownMenuItem(
                                text = { Text("History (${allConversations.size})") },
                                leadingIcon = { Icon(Icons.Rounded.History, null) },
                                onClick = {
                                    showOverflowMenu = false
                                    showHistoryDialog = true
                                },
                            )
                            DropdownMenuItem(
                                text = { Text(ext.newChatLabel) },
                                leadingIcon = { Icon(Icons.Rounded.AddComment, null) },
                                onClick = {
                                    showOverflowMenu = false
                                    onNewConversation()
                                },
                            )
                            if (messages.isNotEmpty()) {
                                DropdownMenuItem(
                                    text = { Text("Clear Chat") },
                                    leadingIcon = { Icon(Icons.Rounded.DeleteSweep, null) },
                                    onClick = {
                                        showOverflowMenu = false
                                        onClearConversation()
                                    },
                                )
                            }
                        }
                    }
                }
                HorizontalDivider(thickness = SmartBorderWidthBold, color = headerBorder)
            }

            // Minimal Quick Toolbar Pills
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = ScreenBorderMargin, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                SmallAiToolbarChip(
                    icon = Icons.Rounded.History,
                    label = "History (${allConversations.size})",
                    onClick = { showHistoryDialog = true },
                    testTag = "ai_history_button",
                )
                SmallAiToolbarChip(
                    icon = Icons.Rounded.AddComment,
                    label = ext.newChatLabel,
                    onClick = onNewConversation,
                    testTag = "ai_new_chat_button",
                )
                if (messages.isNotEmpty()) {
                    SmallAiToolbarChip(
                        icon = Icons.Rounded.DeleteSweep,
                        label = "Clear",
                        onClick = onClearConversation,
                        testTag = "ai_clear_chat_button",
                    )
                }
            }

            // 2. Chat Messages or Empty State
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
            ) {
                if (messages.isEmpty()) {
                    AiEmptyStarterState(
                        isOfflineMode = isOfflineMode,
                        gradeLabel = profile.grade.label,
                        subjectHint = courses.firstOrNull()?.subject ?: "Mathematics",
                        onSuggestionClick = onSendMessage,
                    )
                } else {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = ScreenBorderMargin, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(messages, key = { it.id }) { msg ->
                            if (msg.role == AiMessageRole.STUDENT) {
                                StudentPromptBubble(message = msg)
                            } else {
                                AiAssistantBubble(
                                    message = msg,
                                    isCopied = copiedMessageId == msg.id,
                                    onCopy = {
                                        clipboard.setText(AnnotatedString(msg.text))
                                        copiedMessageId = msg.id
                                    },
                                    onRetry = onRetryLast,
                                    onOpenCitation = onOpenCitationCourse,
                                )
                            }
                        }
                    }
                }
            }

            // 3. Bold-Bordered Bottom Composer Row
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = if (isClassicLight) GlassMint else palette.card,
                border = BorderStroke(SmartBorderWidthBold, boldBorder),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = ScreenBorderMargin, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(SmartCardCorner),
                        color = if (isClassicLight) PureWhite else palette.glassMint.copy(alpha = 0.65f),
                        border = BorderStroke(SmartBorderWidth, boldBorder),
                    ) {
                        TextField(
                            value = inputText,
                            onValueChange = { inputText = it },
                            placeholder = {
                                Text(
                                    text = ext.aiInputPlaceholder,
                                    color = palette.textSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            },
                            singleLine = false,
                            maxLines = 3,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                            keyboardActions = KeyboardActions(
                                onSend = {
                                    if (inputText.isNotBlank()) {
                                        val q = inputText
                                        inputText = ""
                                        onSendMessage(q)
                                    }
                                },
                            ),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                focusedTextColor = palette.textPrimary,
                                unfocusedTextColor = palette.textPrimary,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("ai_chat_input"),
                        )
                    }
                    Spacer(Modifier.width(10.dp))
                    Surface(
                        modifier = Modifier
                            .size(54.dp)
                            .testTag("ai_send_button"),
                        shape = RoundedCornerShape(SmartButtonCorner),
                        color = activeBlue,
                        border = BorderStroke(SmartBorderWidth, palette.textPrimary.copy(alpha = 0.35f)),
                        onClick = {
                            if (inputText.isNotBlank()) {
                                val q = inputText
                                inputText = ""
                                onSendMessage(q)
                            }
                        },
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Send,
                                contentDescription = ext.sendBtnLabel,
                                tint = PureWhite,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                    }
                }
            }
        }
    }

    if (showOuterFrame) {
        SmartStudentWaveBackground(applyStatusBarPadding = false) {
            innerContent()
        }
    } else {
        Box(modifier = Modifier.fillMaxSize()) {
            innerContent()
        }
    }

    if (showHistoryDialog) {
        AiHistoryDialog(
            conversations = allConversations,
            activeId = activeConversation?.id,
            onSelect = {
                onSelectConversation(it)
                showHistoryDialog = false
            },
            onDelete = onDeleteConversation,
            onNewChat = {
                onNewConversation()
                showHistoryDialog = false
            },
            onDismiss = { showHistoryDialog = false },
        )
    }
}

@Composable
private fun SmallAiToolbarChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit,
    testTag: String,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val activeBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    Surface(
        shape = RoundedCornerShape(SmartChipCorner),
        color = if (isClassicLight) PureWhite else palette.card,
        border = BorderStroke(SmartBorderWidth, palette.softBorder),
        onClick = onClick,
        modifier = Modifier
            .heightIn(min = 48.dp)
            .testTag(testTag),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(icon, null, tint = activeBlue, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = palette.textPrimary,
            )
        }
    }
}

@Composable
private fun AiEmptyStarterState(
    isOfflineMode: Boolean,
    gradeLabel: String,
    subjectHint: String,
    onSuggestionClick: (String) -> Unit,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val activeBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val suggestions = remember(gradeLabel, subjectHint) {
        listOf(
            "Explain $subjectHint core concepts for $gradeLabel",
            "How do I solve limits like sin(x)/x?",
            "Summarize Newton's laws of motion",
            "Give me quick $gradeLabel exam tips",
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = ScreenBorderMargin),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            shape = RoundedCornerShape(SmartCardCorner),
            color = if (isClassicLight) PureWhite else palette.card,
            border = BorderStroke(SmartBorderWidthBold, palette.softBorder),
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                AiRobotAvatarBadge(size = 64.dp)
                Text(
                    text = "Basirah AI Assistant",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = palette.textPrimary,
                )
                Text(
                    text = "Ask questions from your curriculum courses, formulas, and exam solutions.",
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.textSecondary,
                )
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = if (isClassicLight) GlassMint else palette.glassMint,
                    border = BorderStroke(1.dp, activeBlue.copy(alpha = 0.45f)),
                ) {
                    Text(
                        text = if (isOfflineMode) "Offline Ready" else "Ready",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = activeBlue,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }

                Spacer(Modifier.height(4.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = "Try asking:",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = palette.textSecondary,
                    )
                    suggestions.forEach { prompt ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(6.dp),
                            color = if (isClassicLight) SoftCanvas else palette.glassMint.copy(alpha = 0.55f),
                            border = BorderStroke(1.dp, activeBlue.copy(alpha = if (palette.isDark) 0.45f else 0.25f)),
                            onClick = { onSuggestionClick(prompt) },
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 11.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    tint = activeBlue,
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = prompt,
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                    color = palette.textPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StudentPromptBubble(message: AiChatMessage) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val bubbleBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End,
    ) {
        Surface(
            modifier = Modifier.widthIn(max = 300.dp),
            shape = RoundedCornerShape(6.dp),
            color = bubbleBlue,
            border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.25f)),
        ) {
            Text(
                text = message.text,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                color = PureWhite,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
            )
        }
    }
}

@Composable
private fun AiAssistantBubble(
    message: AiChatMessage,
    isCopied: Boolean,
    onCopy: () -> Unit,
    onRetry: () -> Unit,
    onOpenCitation: (courseId: String, lessonId: String?) -> Unit,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val activeBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val bubbleBg = if (isClassicLight) Color(0xFFEFF4FA) else palette.card
    val pillBg = if (isClassicLight) PureWhite else palette.glassMint

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("ai_response_card_${message.id}"),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        AiRobotAvatarBadge(size = 36.dp)
        Surface(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(SmartCardCorner),
            color = bubbleBg,
            border = BorderStroke(SmartBorderWidth, palette.softBorder),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(9.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = if (message.sourceType == KnowledgeSourceType.UNAVAILABLE) palette.dangerContainer else pillBg,
                        border = BorderStroke(
                            1.5.dp,
                            if (message.sourceType == KnowledgeSourceType.UNAVAILABLE) CoralRed.copy(alpha = 0.65f) else activeBlue.copy(alpha = 0.35f),
                        ),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = when (message.sourceType) {
                                    KnowledgeSourceType.COURSE_CONTENT -> Icons.Rounded.MenuBook
                                    KnowledgeSourceType.ADDITIONAL_AI_KNOWLEDGE -> Icons.Rounded.LibraryAdd
                                    KnowledgeSourceType.MATHEMATICAL_CALCULATION -> Icons.Rounded.Calculate
                                    KnowledgeSourceType.GENERAL_KNOWLEDGE -> Icons.Rounded.Public
                                    KnowledgeSourceType.CONVERSATIONAL -> Icons.Rounded.AutoAwesome
                                    KnowledgeSourceType.UNAVAILABLE -> Icons.Rounded.Info
                                },
                                contentDescription = null,
                                tint = if (message.sourceType == KnowledgeSourceType.UNAVAILABLE) CoralRed else activeBlue,
                                modifier = Modifier.size(13.dp),
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = message.sourceType.displayLabel,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (message.sourceType == KnowledgeSourceType.UNAVAILABLE) CoralRed else activeBlue,
                            )
                        }
                    }
                    if (message.isOfflineAnswer) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = palette.goldContainer,
                            border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.6f)),
                        ) {
                            Text(
                                text = "Offline",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = palette.textPrimary,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                            )
                        }
                    }
                    Spacer(Modifier.weight(1f))
                    if (message.confidenceLabel.isNotBlank() && message.sourceType != KnowledgeSourceType.CONVERSATIONAL) {
                        Text(
                            text = message.confidenceLabel,
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            color = palette.textMuted,
                        )
                    }
                }

                Text(
                    text = formatInlineBold(message.text, palette.textPrimary, activeBlue),
                    style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 21.sp),
                    color = palette.textPrimary,
                )

                if (message.citations.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        message.citations.forEach { cit ->
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = pillBg,
                                border = BorderStroke(1.dp, activeBlue.copy(alpha = 0.35f)),
                                onClick = {
                                    if (!cit.courseId.isNullOrBlank()) {
                                        onOpenCitation(cit.courseId, cit.lessonId)
                                    }
                                },
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 10.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Verified,
                                        contentDescription = null,
                                        tint = activeBlue,
                                        modifier = Modifier.size(14.dp),
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        text = cit.breadcrumb,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = palette.textPrimary,
                                        modifier = Modifier.weight(1f),
                                    )
                                    if (!cit.courseId.isNullOrBlank()) {
                                        Icon(
                                            imageVector = Icons.Rounded.OpenInNew,
                                            contentDescription = "Open cited course",
                                            tint = activeBlue,
                                            modifier = Modifier.size(14.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = pillBg,
                        border = BorderStroke(1.dp, activeBlue.copy(alpha = 0.40f)),
                        onClick = onCopy,
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = if (isCopied) Icons.Rounded.Check else Icons.Rounded.ContentCopy,
                                contentDescription = "Copy response",
                                tint = activeBlue,
                                modifier = Modifier.size(14.dp),
                            )
                            Spacer(Modifier.width(5.dp))
                            Text(
                                text = if (isCopied) "Copied" else "Copy",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = activeBlue,
                            )
                        }
                    }
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = pillBg,
                        border = BorderStroke(1.dp, activeBlue.copy(alpha = 0.40f)),
                        onClick = onRetry,
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(Icons.Rounded.Refresh, contentDescription = "Retry", tint = activeBlue, modifier = Modifier.size(14.dp))
                            Spacer(Modifier.width(5.dp))
                            Text("Retry", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = activeBlue)
                        }
                    }
                    if (!message.continueLearningCourseId.isNullOrBlank() && !message.continueLearningLessonId.isNullOrBlank()) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = activeBlue,
                            onClick = {
                                onOpenCitation(message.continueLearningCourseId, message.continueLearningLessonId)
                            },
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(Icons.Rounded.PlayArrow, null, tint = PureWhite, modifier = Modifier.size(14.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Next Lesson", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = PureWhite)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AiHistoryDialog(
    conversations: List<AiConversationSession>,
    activeId: String?,
    onSelect: (String) -> Unit,
    onDelete: (String) -> Unit,
    onNewChat: () -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false),
    ) {
        androidx.activity.compose.BackHandler(onBack = onDismiss)
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = palette.canvas,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .navigationBarsPadding(),
            ) {
                com.example.ui.components.SmartBlueCurvedHeader(
                    title = "Basirah Chat History",
                    subtitle = "${conversations.size} saved conversation${if (conversations.size == 1) "" else "s"}",
                    centerTitle = false,
                    onBack = onDismiss,
                    backTestTag = "ai_history_back_button",
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = ScreenBorderMargin, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    if (conversations.isEmpty()) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = palette.card,
                            border = BorderStroke(1.dp, palette.softBorder),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(28.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.History,
                                    contentDescription = "No history",
                                    tint = palette.accentPrimary,
                                    modifier = Modifier.size(42.dp),
                                )
                                Text(
                                    text = "No saved conversations yet",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                )
                                Text(
                                    text = "Ask Basirah AI any question from your Grades 9–12 lessons and your chats will appear here.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textSecondary,
                                    textAlign = TextAlign.Center,
                                )
                            }
                        }
                    } else {
                        conversations.forEach { conv ->
                            val isSelected = conv.id == activeId
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) palette.glassMint else palette.card,
                                border = BorderStroke(
                                    if (isSelected) 2.dp else 1.5.dp,
                                    if (isSelected) palette.accentPrimary else palette.softBorder,
                                ),
                                onClick = { onSelect(conv.id) },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = palette.accentPrimary.copy(alpha = 0.12f),
                                        modifier = Modifier.size(42.dp),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Rounded.ChatBubbleOutline,
                                                contentDescription = null,
                                                tint = palette.accentPrimary,
                                                modifier = Modifier.size(20.dp),
                                            )
                                        }
                                    }
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(
                                            text = conv.title,
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            color = palette.textPrimary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        Text(
                                            text = "${conv.messages.size} message${if (conv.messages.size == 1) "" else "s"}" + if (isSelected) " • Active" else "",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isSelected) palette.accentPrimary else palette.textSecondary,
                                        )
                                    }
                                    IconButton(onClick = { onDelete(conv.id) }) {
                                        Icon(
                                            imageVector = Icons.Rounded.DeleteOutline,
                                            contentDescription = "Delete conversation",
                                            tint = CoralRed,
                                            modifier = Modifier.size(20.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                Surface(
                    color = palette.card,
                    shadowElevation = 1.5.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = ScreenBorderMargin, vertical = 14.dp),
                    ) {
                        PrimaryGreenButton(
                            text = "Start New Conversation",
                            leadingIcon = Icons.Rounded.AddComment,
                            showTrailingArrow = false,
                            onClick = onNewChat,
                            modifier = Modifier.fillMaxWidth(),
                            height = 52.dp,
                        )
                    }
                }
            }
        }
    }
}

private fun formatInlineBold(
    raw: String,
    normalColor: Color,
    boldColor: Color,
): AnnotatedString = buildAnnotatedString {
    var cursor = 0
    val pattern = Regex("\\*\\*(.+?)\\*\\*")
    pattern.findAll(raw).forEach { match ->
        if (match.range.first > cursor) {
            withStyle(SpanStyle(color = normalColor)) {
                append(raw.substring(cursor, match.range.first))
            }
        }
        withStyle(SpanStyle(color = boldColor, fontWeight = FontWeight.Bold)) {
            append(match.groupValues[1])
        }
        cursor = match.range.last + 1
    }
    if (cursor < raw.length) {
        withStyle(SpanStyle(color = normalColor)) {
            append(raw.substring(cursor))
        }
    }
}
