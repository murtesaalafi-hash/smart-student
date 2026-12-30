package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.*
import com.example.ui.components.*
import com.example.ui.localization.LocalAppStrings
import com.example.ui.theme.*
import kotlinx.coroutines.launch

private enum class ReviewFilter(val label: String) {
    ALL("All"),
    CORRECT("Correct"),
    WRONG("Wrong"),
    SKIPPED("Skipped"),
}

@Composable
fun EntranceExamYearPickerDialog(
    exam: ExamItem,
    availableOfficialExams: List<ExamItem> = emptyList(),
    initialMode: ExamMode = ExamMode.TIMED,
    subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
    isAdmin: Boolean = false,
    hasPaidOrEarnedBasic: Boolean = true,
    paymentEnabled: Boolean = true,
    onUpgradeToPremium: () -> Unit = {},
    onSelectYearAndStart: (Int, ExamMode) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val activeBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val isPhysics = exam.subject.equals("Physics", ignoreCase = true)
    val isFreeTier = !isAdmin && paymentEnabled && !hasPaidOrEarnedBasic
    val isBasicTier = !isAdmin && paymentEnabled && hasPaidOrEarnedBasic && subscriptionPackage == SubscriptionPackage.BASIC
    var selectedYear by remember(exam.id, isFreeTier, isBasicTier) {
        val candidate = exam.examYear ?: when {
            isFreeTier -> 2013
            isBasicTier -> 2017
            else -> 2015
        }
        mutableIntStateOf(
            when {
                isFreeTier -> 2013
                isBasicTier && candidate !in com.example.data.AccessPolicy.BASIC_ENTRANCE_YEARS -> 2017
                else -> candidate
            },
        )
    }
    var selectedMode by remember(exam.id) { mutableStateOf(initialMode) }
    var lockedYearPrompt by remember(exam.id) { mutableStateOf<Int?>(null) }

    fun findOfficialForYear(year: Int): ExamItem? {
        val candidates = availableOfficialExams.filter {
            it.examType == ExamType.ENTRANCE &&
                it.subject.equals(exam.subject, ignoreCase = true) &&
                it.examYear == year
        }
        val preferred = candidates.firstOrNull { exam.stream == null || it.stream == exam.stream }
            ?: candidates.firstOrNull()
        if (preferred != null) return preferred
        return if (exam.examYear == year) exam else null
    }

    val selectedOfficial = findOfficialForYear(selectedYear)
    val previewQuestionsCount = selectedOfficial?.questions?.size ?: if (isPhysics) 4 else exam.questions.size
    val previewDuration = selectedOfficial?.durationMinutes ?: if (isPhysics) 60 else exam.durationMinutes
    val hasOfficialSelected = selectedOfficial != null
    val displaySubjectCode = selectedOfficial?.subjectCode ?: exam.subjectCode
    val displayStream = selectedOfficial?.stream ?: exam.stream

    androidx.activity.compose.BackHandler(onBack = onDismiss)
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .testTag("ee_year_picker_fullscreen_page"),
        color = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) Color(0xFFF3F7FF) else palette.canvas,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SmartBlueCurvedHeader(
                title = "Select EE Year (1995–2018)",
                subtitle = "${exam.subject}${displaySubjectCode?.let { " • Code $it" } ?: ""}${displayStream?.let { " • ${it.shortLabel}" } ?: ""}",
                centerTitle = false,
                onBack = onDismiss,
                backTestTag = "ee_year_picker_back_button",
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
                    .align(Alignment.CenterHorizontally)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = ScreenBorderMargin, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = "Choose an Ethiopian National Entrance Examination year to start and receive instant auto-grading with full explanations.",
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.textSecondary,
                )
                val rows = ENTRANCE_EXAM_YEARS.reversed().chunked(4)
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    rows.forEach { rowYears ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            rowYears.forEach { year ->
                                val isSelected = year == selectedYear
                                val isLockedForBasic = (isFreeTier && year != 2013) ||
                                    (isBasicTier && year !in com.example.data.AccessPolicy.BASIC_ENTRANCE_YEARS)
                                val officialForYear = findOfficialForYear(year)
                                val hasFullOfficial = officialForYear != null
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("ee_year_$year"),
                                    shape = RoundedCornerShape(6.dp),
                                    color = when {
                                        isSelected -> activeBlue
                                        isLockedForBasic -> palette.lockedBg
                                        hasFullOfficial -> GoldAccent.copy(alpha = 0.16f)
                                        else -> palette.glassMint.copy(alpha = 0.7f)
                                    },
                                    border = BorderStroke(
                                        width = 1.dp,
                                        color = when {
                                            isSelected -> activeBlue
                                            isLockedForBasic -> palette.neutralBorder
                                            hasFullOfficial -> GoldAccent
                                            else -> activeBlue.copy(alpha = 0.30f)
                                        },
                                    ),
                                    onClick = {
                                        if (isLockedForBasic) {
                                            lockedYearPrompt = year
                                        } else {
                                            lockedYearPrompt = null
                                            selectedYear = year
                                        }
                                    },
                                ) {
                                    Column(
                                        modifier = Modifier.padding(vertical = 12.dp, horizontal = 4.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                    ) {
                                        Text(
                                            text = "$year",
                                            style = MaterialTheme.typography.titleMedium.copy(
                                                fontFamily = OutfitFontFamily,
                                                fontWeight = FontWeight.Bold,
                                            ),
                                            color = when {
                                                isSelected -> PureWhite
                                                isLockedForBasic -> palette.textSecondary
                                                else -> palette.textPrimary
                                            },
                                        )
                                        Text(
                                            text = when {
                                                isLockedForBasic -> "Premium"
                                                officialForYear != null -> "Official ${officialForYear.questions.size}Q"
                                                else -> "E.C."
                                            },
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontSize = 10.sp,
                                                fontWeight = if (hasFullOfficial || isLockedForBasic) FontWeight.Bold else FontWeight.Medium,
                                            ),
                                            color = when {
                                                isSelected -> PureWhite.copy(alpha = 0.92f)
                                                isLockedForBasic -> CoralRed
                                                hasFullOfficial -> GoldAccent
                                                else -> palette.textSecondary
                                            },
                                            maxLines = 1,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (lockedYearPrompt != null) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = palette.goldContainer.copy(alpha = 0.75f),
                        border = BorderStroke(1.dp, GoldAccent),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(Icons.Rounded.Lock, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(18.dp))
                            Text(
                                text = "EE $lockedYearPrompt E.C. requires Premium (500 Birr). Basic covers 2013, 2016, 2017 & 2018 E.C. plus all Model Exams.",
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.textPrimary,
                                modifier = Modifier.weight(1f),
                            )
                            TextButton(
                                onClick = onUpgradeToPremium,
                                modifier = Modifier.testTag("ee_picker_upgrade_button"),
                            ) {
                                Text("Upgrade", fontWeight = FontWeight.Bold, color = activeBlue)
                            }
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = palette.glassMint.copy(alpha = 0.85f),
                    border = BorderStroke(1.dp, if (hasOfficialSelected) GoldAccent else activeBlue.copy(alpha = 0.35f)),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = if (hasOfficialSelected) Icons.Rounded.WorkspacePremium else Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = if (hasOfficialSelected) GoldAccent else activeBlue,
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = if (selectedOfficial != null) {
                                    val streamPart = selectedOfficial.stream?.let { " (${it.shortLabel})" } ?: ""
                                    val bookletPart = selectedOfficial.bookletCode?.let { " • Booklet $it" } ?: ""
                                    "EE $selectedYear ${exam.subject}$streamPart$bookletPart"
                                } else {
                                    "EE $selectedYear E.C. • ${exam.subject} Practice"
                                },
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = palette.textPrimary,
                            )
                        }
                        Text(
                            text = if (selectedMode == ExamMode.PRACTICE) {
                                "$previewQuestionsCount Questions • Untimed Practice Mode • Check answers anytime"
                            } else {
                                "$previewQuestionsCount Questions • $previewDuration min Timed Exam • Auto-graded upon submit"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textSecondary,
                        )
                    }
                }

                // Timed vs Practice Mode selector
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    ExamMode.entries.forEach { mode ->
                        val isChosen = selectedMode == mode
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("ee_mode_${mode.name.lowercase()}"),
                            shape = RoundedCornerShape(6.dp),
                            color = if (isChosen) activeBlue else palette.glassMint,
                            border = BorderStroke(1.dp, if (isChosen) activeBlue else activeBlue.copy(alpha = 0.35f)),
                            onClick = { selectedMode = mode },
                        ) {
                            Column(
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Text(
                                    text = if (mode == ExamMode.TIMED) "Timed Mode" else "Practice Mode",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = if (isChosen) PureWhite else palette.textPrimary,
                                )
                                Text(
                                    text = if (mode == ExamMode.TIMED) "$previewDuration min timer" else "Untimed & hints",
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                    color = if (isChosen) PureWhite.copy(alpha = 0.88f) else palette.textSecondary,
                                )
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
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp)
                        .align(Alignment.CenterHorizontally)
                        .padding(horizontal = ScreenBorderMargin, vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SecondaryGreenButton(
                        text = "Cancel",
                        onClick = onDismiss,
                        modifier = Modifier.weight(0.85f),
                        height = 50.dp,
                        testTag = "cancel_ee_year_button",
                    )
                    PrimaryGreenButton(
                        text = if (selectedMode == ExamMode.PRACTICE) "Practice EE $selectedYear" else "Start EE $selectedYear",
                        showTrailingArrow = true,
                        onClick = { onSelectYearAndStart(selectedYear, selectedMode) },
                        modifier = Modifier.weight(1.4f),
                        height = 50.dp,
                        testTag = "start_selected_ee_year_button",
                    )
                }
            }
        }
    }
}

