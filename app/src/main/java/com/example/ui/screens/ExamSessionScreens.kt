package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ActiveExamSession
import com.example.model.AppThemeMode
import com.example.model.ExamMode
import com.example.ui.components.*
import com.example.ui.localization.LocalAppStrings
import com.example.ui.theme.*

@Composable
fun ExamTakingScreen(
    session: ActiveExamSession,
    showQuestionGrid: Boolean,
    showSubmitConfirm: Boolean,
    onSelectOption: (String, Int) -> Unit,
    onToggleMarkReview: (String) -> Unit,
    onNavigateQuestion: (Int) -> Unit,
    onSetGridVisible: (Boolean) -> Unit,
    onSetSubmitConfirmVisible: (Boolean) -> Unit,
    onSubmitExam: () -> Unit,
    onExitExam: () -> Unit,
    onRevealPracticeAnswer: (String) -> Unit = {},
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val accentBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary

    BackHandler { onSetSubmitConfirmVisible(true) }

    val questions = session.exam.questions
    val currentQuestion = questions.getOrNull(session.currentQuestionIndex) ?: return
    val selectedOption = session.selectedAnswers[currentQuestion.id]
    val isMarked = currentQuestion.id in session.markedForReview
    val isPracticeMode = session.examMode == ExamMode.PRACTICE
    val isAnswerRevealed = currentQuestion.id in session.revealedQuestionIds
    val totalSeconds = session.remainingSeconds.coerceAtLeast(0)
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    val seconds = totalSeconds % 60
    val timerText = if (hours > 0) "%02d:%02d:%02d".format(hours, minutes, seconds) else "%02d:%02d".format(minutes, seconds)
    val answeredCount = session.selectedAnswers.size
    val pillListState = rememberLazyListState()

    LaunchedEffect(session.currentQuestionIndex) {
        if (session.currentQuestionIndex in questions.indices) {
            pillListState.animateScrollToItem((session.currentQuestionIndex - 2).coerceAtLeast(0))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(if (isClassicLight) SoftCanvas else palette.canvas)
            .navigationBarsPadding(),
    ) {
        // Panel 10 Crisp White Top Header ("Quiz i/N")
        val subInfo = buildString {
            append(session.exam.title)
            session.exam.examYear?.let { append(" • EE $it E.C.") }
        }
        SmartBlueCurvedHeader(
            title = "Quiz ${session.currentQuestionIndex + 1}/${questions.size}",
            subtitle = subInfo,
            onBack = onExitExam,
            backTestTag = "exam_exit_button",
        ) {
            Surface(
                modifier = Modifier.size(48.dp),
                shape = RoundedCornerShape(6.dp),
                color = PureWhite.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.44f)),
                onClick = { onSetGridVisible(true) },
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.GridView,
                        contentDescription = "Question Grid",
                        tint = PureWhite,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = if (!isPracticeMode && session.remainingSeconds < 120) CoralRed.copy(alpha = 0.85f) else PureWhite.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.44f)),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = if (isPracticeMode) Icons.Rounded.AutoStories else Icons.Rounded.Schedule,
                        contentDescription = if (isPracticeMode) "Practice Mode" else "Remaining time",
                        tint = PureWhite,
                        modifier = Modifier.size(16.dp),
                    )
                    Spacer(Modifier.width(5.dp))
                    Text(
                        text = if (isPracticeMode) "Practice" else timerText,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontFamily = OutfitFontFamily,
                            fontWeight = FontWeight.Bold,
                        ),
                        color = PureWhite,
                    )
                }
            }
        }

        // Royal Blue Linear Progress Bar + Quick Jump Pills
        val progressPct = (((session.currentQuestionIndex + 1) * 100f) / questions.size.coerceAtLeast(1)).toInt().coerceIn(0, 100)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(if (isClassicLight) PureWhite else palette.card)
                .padding(horizontal = ScreenBorderMargin, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Progress: $progressPct%",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = accentBlue,
                )
                Text(
                    text = "Answered $answeredCount/${questions.size}",
                    style = MaterialTheme.typography.labelSmall,
                    color = palette.textSecondary,
                )
            }
            LinearProgressIndicator(
                progress = { (session.currentQuestionIndex + 1).toFloat() / questions.size.coerceAtLeast(1) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = accentBlue,
                trackColor = if (isClassicLight) Color(0xFFE2E8F0) else palette.mintSurface,
            )

            if (questions.size > 1) {
                LazyRow(
                    state = pillListState,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    itemsIndexed(questions) { idx, q ->
                        val isCurrent = idx == session.currentQuestionIndex
                        val isAnswered = q.id in session.selectedAnswers
                        val isFlagged = q.id in session.markedForReview
                        val pillBg = when {
                            isCurrent -> accentBlue
                            isFlagged -> palette.goldContainer
                            isAnswered -> if (isClassicLight) GlassMint else palette.glassMint
                            else -> if (isClassicLight) PureWhite else palette.card
                        }
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = pillBg,
                            border = BorderStroke(
                                2.dp,
                                when {
                                    isCurrent -> accentBlue
                                    isFlagged -> GoldAccent
                                    isAnswered -> accentBlue.copy(alpha = 0.60f)
                                    else -> accentBlue.copy(alpha = if (palette.isDark) 0.45f else 0.25f)
                                },
                            ),
                            onClick = { onNavigateQuestion(idx) },
                        ) {
                            Text(
                                text = "${idx + 1}",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.SemiBold,
                                ),
                                color = if (isCurrent) PureWhite else palette.textPrimary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            )
                        }
                    }
                }
            }
        }
        HorizontalDivider(thickness = 2.dp, color = accentBlue.copy(alpha = if (isClassicLight) 0.35f else 0.55f))

        if (session.isFreePreviewLimited) {
            Surface(
                color = GoldAccent.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.65f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = ScreenBorderMargin, vertical = 6.dp)
                    .testTag("exam_free_preview_banner"),
                shape = RoundedCornerShape(8.dp),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(Icons.Rounded.LockOpen, null, tint = GoldAccent, modifier = Modifier.size(16.dp))
                    Text(
                        text = "Free Preview: ${questions.size} of ${session.originalQuestionCount} questions • Pay 300 Birr or invite 25 paid friends for full exams",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = palette.textPrimary,
                    )
                }
            }
        }

        // Question & Answer Choices
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = ScreenBorderMargin),
            contentPadding = PaddingValues(top = 12.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = "Question ${session.currentQuestionIndex + 1} of ${questions.size}",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                            ),
                            color = accentBlue,
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = if (isClassicLight) GlassMint else palette.glassMint,
                                border = BorderStroke(1.dp, accentBlue.copy(alpha = 0.45f)),
                            ) {
                                Text(
                                    text = "${currentQuestion.marks} ${if (currentQuestion.marks == 1) "pt" else "pts"}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = accentBlue,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                )
                            }
                            FilterChip(
                                selected = isMarked,
                                onClick = { onToggleMarkReview(currentQuestion.id) },
                                shape = RoundedCornerShape(6.dp),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = isMarked,
                                    borderColor = accentBlue.copy(alpha = 0.45f),
                                    selectedBorderColor = GoldAccent,
                                    borderWidth = 1.5.dp,
                                    selectedBorderWidth = 2.dp,
                                ),
                                label = { Text(if (isMarked) "Flagged" else "Flag", fontSize = 12.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = GoldAccent,
                                    selectedLabelColor = PureWhite,
                                    selectedLeadingIconColor = PureWhite,
                                ),
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.Flag,
                                        contentDescription = null,
                                        tint = if (isMarked) PureWhite else accentBlue,
                                        modifier = Modifier.size(15.dp),
                                    )
                                },
                            )
                        }
                    }

                    if (!currentQuestion.contextPassage.isNullOrBlank()) {
                        ExamContextPassageCard(
                            contextText = currentQuestion.contextPassage,
                            initiallyExpanded = true,
                        )
                    }

                    Text(
                        text = currentQuestion.prompt,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontSize = 18.sp,
                            lineHeight = 25.sp,
                            fontWeight = FontWeight.Bold,
                        ),
                        color = palette.textPrimary,
                    )

                    if (!currentQuestion.diagramId.isNullOrBlank()) {
                        PhysicsExamDiagramCard(diagramId = currentQuestion.diagramId)
                    }
                }
            }

            itemsIndexed(currentQuestion.options) { idx, optionText ->
                val chosen = selectedOption == idx
                val instantReveal = isPracticeMode && selectedOption != null
                val isOptionCorrect = idx == currentQuestion.correctOptionIndex
                val letter = ('A' + idx).toString()
                val chosenBg = if (isClassicLight) GlassMint else palette.glassMint
                val optionBg = when {
                    instantReveal && isOptionCorrect -> SuccessGreen.copy(alpha = if (palette.isDark) 0.24f else 0.14f)
                    instantReveal && chosen && !isOptionCorrect -> CoralRed.copy(alpha = if (palette.isDark) 0.24f else 0.12f)
                    chosen -> chosenBg
                    else -> if (isClassicLight) PureWhite else palette.card
                }
                val optionBorder = when {
                    instantReveal && isOptionCorrect -> SuccessGreen
                    instantReveal && chosen && !isOptionCorrect -> CoralRed
                    chosen -> accentBlue
                    else -> accentBlue.copy(alpha = if (palette.isDark) 0.55f else 0.30f)
                }
                val iconVec = when {
                    instantReveal && isOptionCorrect -> Icons.Rounded.CheckCircle
                    instantReveal && chosen && !isOptionCorrect -> Icons.Rounded.Cancel
                    chosen -> Icons.Rounded.RadioButtonChecked
                    else -> Icons.Rounded.RadioButtonUnchecked
                }
                val iconTint = when {
                    instantReveal && isOptionCorrect -> SuccessGreen
                    instantReveal && chosen && !isOptionCorrect -> CoralRed
                    chosen -> accentBlue
                    else -> MutedSlate
                }
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("exam_option_$idx"),
                    shape = RoundedCornerShape(14.dp),
                    color = optionBg,
                    border = BorderStroke(
                        width = if (instantReveal && (isOptionCorrect || chosen)) 1.5.dp else 1.dp,
                        color = if (!chosen && !instantReveal) palette.softBorder else optionBorder,
                    ),
                    shadowElevation = if (palette.isDark) 0.dp else 1.dp,
                    onClick = { onSelectOption(currentQuestion.id, idx) },
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = iconVec,
                            contentDescription = if (chosen) "Selected $letter" else "Option $letter",
                            tint = iconTint,
                            modifier = Modifier.size(22.dp),
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            text = optionText,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontSize = 15.5.sp,
                                fontWeight = if (chosen || (instantReveal && isOptionCorrect)) FontWeight.Bold else FontWeight.Normal,
                            ),
                            color = palette.textPrimary,
                            modifier = Modifier.weight(1f),
                        )
                        if (instantReveal && isOptionCorrect) {
                            Spacer(Modifier.width(6.dp))
                            Surface(
                                shape = RoundedCornerShape(5.dp),
                                color = SuccessGreen,
                            ) {
                                Text(
                                    text = "Correct",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = PureWhite,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                )
                            }
                        } else if (instantReveal && chosen && !isOptionCorrect) {
                            Spacer(Modifier.width(6.dp))
                            Surface(
                                shape = RoundedCornerShape(5.dp),
                                color = CoralRed,
                            ) {
                                Text(
                                    text = "Wrong",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = PureWhite,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                )
                            }
                        } else if (chosen) {
                            Spacer(Modifier.width(6.dp))
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = if (isClassicLight) PureWhite else palette.card,
                                border = BorderStroke(1.dp, accentBlue),
                            ) {
                                Text(
                                    text = "Selected",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = accentBlue,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                )
                            }
                        }
                    }
                }
            }

            if (isPracticeMode && selectedOption != null) {
                item(key = "practice_instant_${currentQuestion.id}") {
                    val isCorrect = selectedOption == currentQuestion.correctOptionIndex
                    val correctLetter = ('A' + currentQuestion.correctOptionIndex)
                    val correctText = currentQuestion.options.getOrNull(currentQuestion.correctOptionIndex).orEmpty()
                    // Soft mint explanation card matching reference screenshot
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (palette.isDark) Color(0xFF172D2B) else Color(0xFFEAF6F4),
                        border = BorderStroke(1.dp, if (palette.isDark) Color(0xFF28524E) else Color(0xFFCBE5E0)),
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(7.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Lightbulb,
                                    contentDescription = "Explanation",
                                    tint = palette.accentDeep,
                                    modifier = Modifier.size(19.dp),
                                )
                                Text(
                                    text = "Explanation",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.SemiBold,
                                        color = palette.accentDeep,
                                    ),
                                )
                            }
                            if (currentQuestion.explanation.isNotBlank()) {
                                Text(
                                    text = currentQuestion.explanation,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        lineHeight = 22.sp,
                                        fontSize = 14.5.sp,
                                    ),
                                    color = palette.textPrimary,
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Text(
                                    text = if (isCorrect) "✓" else "✗",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = if (isCorrect) SuccessGreen else CoralRed,
                                )
                                Text(
                                    text = if (isCorrect) {
                                        "Correct! Option $correctLetter is right."
                                    } else {
                                        "Correct answer: $correctLetter. $correctText"
                                    },
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = if (isCorrect) SuccessGreen else CoralRed,
                                )
                            }
                        }
                    }
                }
            }
        }

        // Soft bottom navigation bar matching reference screenshot
        Surface(
            color = if (isClassicLight) PureWhite else palette.card,
            shadowElevation = 1.5.dp,
            border = BorderStroke(0.75.dp, palette.softBorder),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = ScreenBorderMargin, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("exam_prev_button"),
                    shape = RoundedCornerShape(24.dp),
                    color = if (isClassicLight) PureWhite else palette.glassMint,
                    border = BorderStroke(1.dp, if (session.currentQuestionIndex > 0) palette.neutralBorder else palette.softBorder),
                    enabled = session.currentQuestionIndex > 0,
                    onClick = { onNavigateQuestion(session.currentQuestionIndex - 1) },
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                            contentDescription = strings.previous,
                            tint = if (session.currentQuestionIndex > 0) palette.textPrimary else palette.textSecondary.copy(alpha = 0.4f),
                        )
                    }
                }

                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = if (isClassicLight) GlassMint else palette.glassMint,
                    border = BorderStroke(0.85.dp, palette.softBorder),
                    onClick = { onSetGridVisible(true) },
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.GridView,
                            contentDescription = null,
                            tint = accentBlue,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = "${session.currentQuestionIndex + 1} / ${questions.size}",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontFamily = OutfitFontFamily,
                                fontWeight = FontWeight.Bold,
                            ),
                            color = accentBlue,
                        )
                    }
                }

                if (session.currentQuestionIndex < questions.lastIndex) {
                    PrimaryGreenButton(
                        text = strings.next,
                        showTrailingArrow = true,
                        onClick = { onNavigateQuestion(session.currentQuestionIndex + 1) },
                        height = 52.dp,
                        testTag = "exam_next_button",
                    )
                } else {
                    PrimaryGreenButton(
                        text = strings.submit,
                        leadingIcon = Icons.Rounded.Check,
                        showTrailingArrow = false,
                        onClick = { onSetSubmitConfirmVisible(true) },
                        height = 52.dp,
                        testTag = "exam_submit_button",
                    )
                }
            }
        }
    }

    if (showQuestionGrid) {
        AlertDialog(
            onDismissRequest = { onSetGridVisible(false) },
            containerColor = palette.card,
            shape = RoundedCornerShape(8.dp),
            title = { Text("Question Navigator", style = MaterialTheme.typography.titleLarge, color = palette.textPrimary) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Answered: $answeredCount/${questions.size} • Unanswered: ${questions.size - answeredCount}",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary,
                    )
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(5),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.heightIn(max = 300.dp),
                    ) {
                        itemsIndexed(questions) { idx, q ->
                            val isAnswered = q.id in session.selectedAnswers
                            val isFlagged = q.id in session.markedForReview
                            val isCurrent = idx == session.currentQuestionIndex
                            val bg = when {
                                isCurrent -> accentBlue
                                isFlagged -> palette.goldContainer
                                isAnswered -> palette.glassMint
                                else -> palette.card
                            }
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = bg,
                                border = BorderStroke(1.dp, if (isFlagged) GoldAccent else if (isCurrent) accentBlue else accentBlue.copy(alpha = 0.35f)),
                                onClick = { onNavigateQuestion(idx) },
                            ) {
                                Text(
                                    text = "${idx + 1}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (isCurrent) PureWhite else palette.textPrimary,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 10.dp),
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                PrimaryGreenButton(
                    text = strings.submit,
                    showTrailingArrow = false,
                    onClick = {
                        onSetGridVisible(false)
                        onSetSubmitConfirmVisible(true)
                    },
                    height = 48.dp,
                )
            },
            dismissButton = {
                SecondaryGreenButton(
                    text = strings.cancelLabel,
                    onClick = { onSetGridVisible(false) },
                    height = 48.dp,
                )
            },
        )
    }

    if (showSubmitConfirm) {
        val unanswered = questions.size - answeredCount
        AlertDialog(
            onDismissRequest = { onSetSubmitConfirmVisible(false) },
            containerColor = palette.card,
            shape = RoundedCornerShape(8.dp),
            title = { Text("Submit Examination?", style = MaterialTheme.typography.titleLarge, color = palette.textPrimary) },
            text = {
                Text(
                    text = if (unanswered > 0) {
                        "You have $unanswered unanswered question(s). Submitting will automatically grade all ${questions.size} questions with detailed solutions."
                    } else {
                        "All ${questions.size} questions are answered. Ready to auto-grade and review all solutions?"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.textSecondary,
                )
            },
            confirmButton = {
                PrimaryGreenButton(
                    text = "Submit & Grade",
                    showTrailingArrow = false,
                    onClick = onSubmitExam,
                    height = 48.dp,
                    testTag = "confirm_submit_exam_button",
                )
            },
            dismissButton = {
                SecondaryGreenButton(
                    text = "Keep Reviewing",
                    onClick = { onSetSubmitConfirmVisible(false) },
                    height = 48.dp,
                )
            },
        )
    }
}
