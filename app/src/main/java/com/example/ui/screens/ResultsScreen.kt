package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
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

@Composable
fun ResultsScreen(
    activeSection: ResultsSection,
    results: List<ExamResultRecord>,
    selectedPeriod: String,
    studyTasks: List<StudyTask>,
    plannerFilter: PlannerFilter,
    plannerRange: PlannerRange,
    todayCompletionPercent: Int,
    achievements: List<AchievementBadge>,
    unreadNotifications: Int,
    onSelectSection: (ResultsSection) -> Unit,
    onSelectPeriod: (String) -> Unit,
    onOpenResultDetail: (ExamResultRecord) -> Unit,
    onToggleTask: (String) -> Unit,
    onSelectPlannerFilter: (PlannerFilter) -> Unit,
    onSelectPlannerRange: (PlannerRange) -> Unit,
    onAddTask: () -> Unit,
    onEditTask: (StudyTask) -> Unit,
    onDeleteTask: (String) -> Unit,
    onOpenAchievements: () -> Unit,
    onNotificationsClick: () -> Unit,
    onBack: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val activeBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary

    BackHandler { onBack() }

    val averagePct = remember(results) { if (results.isEmpty()) 0 else results.sumOf { it.percentage } / results.size }
    val passedCount = remember(results) { results.count { it.passed } }
    val totalCorrect = remember(results) { results.sumOf { it.correctCount } }
    val totalAnswered = remember(results) { results.sumOf { (it.correctCount + it.incorrectCount + it.unansweredCount).coerceAtLeast(1) } }
    val totalStudyMinutes = remember(studyTasks) { studyTasks.filter { it.isCompleted }.sumOf { it.durationMinutes } }
    val studyHoursText = remember(totalStudyMinutes) {
        if (totalStudyMinutes in 1..59) "${totalStudyMinutes}m" else "${totalStudyMinutes / 60}h"
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 0.dp, bottom = 44.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        // 1. Crisp White Top Header
        item {
            SmartBlueCurvedHeader(
                title = when (activeSection) {
                    ResultsSection.RESULTS -> strings.resultsTab
                    ResultsSection.ANALYTICS -> strings.analyticsTab
                    ResultsSection.STUDY_PLANNER -> strings.studyPlannerTab
                },
                subtitle = strings.navResults,
                onBack = onBack,
                backTestTag = "results_back_button",
                centerTitle = true,
            ) {
                HeaderCircleActionButton(
                    icon = Icons.Outlined.Notifications,
                    contentDescription = strings.notificationsTitle,
                    onClick = onNotificationsClick,
                    badgeCount = unreadNotifications,
                    modifier = Modifier.testTag("header_notifications_button"),
                )
            }
        }

        // 2. Panel 12 Underline Tab Strip
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = if (isClassicLight) PureWhite else palette.card,
            ) {
                Column {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        ResultsSection.entries.forEach { section ->
                            val selected = section == activeSection
                            val label = when (section) {
                                ResultsSection.RESULTS -> strings.resultsTab
                                ResultsSection.ANALYTICS -> strings.analyticsTab
                                ResultsSection.STUDY_PLANNER -> strings.studyPlannerTab
                            }
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onSelectSection(section) }
                                    .minimumInteractiveComponentSize()
                                    .testTag("results_tab_${section.name.lowercase()}"),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontSize = 13.5.sp,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    ),
                                    color = if (selected) activeBlue else palette.textSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp),
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(0.76f)
                                        .height(3.dp)
                                        .clip(RoundedCornerShape(2.dp))
                                        .background(if (selected) activeBlue else Color.Transparent),
                                )
                            }
                        }
                    }
                    HorizontalDivider(thickness = 2.dp, color = activeBlue.copy(alpha = if (isClassicLight) 0.35f else 0.55f))
                }
            }
        }

        when (activeSection) {
            ResultsSection.RESULTS -> {
                // Panel 12: "Your Performance" card with circular ring + Correct X/Y + Mon-Fri bar chart
                item {
                    PerformanceHeroCard(
                        averagePercent = averagePct,
                        totalCorrect = totalCorrect,
                        totalAnswered = totalAnswered,
                        results = results,
                        selectedPeriod = selectedPeriod,
                        onSelectPeriod = onSelectPeriod,
                        modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                    )
                }

                // Panel 12: "Study Plan" preview card with calendar icon + full-width Royal Blue View Plan CTA
                item {
                    val nextTask = studyTasks.firstOrNull { !it.isCompleted } ?: studyTasks.firstOrNull()
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = ScreenBorderMargin),
                        shape = RoundedCornerShape(6.dp),
                        color = if (isClassicLight) PureWhite else palette.card,
                        border = BorderStroke(1.dp, activeBlue.copy(alpha = if (isClassicLight) 0.35f else 0.70f)),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(
                                    text = "Study Plan",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                )
                                Text(
                                    text = "$todayCompletionPercent% today",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = activeBlue,
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(
                                        text = if (nextTask != null) "Next: ${nextTask.title}" else "Create a personalized study plan",
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = palette.textPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Text(
                                        text = if (nextTask != null) "${nextTask.dueLabel} • ${nextTask.durationMinutes} min" else "Schedule daily sessions to boost your scores",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                    )
                                }
                                Spacer(Modifier.width(10.dp))
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(if (isClassicLight) GlassMint else palette.glassMint)
                                        .border(1.dp, activeBlue.copy(alpha = 0.45f), RoundedCornerShape(6.dp)),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CalendarMonth,
                                        contentDescription = "Study calendar",
                                        tint = activeBlue,
                                        modifier = Modifier.size(22.dp),
                                    )
                                }
                            }

                            PrimaryGreenButton(
                                text = "View Plan",
                                showTrailingArrow = false,
                                onClick = { onSelectSection(ResultsSection.STUDY_PLANNER) },
                                modifier = Modifier.fillMaxWidth(),
                                height = 52.dp,
                            )
                        }
                    }
                }

                // 4 Stat Tiles
                item {
                    ComponentSectionBox(contentPadding = PaddingValues(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            ResultsStatTile(Icons.Rounded.MenuBook, results.size.toString(), strings.totalExams, Modifier.weight(1f))
                            ResultsStatTile(Icons.Rounded.CheckCircle, passedCount.toString(), strings.passedLabel, Modifier.weight(1f))
                            ResultsStatTile(Icons.Rounded.Schedule, studyHoursText, strings.studyTime, Modifier.weight(1f))
                            ResultsStatTile(
                                Icons.Rounded.Star,
                                if (results.isEmpty()) "0.0" else "%.1f".format((averagePct / 20.0).coerceIn(0.0, 5.0)),
                                strings.averageLabel,
                                Modifier.weight(1f),
                            )
                        }
                    }
                }

                // Recent Results List
                item {
                    ComponentSectionBox {
                        SectionTitleRow(
                            title = strings.recentResults,
                            icon = Icons.Rounded.ReceiptLong,
                            actionText = strings.viewAll,
                            onActionClick = { onSelectSection(ResultsSection.ANALYTICS) },
                        )
                        if (results.isEmpty()) {
                            GlassCard(
                                modifier = Modifier.fillMaxWidth(),
                                cornerRadius = 6.dp,
                                containerColor = palette.card,
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(18.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Icon(Icons.Rounded.AssignmentTurnedIn, null, tint = activeBlue, modifier = Modifier.size(30.dp))
                                    Text("No exams completed yet", style = MaterialTheme.typography.titleSmall, color = palette.textPrimary)
                                    Text("Take a Mid, Final, Model, or Entrance exam to see real scores here.", style = MaterialTheme.typography.bodySmall, color = palette.textSecondary, textAlign = TextAlign.Center)
                                }
                            }
                        } else {
                            results.take(4).forEach { result ->
                                ResultRecordCard(
                                    result = result,
                                    onClick = { onOpenResultDetail(result) },
                                )
                            }
                        }
                    }
                }

                // Achievements Quick Card
                item {
                    val unlockedTop = achievements.firstOrNull { it.isUnlocked }
                    val unlockedCount = achievements.count { it.isUnlocked }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = ScreenBorderMargin),
                        shape = RoundedCornerShape(6.dp),
                        color = if (isClassicLight) PureWhite else palette.card,
                        border = BorderStroke(1.dp, activeBlue.copy(alpha = if (isClassicLight) 0.35f else 0.70f)),
                        onClick = onOpenAchievements,
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_trophy_hero),
                                contentDescription = unlockedTop?.title ?: "Achievements Badge",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(58.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .border(1.dp, activeBlue.copy(alpha = 0.40f), RoundedCornerShape(6.dp)),
                            )
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = unlockedTop?.title ?: strings.achievementsTitle,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                )
                                Text(
                                    text = if (unlockedTop != null) "$unlockedCount/${achievements.size} badges unlocked" else "Complete exams & lessons to unlock badges",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textSecondary,
                                )
                            }
                            Text(
                                text = strings.seeAll,
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = activeBlue,
                            )
                        }
                    }
                }
            }

            ResultsSection.ANALYTICS -> {
                item {
                    PerformanceHeroCard(
                        averagePercent = averagePct,
                        totalCorrect = totalCorrect,
                        totalAnswered = totalAnswered,
                        results = results,
                        selectedPeriod = selectedPeriod,
                        onSelectPeriod = onSelectPeriod,
                        modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                    )
                }
                item {
                    AnalyticsDashboardSection(
                        results = results,
                        studyTasks = studyTasks,
                        modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                    )
                }
            }

            ResultsSection.STUDY_PLANNER -> {
                item {
                    StudyPlannerSection(
                        tasks = studyTasks,
                        activeFilter = plannerFilter,
                        activeRange = plannerRange,
                        todayCompletionPercent = todayCompletionPercent,
                        onSelectFilter = onSelectPlannerFilter,
                        onSelectRange = onSelectPlannerRange,
                        onToggleTask = onToggleTask,
                        onAddTask = onAddTask,
                        onEditTask = onEditTask,
                        onDeleteTask = onDeleteTask,
                        modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                    )
                }
            }
        }
    }
}