@Composable
fun ExamResultDetailScreen(
    result: ExamResultRecord,
    onDone: () -> Unit,
    onRetake: (() -> Unit)? = null,
    onViewAnalytics: (() -> Unit)? = null,
    onOpenStudyPlanner: (() -> Unit)? = null,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    var activeFilter by remember(result.id) { mutableStateOf(ReviewFilter.ALL) }
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val accentBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary

    BackHandler { onDone() }

    val indexedReviews = remember(result.reviews) {
        result.reviews.mapIndexed { index, review -> index to review }
    }
    val filteredReviews = remember(indexedReviews, activeFilter) {
        when (activeFilter) {
            ReviewFilter.ALL -> indexedReviews
            ReviewFilter.CORRECT -> indexedReviews.filter { it.second.isCorrect }
            ReviewFilter.WRONG -> indexedReviews.filter { !it.second.isCorrect && it.second.selectedOptionIndex != null }
            ReviewFilter.SKIPPED -> indexedReviews.filter { it.second.selectedOptionIndex == null }
        }
    }
    val letterGrade = examLetterGradeFor(result.percentage)
    val tierHeadline = when {
        result.percentage >= 80 -> "Excellent!"
        result.passed -> "Well Done!"
        else -> "Keep Practicing!"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(if (isClassicLight) SoftCanvas else palette.canvas)
            .navigationBarsPadding(),
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 0.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Panel 11 Crisp White Top Header Bar
            item {
                SmartBlueCurvedHeader(
                    title = "Result",
                    subtitle = "${result.subject} • ${result.examTitle}",
                    onBack = onDone,
                    centerTitle = true,
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (isClassicLight) PureWhite else palette.glassMint,
                        border = BorderStroke(1.dp, accentBlue.copy(alpha = if (isClassicLight) 0.40f else 0.70f)),
                    ) {
                        Text(
                            text = "Grade $letterGrade",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontFamily = OutfitFontFamily,
                                fontWeight = FontWeight.Bold,
                            ),
                            color = accentBlue,
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
                        )
                    }
                }
            }

            // Panel 11 Score Hero Card (Trophy + Headline + Score + Action Buttons)
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = ScreenBorderMargin),
                    shape = RoundedCornerShape(6.dp),
                    color = if (isClassicLight) PureWhite else palette.card,
                    border = BorderStroke(1.dp, accentBlue.copy(alpha = if (isClassicLight) 0.35f else 0.70f)),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_trophy_hero),
                            contentDescription = "Exam score trophy",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(132.dp)
                                .clip(RoundedCornerShape(8.dp)),
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = tierHeadline,
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontSize = 26.sp,
                                fontWeight = FontWeight.ExtraBold,
                            ),
                            color = palette.textPrimary,
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "You scored ${result.percentage}% (${result.marksObtained} / ${result.totalMarks})",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = palette.textSecondary,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(Modifier.height(10.dp))
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = if (result.passed) {
                                SuccessGreen.copy(alpha = 0.14f)
                            } else {
                                palette.dangerContainer
                            },
                            border = BorderStroke(1.dp, if (result.passed) SuccessGreen else CoralRed),
                        ) {
                            Text(
                                text = if (result.passed) {
                                    "PASSED • GRADE $letterGrade"
                                } else {
                                    "NEEDS REVISION • GRADE $letterGrade"
                                },
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (result.passed) SuccessGreen else CoralRed,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                            )
                        }

                        Spacer(Modifier.height(16.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            MiniResultMetric("Score", "${result.marksObtained}/${result.totalMarks}", isClassicLight, Modifier.weight(1f))
                            MiniResultMetric("Correct", "${result.correctCount}", isClassicLight, Modifier.weight(1f))
                            MiniResultMetric("Wrong", "${result.incorrectCount}", isClassicLight, Modifier.weight(1f))
                            MiniResultMetric("Skipped", "${result.unansweredCount}", isClassicLight, Modifier.weight(1f))
                        }

                        Spacer(Modifier.height(16.dp))
                        PrimaryGreenButton(
                            text = if (onViewAnalytics != null || onRetake != null) "View Analytics" else strings.doneLabel,
                            showTrailingArrow = false,
                            onClick = onViewAnalytics ?: onDone,
                            modifier = Modifier.fillMaxWidth(),
                            height = 56.dp,
                            testTag = "review_done_button",
                        )
                        if (onOpenStudyPlanner != null) {
                            Spacer(Modifier.height(8.dp))
                            SecondaryGreenButton(
                                text = "Study Planner",
                                onClick = onOpenStudyPlanner,
                                modifier = Modifier.fillMaxWidth(),
                                height = 52.dp,
                                testTag = "result_study_planner_button",
                            )
                        }
                        if (onRetake != null) {
                            Spacer(Modifier.height(8.dp))
                            SecondaryGreenButton(
                                text = "Retake Exam",
                                leadingIcon = Icons.Rounded.Refresh,
                                onClick = onRetake,
                                modifier = Modifier.fillMaxWidth(),
                                height = 52.dp,
                                testTag = "retake_exam_button",
                            )
                        }
                    }
                }
            }

            if (result.reviews.isNotEmpty()) {
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = ScreenBorderMargin),
                        shape = RoundedCornerShape(6.dp),
                        color = if (isClassicLight) PureWhite else palette.card,
                        border = BorderStroke(1.dp, accentBlue.copy(alpha = if (isClassicLight) 0.35f else 0.70f)),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(
                                    text = "Question-by-Question Answer Key",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                )
                                Text(
                                    text = "${result.timeTakenMinutes}m taken",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.textSecondary,
                                )
                            }

                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                items(indexedReviews) { (idx, review) ->
                                    val pillBg = when {
                                        review.isCorrect -> SuccessGreen
                                        review.selectedOptionIndex == null -> GoldAccent
                                        else -> CoralRed
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = pillBg.copy(alpha = 0.14f),
                                        border = BorderStroke(1.dp, pillBg),
                                        onClick = {
                                            activeFilter = ReviewFilter.ALL
                                            scope.launch {
                                                listState.animateScrollToItem((3 + idx).coerceAtLeast(0))
                                            }
                                        },
                                    ) {
                                        Text(
                                            text = "${idx + 1}",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = pillBg,
                                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
                                        )
                                    }
                                }
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                val counts = mapOf(
                                    ReviewFilter.ALL to result.reviews.size,
                                    ReviewFilter.CORRECT to result.correctCount,
                                    ReviewFilter.WRONG to result.incorrectCount,
                                    ReviewFilter.SKIPPED to result.unansweredCount,
                                )
                                ReviewFilter.entries.forEach { filter ->
                                    val selected = activeFilter == filter
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = if (selected) accentBlue else if (isClassicLight) SoftCanvas else palette.glassMint,
                                        border = BorderStroke(1.dp, if (selected) accentBlue else accentBlue.copy(alpha = 0.30f)),
                                        onClick = { activeFilter = filter },
                                        modifier = Modifier.testTag("review_filter_${filter.name.lowercase()}"),
                                    ) {
                                        Text(
                                            text = "${filter.label} (${counts[filter] ?: 0})",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                            color = if (selected) PureWhite else palette.textPrimary,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                items(filteredReviews, key = { it.second.question.id }) { (idx, review) ->
                    ReviewQuestionDetailCard(
                        index = idx,
                        review = review,
                        isClassicLight = isClassicLight,
                        modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                    )
                }
            }
        }
    }
}