@Composable
private fun PerformanceHeroCard(
    averagePercent: Int,
    totalCorrect: Int,
    totalAnswered: Int,
    results: List<ExamResultRecord>,
    selectedPeriod: String,
    onSelectPeriod: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val activeBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    var expanded by remember { mutableStateOf(false) }
    val periods = listOf("This Semester", "Last 30 Days", "All Time")

    val weekdayLabels = listOf("Mon", "Tue", "Wed", "Thu", "Fri")
    val barValues = remember(results, averagePercent) {
        if (results.isEmpty()) {
            listOf(0f, 0f, 0f, 0f, 0f)
        } else {
            val recent = results.take(5).reversed()
            List(5) { idx ->
                val item = recent.getOrNull(idx)
                (item?.percentage ?: averagePercent).coerceIn(12, 100) / 100f
            }
        }
    }

    val deltaText = remember(results) {
        if (results.size >= 2) {
            val prevAvg = results.drop(1).sumOf { it.percentage } / (results.size - 1)
            val diff = results.first().percentage - prevAvg
            if (diff >= 0) "↑ +${diff}%" else "↓ ${diff}%"
        } else {
            "--"
        }
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(6.dp),
        color = if (isClassicLight) PureWhite else palette.card,
        border = BorderStroke(1.dp, activeBlue.copy(alpha = if (isClassicLight) 0.35f else 0.70f)),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = strings.yourPerformance,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = palette.textPrimary,
                )
                Box {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (isClassicLight) GlassMint else palette.glassMint,
                        border = BorderStroke(1.dp, activeBlue.copy(alpha = 0.45f)),
                        onClick = { expanded = true },
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(selectedPeriod, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold), color = activeBlue)
                            Icon(Icons.Rounded.KeyboardArrowDown, null, tint = activeBlue, modifier = Modifier.size(16.dp))
                        }
                    }
                    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        periods.forEach { period ->
                            DropdownMenuItem(
                                text = { Text(period) },
                                onClick = {
                                    onSelectPeriod(period)
                                    expanded = false
                                },
                            )
                        }
                    }
                }
            }

            // Panel 12 Row: Circular Progress Ring on left + Correct stats on right
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                CircularProgressRing(
                    percent = averagePercent,
                    size = 90.dp,
                    strokeWidth = 9.dp,
                )
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Correct",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                        color = palette.textSecondary,
                    )
                    Text(
                        text = if (results.isEmpty()) "0 / 0" else "$totalCorrect / $totalAnswered",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontFamily = OutfitFontFamily,
                            fontWeight = FontWeight.ExtraBold,
                        ),
                        color = palette.textPrimary,
                    )
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = if (isClassicLight) GlassMint else palette.glassMint,
                        ) {
                            Text(
                                text = deltaText,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = activeBlue,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                            )
                        }
                        Text(
                            text = if (results.isEmpty()) "Take an exam first" else strings.doingGreatSubtitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.textSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(104.dp)
                            .clip(RoundedCornerShape(6.dp)),
                        shape = RoundedCornerShape(6.dp),
                        color = if (isClassicLight) SoftCanvas else palette.glassMint.copy(alpha = 0.35f),
                        border = BorderStroke(1.dp, activeBlue.copy(alpha = 0.25f)),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.Bottom,
                        ) {
                            weekdayLabels.forEachIndexed { idx, day ->
                                val ratio = barValues.getOrElse(idx) { 0f }
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Bottom,
                                    modifier = Modifier.fillMaxHeight(),
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.Bottom,
                                        horizontalArrangement = Arrangement.spacedBy(3.dp),
                                        modifier = Modifier.weight(1f),
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .width(12.dp)
                                                .fillMaxHeight((ratio * 0.72f).coerceAtLeast(0.08f))
                                                .clip(RoundedCornerShape(topStart = 2.dp, topEnd = 2.dp))
                                                .background(SkyHighlight.copy(alpha = 0.75f)),
                                        )
                                        Box(
                                            modifier = Modifier
                                                .width(12.dp)
                                                .fillMaxHeight(ratio.coerceAtLeast(0.10f))
                                                .clip(RoundedCornerShape(topStart = 2.dp, topEnd = 2.dp))
                                                .background(activeBlue),
                                        )
                                    }
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = day,
                                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                        color = palette.textSecondary,
                                    )
                                }
                            }
                        }
                    }
        }
    }
}

@Composable
private fun ResultsStatTile(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    label: String,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val activeBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    GlassCard(modifier = modifier, cornerRadius = 6.dp, containerColor = palette.card) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Icon(icon, null, tint = activeBlue, modifier = Modifier.size(20.dp))
            Spacer(Modifier.height(4.dp))
            Text(value, style = MaterialTheme.typography.titleLarge.copy(fontFamily = OutfitFontFamily, fontWeight = FontWeight.Bold), color = palette.textPrimary)
            Text(label, style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp), color = palette.textSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun ResultRecordCard(
    result: ExamResultRecord,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val labelText = when {
        result.percentage >= 90 -> "Excellent"
        result.percentage >= 75 -> "Great"
        result.percentage >= 50 -> "Passed"
        else -> "Review"
    }
    GlassCard(
        modifier = modifier.fillMaxWidth(),
        cornerRadius = 6.dp,
        containerColor = palette.card,
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SubjectThumbnail(
                theme = result.theme,
                grade = result.grade,
                stream = result.stream,
                subject = result.subject,
                modifier = Modifier
                    .width(56.dp)
                    .height(74.dp),
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(result.subject, style = MaterialTheme.typography.titleMedium, color = palette.textPrimary)
                Text(result.examTitle, style = MaterialTheme.typography.bodySmall, color = palette.accentPrimary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(2.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.CalendarToday, null, tint = palette.textSecondary, modifier = Modifier.size(12.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("${result.dateLabel} • ${result.durationText}", style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
                }
            }
            Surface(
                shape = RoundedCornerShape(4.dp),
                color = if (result.passed) palette.glassMint else palette.dangerContainer,
                border = BorderStroke(1.dp, if (result.passed) palette.accentPrimary.copy(alpha = 0.55f) else CoralRed.copy(alpha = 0.55f)),
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text("${result.percentage}%", style = MaterialTheme.typography.titleMedium.copy(fontFamily = OutfitFontFamily, fontWeight = FontWeight.Bold), color = if (result.passed) palette.textPrimary else CoralRed)
                    Text(labelText, style = MaterialTheme.typography.labelSmall, color = if (result.passed) palette.accentPrimary else CoralRed)
                }
            }
            Spacer(Modifier.width(6.dp))
            Icon(Icons.Rounded.ChevronRight, "Inspect result", tint = palette.textSecondary)
        }
    }
}

@Composable
private fun AnalyticsDashboardSection(
    results: List<ExamResultRecord>,
    studyTasks: List<StudyTask>,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val subjectAverages = results.groupBy { it.subject }
        .mapValues { (_, list) -> list.sumOf { it.percentage } / list.size }
        .toList()
        .sortedByDescending { it.second }

    val passCount = results.count { it.passed }
    val failCount = (results.size - passCount).coerceAtLeast(0)
    val passRate = if (results.isEmpty()) 0 else (passCount * 100) / results.size
    val strongest = subjectAverages.firstOrNull()
    val weakest = subjectAverages.lastOrNull()

    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            GlassCard(modifier = Modifier.weight(1f), cornerRadius = 6.dp) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Strongest Subject", style = MaterialTheme.typography.labelSmall, color = palette.accentPrimary)
                    Spacer(Modifier.height(4.dp))
                    Text(strongest?.first ?: "No Data Yet", style = MaterialTheme.typography.titleMedium, color = palette.textPrimary)
                    Text("${strongest?.second ?: 0}% avg", style = MaterialTheme.typography.titleLarge.copy(fontFamily = OutfitFontFamily), color = palette.accentPrimary)
                }
            }
            GlassCard(modifier = Modifier.weight(1f), cornerRadius = 6.dp) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Focus Area", style = MaterialTheme.typography.labelSmall, color = GoldAccent)
                    Spacer(Modifier.height(4.dp))
                    Text(weakest?.first ?: "No Data Yet", style = MaterialTheme.typography.titleMedium, color = palette.textPrimary)
                    Text("${weakest?.second ?: 0}% avg", style = MaterialTheme.typography.titleLarge.copy(fontFamily = OutfitFontFamily), color = palette.textPrimary)
                }
            }
        }

        GlassCard(cornerRadius = 6.dp) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text("Subject-Wise Performance", style = MaterialTheme.typography.titleMedium, color = palette.textPrimary)
                Text("Computed from ${results.size} recorded exams", style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
                Spacer(Modifier.height(14.dp))
                if (subjectAverages.isEmpty()) {
                    Text("Complete your first exam to see subject breakdowns.", style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
                } else {
                    subjectAverages.forEach { (subject, pct) ->
                        Column(modifier = Modifier.padding(vertical = 5.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(subject, style = MaterialTheme.typography.labelLarge, color = palette.textPrimary)
                                Text("${pct}%", style = MaterialTheme.typography.labelLarge, color = palette.accentPrimary)
                            }
                            Spacer(Modifier.height(4.dp))
                            LinearProgressIndicator(
                                progress = { pct / 100f },
                                modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(3.dp)),
                                color = palette.accentPrimary,
                                trackColor = palette.mintSurface,
                            )
                        }
                    }
                }
            }
        }

        GlassCard(cornerRadius = 6.dp) {
            Row(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(92.dp), contentAlignment = Alignment.Center) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val sweepPass = 360f * (passRate / 100f)
                        drawArc(color = palette.softBorder, startAngle = -90f, sweepAngle = 360f, useCenter = false, style = Stroke(width = 16f, cap = StrokeCap.Round))
                        drawArc(color = SuccessGreen, startAngle = -90f, sweepAngle = sweepPass, useCenter = false, style = Stroke(width = 16f, cap = StrokeCap.Round))
                    }
                    Text("${passRate}%", style = MaterialTheme.typography.titleLarge.copy(fontFamily = OutfitFontFamily), color = palette.textPrimary)
                }
                Spacer(Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("Exam Success Rate", style = MaterialTheme.typography.titleMedium, color = palette.textPrimary)
                    Spacer(Modifier.height(4.dp))
                    Text("Passed: $passCount exam(s)", style = MaterialTheme.typography.bodySmall, color = SuccessGreen)
                    Text("Needs Review: $failCount exam(s)", style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
                    Text("Planned Tasks Completed: ${studyTasks.count { it.isCompleted }}/${studyTasks.size}", style = MaterialTheme.typography.bodySmall, color = palette.textPrimary)
                }
            }
        }
    }
}