@Composable
private fun ReviewQuestionDetailCard(
    index: Int,
    review: ExamAnswerReview,
    isClassicLight: Boolean,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val accentBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val q = review.question
    val isSkipped = review.selectedOptionIndex == null
    val statusColor = when {
        review.isCorrect -> SuccessGreen
        isSkipped -> GoldAccent
        else -> CoralRed
    }
    val statusIcon = when {
        review.isCorrect -> Icons.Rounded.CheckCircle
        isSkipped -> Icons.Rounded.HelpOutline
        else -> Icons.Rounded.Cancel
    }
    val statusLabel = when {
        review.isCorrect -> "Correct (+${q.marks})"
        isSkipped -> "Skipped (0/${q.marks})"
        else -> "Wrong (0/${q.marks})"
    }
    val correctOptionText = q.options.getOrElse(q.correctOptionIndex) { "" }
    val correctLetter = ('A' + q.correctOptionIndex).toString()

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(6.dp),
        color = if (isClassicLight) PureWhite else palette.card,
        border = BorderStroke(1.dp, statusColor.copy(alpha = 0.65f)),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = statusColor.copy(alpha = 0.14f),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Icon(statusIcon, contentDescription = statusLabel, tint = statusColor, modifier = Modifier.size(16.dp))
                        Text(
                            text = "Q${index + 1} • $statusLabel",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = statusColor,
                        )
                    }
                }
                if (q.topicTag.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (isClassicLight) GlassMint else palette.glassMint,
                    ) {
                        Text(
                            text = q.topicTag,
                            style = MaterialTheme.typography.labelSmall,
                            color = accentBlue,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        )
                    }
                }
            }

            if (!q.contextPassage.isNullOrBlank()) {
                ExamContextPassageCard(
                    contextText = q.contextPassage,
                    initiallyExpanded = false,
                )
            }

            Text(
                text = q.prompt,
                style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp, lineHeight = 22.sp, fontWeight = FontWeight.Bold),
                color = palette.textPrimary,
            )

            if (!q.diagramId.isNullOrBlank()) {
                PhysicsExamDiagramCard(diagramId = q.diagramId)
            }

            Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                q.options.forEachIndexed { optIdx, optText ->
                    val letter = ('A' + optIdx).toString()
                    val isCorrectOpt = optIdx == q.correctOptionIndex
                    val isStudentOpt = optIdx == review.selectedOptionIndex
                    val bgColor = when {
                        isCorrectOpt -> if (isClassicLight) Color(0xFFECFDF5) else palette.glassMint
                        isStudentOpt && !isCorrectOpt -> if (isClassicLight) Color(0xFFFEF2F2) else palette.dangerContainer
                        else -> if (isClassicLight) SoftCanvas else palette.card
                    }
                    val borderColor = when {
                        isCorrectOpt -> SuccessGreen
                        isStudentOpt && !isCorrectOpt -> CoralRed
                        else -> palette.softBorder
                    }
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = bgColor,
                        border = BorderStroke(1.dp, if (isCorrectOpt || isStudentOpt) borderColor else accentBlue.copy(alpha = if (palette.isDark) 0.45f else 0.25f)),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(
                                        when {
                                            isCorrectOpt -> SuccessGreen
                                            isStudentOpt -> CoralRed
                                            else -> if (isClassicLight) Color(0xFFE2E8F0) else palette.glassMint
                                        },
                                    ),
                                contentAlignment = Alignment.Center,
                            ) {
                                when {
                                    isCorrectOpt -> Icon(Icons.Rounded.Check, contentDescription = "Correct option", tint = PureWhite, modifier = Modifier.size(17.dp))
                                    isStudentOpt -> Icon(Icons.Rounded.Close, contentDescription = "Your wrong choice", tint = PureWhite, modifier = Modifier.size(17.dp))
                                    else -> Text(letter, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                                }
                            }
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = optText,
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.5.sp),
                                color = palette.textPrimary,
                                modifier = Modifier.weight(1f),
                            )
                            if (isCorrectOpt) {
                                Spacer(Modifier.width(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = if (isClassicLight) PureWhite else palette.card,
                                    border = BorderStroke(1.dp, SuccessGreen),
                                ) {
                                    Text(
                                        text = "Correct",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = SuccessGreen,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                    )
                                }
                            } else if (isStudentOpt) {
                                Spacer(Modifier.width(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = if (isClassicLight) PureWhite else palette.card,
                                    border = BorderStroke(1.dp, CoralRed),
                                ) {
                                    Text(
                                        text = "Your Answer",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = CoralRed,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(6.dp),
                color = if (isClassicLight) SoftCanvas else palette.glassMint,
                border = BorderStroke(1.dp, accentBlue.copy(alpha = if (palette.isDark) 0.55f else 0.25f)),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Rounded.Description, contentDescription = "Explanation", tint = accentBlue, modifier = Modifier.size(17.dp))
                        Text(
                            text = "Explanation",
                            style = MaterialTheme.typography.titleSmall.copy(fontSize = 14.sp, fontWeight = FontWeight.Bold),
                            color = accentBlue,
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
                        Box(
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(18.dp)
                                .clip(RoundedCornerShape(5.dp))
                                .background(accentBlue.copy(alpha = 0.14f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, null, tint = accentBlue, modifier = Modifier.size(12.dp))
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = "$correctLetter. $correctOptionText",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = palette.textPrimary,
                            )
                            Text(
                                text = q.explanation,
                                style = MaterialTheme.typography.bodySmall.copy(lineHeight = 19.sp),
                                color = palette.textSecondary,
                            )
                        }
                    }

                    HorizontalDivider(color = palette.softBorder)

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = accentBlue, modifier = Modifier.size(16.dp))
                        Text(
                            text = "Core Concept:",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = accentBlue,
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Rounded.Check, null, tint = accentBlue, modifier = Modifier.size(14.dp))
                        Text(
                            text = if (q.topicTag.isNotBlank()) q.topicTag else "Curriculum & Exam Objective",
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textPrimary,
                        )
                    }

                    val distractors = q.options.mapIndexedNotNull { idx, opt ->
                        if (idx == q.correctOptionIndex) null else ('A' + idx) to opt
                    }
                    if (distractors.isNotEmpty()) {
                        HorizontalDivider(color = palette.softBorder)
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(Icons.Rounded.Checklist, contentDescription = null, tint = accentBlue, modifier = Modifier.size(16.dp))
                            Text(
                                text = "Other Options:",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = accentBlue,
                            )
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            distractors.forEach { (letter, optText) ->
                                Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Rounded.Close, null, tint = CoralRed, modifier = Modifier.padding(top = 2.dp).size(13.dp))
                                    Text(
                                        text = "$letter. $optText",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                    )
                                }
                            }
                        }
                    }

                    HorizontalDivider(color = palette.softBorder)

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Rounded.FactCheck, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(16.dp))
                        Text(
                            text = "Conclusion:",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = accentBlue,
                        )
                    }
                    Text(
                        text = "Correct answer is $correctLetter: $correctOptionText.",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                        color = palette.textPrimary,
                    )
                }
            }
        }
    }
}

@Composable
private fun MiniResultMetric(
    label: String,
    value: String,
    isClassicLight: Boolean,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(6.dp),
        color = if (isClassicLight) SoftCanvas else palette.glassMint.copy(alpha = 0.65f),
        border = BorderStroke(1.dp, palette.accentPrimary.copy(alpha = if (palette.isDark) 0.50f else 0.28f)),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(value, style = MaterialTheme.typography.titleMedium.copy(fontFamily = OutfitFontFamily, fontWeight = FontWeight.Bold), color = palette.textPrimary)
            Text(label, style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
        }
    }
}