@Composable
private fun StudyPlannerSection(
    tasks: List<StudyTask>,
    activeFilter: PlannerFilter,
    activeRange: PlannerRange,
    todayCompletionPercent: Int,
    onSelectFilter: (PlannerFilter) -> Unit,
    onSelectRange: (PlannerRange) -> Unit,
    onToggleTask: (String) -> Unit,
    onAddTask: () -> Unit,
    onEditTask: (StudyTask) -> Unit,
    onDeleteTask: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val visibleTasks = tasks.filter { task ->
        when (activeFilter) {
            PlannerFilter.COMPLETED -> task.isCompleted
            else -> task.filterBucket == activeFilter && !task.isCompleted || (activeFilter == PlannerFilter.TODAY && task.filterBucket == PlannerFilter.TODAY)
        }
    }

    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        GlassCard(cornerRadius = 6.dp) {
            Row(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                CircularProgressRing(percent = todayCompletionPercent, size = 64.dp, strokeWidth = 6.dp)
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("${activeRange.label} Study Plan", style = MaterialTheme.typography.titleMedium, color = palette.textPrimary)
                    Text("${tasks.count { it.isCompleted }} of ${tasks.size} total tasks complete", style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
                }
                PrimaryGreenButton(
                    text = strings.addTask,
                    leadingIcon = Icons.Rounded.Add,
                    showTrailingArrow = false,
                    onClick = onAddTask,
                    height = 48.dp,
                    testTag = "planner_add_task_button",
                )
            }
        }

        GlassCard(cornerRadius = 6.dp) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PlannerRange.entries.forEach { range ->
                        val selected = range == activeRange
                        Surface(
                            modifier = Modifier.weight(1f).heightIn(min = 44.dp),
                            shape = RoundedCornerShape(6.dp),
                            color = if (selected) palette.accentPrimary else palette.glassMint.copy(alpha = 0.65f),
                            border = BorderStroke(1.dp, if (selected) palette.accentPrimary else palette.accentPrimary.copy(alpha = 0.35f)),
                            onClick = { onSelectRange(range) },
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = range.label,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = if (selected) PureWhite else palette.textPrimary,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 10.dp),
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    PlannerFilter.entries.forEach { filter ->
                        FilterChip(
                            selected = filter == activeFilter,
                            onClick = { onSelectFilter(filter) },
                            shape = RoundedCornerShape(6.dp),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = filter == activeFilter,
                                borderColor = palette.accentPrimary.copy(alpha = 0.35f),
                                selectedBorderColor = palette.accentPrimary,
                                borderWidth = 1.5.dp,
                                selectedBorderWidth = 2.dp,
                            ),
                            label = { Text(filter.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = palette.accentPrimary,
                                selectedLabelColor = PureWhite,
                            ),
                        )
                    }
                }
            }
        }

        if (visibleTasks.isEmpty()) {
            GlassCard(cornerRadius = 6.dp) {
                Column(modifier = Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Rounded.EventAvailable, null, tint = palette.accentPrimary, modifier = Modifier.size(36.dp))
                    Spacer(Modifier.height(6.dp))
                    Text("No tasks in ${activeFilter.label}", style = MaterialTheme.typography.titleSmall, color = palette.textPrimary)
                    Text("Tap ${strings.addTask} to schedule a study session.", style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
                }
            }
        } else {
            visibleTasks.forEach { task ->
                val priorityColor = when (task.priority) {
                    TaskPriority.HIGH -> CoralRed
                    TaskPriority.MEDIUM -> GoldAccent
                    TaskPriority.LOW -> palette.accentPrimary
                }
                GlassCard(cornerRadius = 6.dp, onClick = { onToggleTask(task.id) }) {
                    Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = task.isCompleted,
                            onCheckedChange = { onToggleTask(task.id) },
                            colors = CheckboxDefaults.colors(checkedColor = palette.accentPrimary),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(task.title, style = MaterialTheme.typography.titleSmall, color = palette.textPrimary)
                            Text("${task.subject} • ${task.dueLabel} • ${task.durationMinutes} min", style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
                        }
                        Surface(shape = RoundedCornerShape(4.dp), color = priorityColor.copy(alpha = 0.16f)) {
                            Text(
                                text = task.priority.label,
                                style = MaterialTheme.typography.labelSmall,
                                color = priorityColor,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            )
                        }
                        Spacer(Modifier.width(6.dp))
                        GreenIconBox(icon = Icons.Rounded.Edit, contentDescription = "Edit task", onClick = { onEditTask(task) }, size = 40.dp)
                        Spacer(Modifier.width(4.dp))
                        GreenIconBox(
                            icon = Icons.Rounded.DeleteOutline,
                            contentDescription = "Delete task",
                            onClick = { onDeleteTask(task.id) },
                            size = 40.dp,
                            iconTint = CoralRed,
                        )
                    }
                }
            }
        }
    }
}
