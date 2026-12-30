package com.example.ui.screens

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.HardLessonQuizGenerator
import com.example.model.*
import com.example.ui.components.*
import com.example.ui.localization.LocalAppStrings
import com.example.ui.theme.*
import com.example.util.YouTubeUtils

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CourseDetailScreen(
    course: Course,
    activeSection: CourseSection,
    noteSearchQuery: String,
    activeNoteId: String?,
    flashcardIndex: Int,
    isFlashcardFlipped: Boolean,
    activeFlashcardCategory: String? = null,
    activeVideoId: String?,
    onBack: () -> Unit,
    onSelectSection: (CourseSection) -> Unit,
    onToggleBookmarkCourse: () -> Unit,
    onToggleDownloadCourse: () -> Unit,
    onToggleLessonComplete: (String) -> Unit,
    onNoteSearchChange: (String) -> Unit,
    onSelectNote: (String?) -> Unit,
    onToggleNoteBookmark: (String) -> Unit,
    onSelectFlashcardCategory: (String?) -> Unit = {},
    onOpenChapterFlashcards: (String) -> Unit = {},
    onFlipFlashcard: () -> Unit,
    onNextFlashcard: (Int) -> Unit,
    onPrevFlashcard: (Int) -> Unit,
    onShuffleFlashcards: () -> Unit,
    onMarkFlashcardKnown: (String) -> Unit,
    onMarkFlashcardRevision: (String) -> Unit,
    onSelectVideo: (String?) -> Unit,
    onMarkVideoCompleted: (String) -> Unit,
    activeReadingLessonId: String? = null,
    onOpenLessonReader: (String?) -> Unit = {},
    allCourses: List<Course> = emptyList(),
    onPracticeExam: () -> Unit = {},
    onAddToPlanner: () -> Unit = {},
    onOpenRelatedCourse: (String) -> Unit = {},
    activeQuizLessonId: String? = null,
    onSelectQuizLesson: (String?) -> Unit = {},
    onOpenQuizForLesson: (String) -> Unit = {},
    textbooks: List<TextbookItem> = emptyList(),
    onEnsureTextbookLoaded: (String) -> Unit = {},
    courseExams: List<ExamItem> = emptyList(),
    onStartCourseExam: (String, ExamMode) -> Unit = { _, _ -> },
    isFreeTier: Boolean = false,
    referralEnabled: Boolean = true,
    onUpgradeToBasic: () -> Unit = {},
    appControls: com.example.data.AppControlSettings = com.example.data.AppControlSettings(),
    isAdmin: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current

    BackHandler {
        when {
            activeReadingLessonId != null -> onOpenLessonReader(null)
            activeNoteId != null -> onSelectNote(null)
            else -> onBack()
        }
    }

    var activeTextbook by remember { mutableStateOf<TextbookItem?>(null) }
    val matchingTextbooks = remember(textbooks, course.grade, course.subject) {
        textbooks.filter {
            it.grade == course.grade &&
                it.subject.equals(course.subject, ignoreCase = true)
        }
    }

    var overflowMenuExpanded by remember { mutableStateOf(false) }
    var feedbackMessage by remember { mutableStateOf<String?>(null) }
    var quizSelectedAnswers by remember(course.id) { mutableStateOf<Map<String, Int>>(emptyMap()) }

    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val primaryAccent = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val softBadgeBg = if (isClassicLight) GlassMint else palette.glassMint
    val borderStrokeColor = palette.softBorder
    val pageBg = if (isClassicLight) PureWhite else palette.canvas

    val completedCount = course.lessons.count { it.isCompleted }
    val totalCount = course.lessons.size.coerceAtLeast(1)
    val summaryText = remember(course.description) {
        val raw = course.description.trim()
        val idx = raw.indexOf(':')
        if (idx in 1..38 && raw.startsWith("Grade ", ignoreCase = true)) {
            raw.substring(idx + 1).trim().replaceFirstChar { it.uppercaseChar() }
        } else {
            raw
        }
    }
    val learnHighlights = remember(course.lessons, course.overviewSummary) {
        val fromLessons = course.lessons.take(4).map { it.title.trim() }.filter { it.isNotEmpty() }
        if (fromLessons.isNotEmpty()) fromLessons else listOf(
            "Core syllabus principles",
            "Problem solving & analytical skills",
            "Worked textbook examples",
            "National exam readiness",
        )
    }
    val nextSuggestedLesson = remember(course.lessons) {
        course.lessons.firstOrNull { !it.isCompleted && !it.isLocked } ?: course.lessons.firstOrNull()
    }
    val relatedCourses = remember(allCourses, course) {
        allCourses.filter {
            it.grade == course.grade &&
                it.stream == course.stream &&
                it.id != course.id &&
                it.isPublished &&
                !it.isAdminPrivate
        }.sortedBy { if (it.curriculumOrder > 0) it.curriculumOrder else Int.MAX_VALUE }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = pageBg,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            val headerBrush = if (palette.isDark) {
                Brush.horizontalGradient(listOf(Color(0xFF0A4D2A), Color(0xFF0D6337), Color(0xFF107A45)))
            } else {
                Brush.horizontalGradient(listOf(GreenForestDeep, EmeraldGreen, GreenVibrantPrimary))
            }
            val chromeBorder = PureWhite.copy(alpha = 0.35f)
            val actionShape = RoundedCornerShape(6.dp)
            val actionBg = PureWhite.copy(alpha = 0.16f)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(headerBrush)
                    .statusBarsPadding(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = ScreenBorderMargin, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Surface(
                        shape = actionShape,
                        color = actionBg,
                        border = BorderStroke(1.dp, chromeBorder),
                        onClick = onBack,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("course_detail_back_button"),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back",
                                tint = PureWhite,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Surface(
                            shape = actionShape,
                            color = actionBg,
                            border = BorderStroke(1.dp, chromeBorder),
                            onClick = { feedbackMessage = "Course link copied for sharing" },
                            modifier = Modifier.size(48.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Outlined.Share,
                                    contentDescription = "Share course",
                                    tint = PureWhite,
                                    modifier = Modifier.size(21.dp),
                                )
                            }
                        }
                        Surface(
                            shape = actionShape,
                            color = actionBg,
                            border = BorderStroke(1.dp, chromeBorder),
                            onClick = onToggleBookmarkCourse,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("course_detail_bookmark_button"),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = if (course.isFavorite) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                                    contentDescription = "Bookmark Course",
                                    tint = if (course.isFavorite) GoldAccent else PureWhite,
                                    modifier = Modifier.size(22.dp),
                                )
                            }
                        }
                        Box {
                            Surface(
                                shape = actionShape,
                                color = actionBg,
                                border = BorderStroke(1.dp, chromeBorder),
                                onClick = { overflowMenuExpanded = true },
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("course_detail_more_button"),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Rounded.MoreVert,
                                        contentDescription = "More course actions",
                                        tint = PureWhite,
                                        modifier = Modifier.size(22.dp),
                                    )
                                }
                            }
                            DropdownMenu(
                                expanded = overflowMenuExpanded,
                                onDismissRequest = { overflowMenuExpanded = false },
                            ) {
                                DropdownMenuItem(
                                    text = { Text(if (course.isDownloaded) "Remove Offline Download" else "Save for Offline Study") },
                                    onClick = {
                                        overflowMenuExpanded = false
                                        onToggleDownloadCourse()
                                        feedbackMessage = if (course.isDownloaded) "Offline cache updated" else "Saved offline!"
                                    },
                                )
                                DropdownMenuItem(
                                    text = { Text("Open Unit Quizzes") },
                                    onClick = {
                                        overflowMenuExpanded = false
                                        onSelectSection(CourseSection.QUIZZES)
                                    },
                                )
                                DropdownMenuItem(
                                    text = { Text("Open Practice Exam") },
                                    onClick = {
                                        overflowMenuExpanded = false
                                        onPracticeExam()
                                    },
                                )
                                DropdownMenuItem(
                                    text = { Text("Add to Study Planner") },
                                    onClick = {
                                        overflowMenuExpanded = false
                                        onAddToPlanner()
                                    },
                                )
                            }
                        }
                    }
                }
                HorizontalDivider(thickness = 2.dp, color = PureWhite.copy(alpha = 0.25f))
            }
        },
        bottomBar = {
            if (activeSection == CourseSection.SUBJECTS || activeSection == CourseSection.ABOUT) {
                Surface(
                    color = if (isClassicLight) GlassMint else palette.card,
                    border = BorderStroke(1.dp, primaryAccent.copy(alpha = if (isClassicLight) 0.42f else 0.65f)),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = ScreenBorderMargin, vertical = 12.dp),
                    ) {
                        PrimaryGreenButton(
                            text = if (completedCount > 0) "Continue Course" else "Start Course",
                            onClick = { nextSuggestedLesson?.let { onOpenLessonReader(it.id) } },
                            modifier = Modifier.fillMaxWidth(),
                            height = 56.dp,
                            showTrailingArrow = true,
                            testTag = "course_continue_button",
                        )
                    }
                }
            }
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(top = 14.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            val activeFeedbackMessage = feedbackMessage
            if (activeFeedbackMessage != null) {
                item(key = "detail_feedback") {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = ScreenBorderMargin),
                        shape = RoundedCornerShape(6.dp),
                        color = softBadgeBg,
                        border = BorderStroke(1.dp, primaryAccent.copy(alpha = 0.55f)),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(Icons.Rounded.CheckCircle, null, tint = primaryAccent, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = activeFeedbackMessage,
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textPrimary,
                                modifier = Modifier.weight(1f),
                            )
                            SecondaryGreenButton(text = "OK", onClick = { feedbackMessage = null }, height = 42.dp)
                        }
                    }
                }
            }

            // 1. Separated Book Cover Hero Showcase + Title + Rating + Hours
            item(key = "detail_hero") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = ScreenBorderMargin),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = softBadgeBg,
                        border = BorderStroke(1.dp, primaryAccent.copy(alpha = 0.45f)),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            SeparatedCourseCover(
                                grade = course.grade,
                                stream = course.stream,
                                subject = course.subject,
                                contentDescription = "${course.grade.label} ${course.subject} cover",
                                cornerRadius = 8.dp,
                                borderColor = primaryAccent.copy(alpha = 0.55f),
                                modifier = Modifier.size(width = 110.dp, height = 146.dp),
                            )
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = GreenForestDeep,
                                ) {
                                    Text(
                                        text = "${course.grade.label}${if (course.stream != AcademicStream.GENERAL) " • ${course.stream.shortLabel}" else ""}",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = PureWhite,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                                    )
                                }
                                Text(
                                    text = course.title,
                                    style = MaterialTheme.typography.headlineSmall.copy(
                                        fontSize = 21.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        lineHeight = 26.sp,
                                    ),
                                    color = palette.textPrimary,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Rounded.Star, null, tint = GoldAccent, modifier = Modifier.size(17.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = "4.8",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = palette.textPrimary,
                                    )
                                    Text(
                                        text = " (${(totalCount * 1100 + 2400) / 1000}K) • ${course.durationText}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = palette.textSecondary,
                                    )
                                }
                                Text(
                                    text = "$totalCount Units • ${course.notes.size} Notes • ${course.flashcards.size} Flashcards",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                    color = primaryAccent,
                                )
                            }
                        }
                    }
                }
            }

            // 2. Panel 7 Underline Tabs: Subject | Notes | Quizzes | Flashcards | Videos
            item(key = "detail_section_tabs") {
                CourseSectionSegmentedBar(
                    activeSection = activeSection,
                    onSelectSection = onSelectSection,
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            when (activeSection) {
                CourseSection.SUBJECTS -> {
                    // About This Course + What You'll Learn (Enlarged 16sp+ readable styling)
                    item(key = "detail_about_summary") {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = ScreenBorderMargin),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = palette.card,
                                border = BorderStroke(1.dp, borderStrokeColor),
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Text(
                                        text = "About This Course",
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 18.sp,
                                        ),
                                        color = palette.textPrimary,
                                    )
                                    Text(
                                        text = course.overviewSummary.ifBlank { summaryText },
                                        style = MaterialTheme.typography.bodyLarge.copy(
                                            fontSize = 16.sp,
                                            lineHeight = 25.sp,
                                        ),
                                        color = palette.textSecondary,
                                    )
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = palette.card,
                                border = BorderStroke(1.dp, borderStrokeColor),
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Text(
                                        text = "What You'll Learn",
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 18.sp,
                                        ),
                                        color = palette.textPrimary,
                                    )
                                    learnHighlights.forEach { itemTitle ->
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.CheckCircle,
                                                contentDescription = null,
                                                tint = primaryAccent,
                                                modifier = Modifier.size(20.dp),
                                            )
                                            Text(
                                                text = itemTitle,
                                                style = MaterialTheme.typography.bodyLarge.copy(
                                                    fontSize = 16.sp,
                                                    lineHeight = 23.sp,
                                                    fontWeight = FontWeight.Medium,
                                                ),
                                                color = palette.textPrimary,
                                            )
                                        }
                                    }
                                }
                            }

                            // Compact Progress Strip
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = if (isClassicLight) SoftCanvas else palette.card,
                                border = BorderStroke(1.dp, borderStrokeColor),
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(
                                            text = strings.yourProgress,
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                            color = palette.textPrimary,
                                        )
                                        Text(
                                            text = "$completedCount/$totalCount Chapters • ${course.progressPercent}%",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                            color = primaryAccent,
                                        )
                                    }
                                    LinearProgressIndicator(
                                        progress = { course.progressPercent / 100f },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(8.dp)
                                            .clip(RoundedCornerShape(3.dp)),
                                        color = primaryAccent,
                                        trackColor = if (isClassicLight) Color(0xFFE2E8F0) else palette.mintSurface,
                                    )
                                }
                            }

                            Text(
                                text = "Course Curriculum ($totalCount Chapters)",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                ),
                                color = palette.textPrimary,
                            )
                        }
                    }

                    // Expandable Chapters List
                    items(course.lessons.size, key = { idx -> course.lessons[idx].id }) { index ->
                        val lesson = course.lessons[index]
                        val linkedVideo = course.videos.firstOrNull {
                            it.id == "vid_${lesson.id}" || it.number == lesson.number
                        } ?: course.videos.getOrNull(index)

                        val chapterCardCount = remember(course.flashcards, lesson.title) {
                            val matching = course.flashcards.count { it.category.equals(lesson.title, ignoreCase = true) }
                            if (matching > 0) matching else course.flashcards.size
                        }
                        val isUnitLockedForFree = isFreeTier && (
                            !appControls.freePreviewEnabled ||
                                (lesson.number > com.example.data.AccessPolicy.FREE_UNIT_LIMIT && index > 0)
                            )
                        if (isUnitLockedForFree) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = palette.lockedBg,
                                border = BorderStroke(1.4.dp, GoldAccent.copy(alpha = 0.55f)),
                                onClick = onUpgradeToBasic,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = ScreenBorderMargin)
                                    .testTag("locked_unit_${lesson.id}"),
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = GoldAccent.copy(alpha = 0.20f),
                                        modifier = Modifier.size(44.dp),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(Icons.Rounded.Lock, "Locked unit", tint = GoldAccent, modifier = Modifier.size(22.dp))
                                        }
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "Unit ${lesson.number}: ${lesson.title}",
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            color = palette.textPrimary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        Text(
                                            text = "Free tier includes Unit 1 • Pay 300 Br or invite 25 paid friends",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = palette.textSecondary,
                                        )
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = GoldAccent,
                                    ) {
                                        Text(
                                            text = "Unlock",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                            color = PureWhite,
                                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                                        )
                                    }
                                }
                            }
                        } else {
                            ChapterTimelineAccordionRow(
                                lesson = lesson,
                                linkedVideo = linkedVideo,
                                courseTheme = course.theme,
                                isFirst = index == 0,
                                isLast = index == course.lessons.lastIndex,
                                initiallyExpanded = index == 0,
                                flashcardCount = chapterCardCount,
                                onPlayVideo = { vidId ->
                                    if (vidId != null) onSelectVideo(vidId)
                                },
                                onOpenNotes = { onOpenLessonReader(lesson.id) },
                                onOpenFlashcards = { onOpenChapterFlashcards(lesson.title) },
                                onOpenQuiz = { onOpenQuizForLesson(lesson.id) },
                                onToggleComplete = { onToggleLessonComplete(lesson.id) },
                                modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            )
                        }
                    }

                    // Course Mid & Final Exams Section (Dedicated per course; locked for Free Tier)
                    if (courseExams.isNotEmpty()) {
                        item(key = "course_mid_final_exams_section") {
                            if (isFreeTier) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = GoldAccent.copy(alpha = 0.12f),
                                    border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.65f)),
                                    onClick = onUpgradeToBasic,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = ScreenBorderMargin)
                                        .testTag("free_mid_final_locked_banner"),
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    ) {
                                        Icon(Icons.Rounded.Lock, "Mid and Final locked", tint = GoldAccent, modifier = Modifier.size(24.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "Mid & Final Exams Locked (Free Tier)",
                                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                                color = palette.textPrimary,
                                            )
                                            Text(
                                                text = if (referralEnabled) {
                                                    "Pay 300 Birr or invite 25 paid students to unlock Basic Mode for Mid, Final & 2013/2016–2018 exams."
                                                } else {
                                                    "Pay 300 Birr to unlock Basic Mode for Mid, Final & 2013/2016–2018 exams."
                                                },
                                                style = MaterialTheme.typography.bodySmall,
                                                color = palette.textSecondary,
                                            )
                                        }
                                    }
                                }
                            } else {
                                CourseExamsSectionCard(
                                    subject = course.subject,
                                    courseExams = courseExams,
                                    onStartCourseExam = onStartCourseExam,
                                    onAllExams = { onSelectSection(CourseSection.EXAMS) },
                                    modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                                )
                            }
                        }
                    }

                    // Course Textbooks Card(s) at the end of Course Units
                    if (matchingTextbooks.isNotEmpty()) {
                        item(key = "course_textbooks_section") {
                            if (!isAdmin && !appControls.textbooksEnabled) {
                                ModuleDisabledNoticeCard(
                                    title = "Textbooks Temporarily Unavailable",
                                    message = "The admin has temporarily disabled digital textbooks. Please check back later.",
                                    modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                                )
                            } else {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = ScreenBorderMargin),
                                    verticalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    SectionTitleRow(
                                        title = "${course.subject} Textbook",
                                        icon = Icons.Rounded.LibraryBooks,
                                        actionText = "${matchingTextbooks.size} Book(s)",
                                    )
                                    matchingTextbooks.forEach { book ->
                                        TextbookShelfCard(
                                            book = book,
                                            activeBlue = primaryAccent,
                                            cardBg = if (isClassicLight) PureWhite else palette.card,
                                            cardBorder = primaryAccent.copy(alpha = if (isClassicLight) 0.42f else 0.72f),
                                            isClassicLight = isClassicLight,
                                            onOpen = { activeTextbook = book },
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Quick Study Tools + Related Courses
                    item(key = "detail_tools_and_related") {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = ScreenBorderMargin),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                SecondaryGreenButton(
                                    text = "Practice Exam",
                                    leadingIcon = Icons.Rounded.AssignmentTurnedIn,
                                    onClick = onPracticeExam,
                                    modifier = Modifier.weight(1f),
                                    height = 50.dp,
                                    testTag = "course_practice_exam_button",
                                )
                                SecondaryGreenButton(
                                    text = "Study Planner",
                                    leadingIcon = Icons.Rounded.CalendarMonth,
                                    onClick = onAddToPlanner,
                                    modifier = Modifier.weight(1f),
                                    height = 50.dp,
                                    testTag = "course_add_planner_button",
                                )
                            }

                            if (relatedCourses.isNotEmpty()) {
                                Text(
                                    text = "More in ${course.grade.label}",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                )
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                ) {
                                    relatedCourses.forEach { sibling ->
                                        Surface(
                                            modifier = Modifier
                                                .width(164.dp)
                                                .testTag("related_course_${sibling.id}"),
                                            shape = RoundedCornerShape(6.dp),
                                            color = if (isClassicLight) PureWhite else palette.card,
                                            border = BorderStroke(1.dp, borderStrokeColor),
                                            onClick = { onOpenRelatedCourse(sibling.id) },
                                        ) {
                                            Column(modifier = Modifier.padding(10.dp)) {
                                                CourseCardArtwork(
                                                    theme = sibling.theme,
                                                    grade = sibling.grade,
                                                    stream = sibling.stream,
                                                    subject = sibling.subject,
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .height(176.dp),
                                                )
                                                Spacer(modifier = Modifier.height(8.dp))
                                                Text(
                                                    text = sibling.title,
                                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                                    color = palette.textPrimary,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis,
                                                )
                                                Text(
                                                    text = "${sibling.lessons.size} Chapters • ${sibling.durationText}",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = palette.textSecondary,
                                                    maxLines = 1,
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                CourseSection.NOTES -> {
                    item {
                        if (!isAdmin && !appControls.notesAndFlashcardsEnabled) {
                            ModuleDisabledNoticeCard(
                                title = "Notes Temporarily Unavailable",
                                message = "The admin has temporarily disabled course notes. Please check back later.",
                                modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            )
                        } else {
                            CourseNotesSection(
                                notes = course.notes,
                                searchQuery = noteSearchQuery,
                                activeNoteId = activeNoteId,
                                onSearchChange = onNoteSearchChange,
                                onSelectNote = onSelectNote,
                                onToggleBookmark = onToggleNoteBookmark,
                                grade = course.grade,
                                stream = course.stream,
                                subject = course.subject,
                                isFreeTier = isFreeTier,
                                freePreviewEnabled = appControls.freePreviewEnabled,
                                referralEnabled = referralEnabled,
                                onUpgradeToBasic = onUpgradeToBasic,
                                modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            )
                        }
                    }
                }

                CourseSection.QUIZZES -> {
                    if (!isAdmin && !appControls.quizzesEnabled) {
                        item(key = "course_quizzes_admin_disabled") {
                            ModuleDisabledNoticeCard(
                                title = "Quizzes Temporarily Unavailable",
                                message = "The admin has temporarily disabled instant quizzes. Please check back later.",
                                modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            )
                        }
                    } else if (isFreeTier && !appControls.freePreviewEnabled) {
                        item(key = "course_quizzes_free_preview_paused") {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = GoldAccent.copy(alpha = 0.14f),
                                border = BorderStroke(1.dp, GoldAccent),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = ScreenBorderMargin)
                                    .testTag("free_quiz_preview_paused_card"),
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(22.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Icon(Icons.Rounded.Lock, "Quizzes locked", tint = GoldAccent, modifier = Modifier.size(38.dp))
                                    Text(
                                        text = "Free Quiz Preview Paused",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                        color = palette.textPrimary,
                                        textAlign = TextAlign.Center,
                                    )
                                    Text(
                                        text = if (referralEnabled) {
                                            "The admin paused free quiz previews. Pay 300 Birr or invite 25 approved & paid friends to unlock all 40 hard quizzes per unit."
                                        } else {
                                            "The admin paused free quiz previews. Pay 300 Birr to unlock all 40 hard quizzes per unit."
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                        textAlign = TextAlign.Center,
                                    )
                                    PrimaryGreenButton(
                                        text = "Unlock Basic Mode (300 Birr)",
                                        leadingIcon = Icons.Rounded.WorkspacePremium,
                                        showTrailingArrow = false,
                                        onClick = onUpgradeToBasic,
                                        modifier = Modifier.fillMaxWidth(),
                                        height = 48.dp,
                                    )
                                }
                            }
                        }
                    } else {
                    val activeQuizLesson = activeQuizLessonId?.let { targetId ->
                        course.lessons.firstOrNull { it.id == targetId }
                    } ?: course.lessons.firstOrNull()
                    val allLessonExercises = if (activeQuizLesson != null) {
                        HardLessonQuizGenerator.build40HardQuizzes(course, activeQuizLesson, courseExams)
                            .map { activeQuizLesson.title to it }
                    } else {
                        emptyList()
                    }
                    val isQuizCapped = isFreeTier && allLessonExercises.size > com.example.data.AccessPolicy.FREE_QUIZ_LIMIT
                    val displayedExercises = if (isQuizCapped) {
                        allLessonExercises.take(com.example.data.AccessPolicy.FREE_QUIZ_LIMIT)
                    } else {
                        allLessonExercises
                    }
                    val totalQ = displayedExercises.size
                    val answeredCount = displayedExercises.count { (_, ex) -> quizSelectedAnswers.containsKey(ex.id) }
                    val correctCount = displayedExercises.count { (_, ex) -> quizSelectedAnswers[ex.id] == ex.correctOptionIndex }
                    val wrongCount = (answeredCount - correctCount).coerceAtLeast(0)
                    val accuracyPercent = if (answeredCount > 0) (correctCount * 100) / answeredCount else 0

                    item(key = "course_quiz_header") {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = ScreenBorderMargin),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            if (courseExams.isNotEmpty() && !isFreeTier) {
                                CourseExamsSectionCard(
                                    subject = course.subject,
                                    courseExams = courseExams,
                                    onStartCourseExam = onStartCourseExam,
                                    onAllExams = { onSelectQuizLesson(course.lessons.firstOrNull()?.id) },
                                )
                            }
                            CourseQuizHeaderCard(
                                course = course,
                                activeLesson = activeQuizLesson,
                                totalCount = totalQ,
                                answeredCount = answeredCount,
                                correctCount = correctCount,
                                wrongCount = wrongCount,
                                accuracyPercent = accuracyPercent,
                                isFreeTier = isFreeTier,
                                onSelectLesson = onSelectQuizLesson,
                                onResetCurrent = {
                                    val idsToClear = displayedExercises.map { it.second.id }.toSet()
                                    quizSelectedAnswers = quizSelectedAnswers - idsToClear
                                },
                            )
                        }
                    }

                    if (displayedExercises.isEmpty()) {
                        item(key = "course_quiz_empty") {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = palette.card,
                                border = BorderStroke(1.dp, palette.softBorder),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = ScreenBorderMargin),
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Icon(Icons.Rounded.AssignmentTurnedIn, null, tint = primaryAccent, modifier = Modifier.size(38.dp))
                                    Text(
                                        text = "No lessons available yet in this course.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = palette.textSecondary,
                                        textAlign = TextAlign.Center,
                                    )
                                    PrimaryGreenButton(
                                        text = "Open ${course.subject} Exam",
                                        onClick = onPracticeExam,
                                        height = 48.dp,
                                    )
                                }
                            }
                        }
                    } else {
                        items(
                            count = displayedExercises.size,
                            key = { idx -> "hq_${displayedExercises[idx].second.id}" },
                        ) { idx ->
                            val (unitTitle, ex) = displayedExercises[idx]
                            InstantQuizQuestionCard(
                                questionNumber = idx + 1,
                                unitTitle = unitTitle,
                                exercise = ex,
                                chosenIndex = quizSelectedAnswers[ex.id],
                                onSelectOption = { optIdx ->
                                    quizSelectedAnswers = quizSelectedAnswers + (ex.id to optIdx)
                                },
                                modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            )
                        }
                        if (isQuizCapped) {
                            item(key = "course_quiz_free_cap_card") {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = GoldAccent.copy(alpha = 0.14f),
                                    border = BorderStroke(1.dp, GoldAccent),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = ScreenBorderMargin)
                                        .testTag("free_quiz_upgrade_card"),
                                ) {
                                    Column(
                                        modifier = Modifier.padding(16.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(10.dp),
                                    ) {
                                        Icon(Icons.Rounded.Lock, "More quizzes locked", tint = GoldAccent, modifier = Modifier.size(30.dp))
                                        Text(
                                            text = "Questions 10–${allLessonExercises.size} Locked (Free Tier)",
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                            color = palette.textPrimary,
                                            textAlign = TextAlign.Center,
                                        )
                                        Text(
                                            text = if (referralEnabled) {
                                                "Free accounts include 9 instant quizzes from Chapter 1. Pay 300 Birr or invite 25 approved & paid friends to unlock all 40 hard quizzes!"
                                            } else {
                                                "Free accounts include 9 instant quizzes from Chapter 1. Pay 300 Birr to unlock all 40 hard quizzes!"
                                            },
                                            style = MaterialTheme.typography.bodySmall,
                                            color = palette.textSecondary,
                                            textAlign = TextAlign.Center,
                                        )
                                        PrimaryGreenButton(
                                            text = "Unlock Basic Mode (300 Birr)",
                                            leadingIcon = Icons.Rounded.WorkspacePremium,
                                            showTrailingArrow = false,
                                            onClick = onUpgradeToBasic,
                                            height = 48.dp,
                                            testTag = "free_quiz_unlock_button",
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                }

                CourseSection.FLASHCARDS -> {
                    item {
                        if (!isAdmin && !appControls.notesAndFlashcardsEnabled) {
                            ModuleDisabledNoticeCard(
                                title = "Flashcards Temporarily Unavailable",
                                message = "The admin has temporarily disabled flashcards. Please check back later.",
                                modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            )
                        } else if (isFreeTier && !appControls.freePreviewEnabled) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = GoldAccent.copy(alpha = 0.14f),
                                border = BorderStroke(1.dp, GoldAccent),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = ScreenBorderMargin)
                                    .testTag("free_flashcards_preview_paused_card"),
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(22.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Icon(Icons.Rounded.Lock, "Flashcards locked", tint = GoldAccent, modifier = Modifier.size(38.dp))
                                    Text(
                                        text = "Free Flashcard Preview Paused",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                        color = palette.textPrimary,
                                        textAlign = TextAlign.Center,
                                    )
                                    Text(
                                        text = if (referralEnabled) {
                                            "The admin paused free flashcard previews. Pay 300 Birr or invite 25 approved & paid friends to unlock all flashcards."
                                        } else {
                                            "The admin paused free flashcard previews. Pay 300 Birr to unlock all flashcards."
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                        textAlign = TextAlign.Center,
                                    )
                                    PrimaryGreenButton(
                                        text = "Unlock Basic Mode (300 Birr)",
                                        leadingIcon = Icons.Rounded.WorkspacePremium,
                                        showTrailingArrow = false,
                                        onClick = onUpgradeToBasic,
                                        modifier = Modifier.fillMaxWidth(),
                                        height = 48.dp,
                                    )
                                }
                            }
                        } else {
                            val firstLessonTitle = course.lessons.firstOrNull()?.title
                            val freeBaseCards = remember(course.flashcards, firstLessonTitle, isFreeTier) {
                                if (!isFreeTier) {
                                    course.flashcards
                                } else {
                                    val ch1 = if (!firstLessonTitle.isNullOrBlank()) {
                                        course.flashcards.filter { it.category.equals(firstLessonTitle, ignoreCase = true) }
                                    } else {
                                        emptyList()
                                    }
                                    if (ch1.isNotEmpty()) ch1 else course.flashcards
                                }
                            }
                            val filteredFlashcards = remember(freeBaseCards, activeFlashcardCategory, isFreeTier) {
                                if (isFreeTier || activeFlashcardCategory.isNullOrBlank()) {
                                    freeBaseCards
                                } else {
                                    freeBaseCards.filter {
                                        it.category.equals(activeFlashcardCategory, ignoreCase = true)
                                    }.ifEmpty { freeBaseCards }
                                }
                            }
                            CourseFlashcardsSection(
                                lessons = course.lessons,
                                allFlashcards = course.flashcards,
                                flashcards = filteredFlashcards,
                                activeCategory = activeFlashcardCategory,
                                onSelectCategory = { cat ->
                                    if (isFreeTier && !cat.isNullOrBlank() && firstLessonTitle != null && !cat.equals(firstLessonTitle, ignoreCase = true)) {
                                        onUpgradeToBasic()
                                    } else {
                                        onSelectFlashcardCategory(cat)
                                    }
                                },
                                currentIndex = flashcardIndex,
                                isFlipped = isFlashcardFlipped,
                                onFlip = onFlipFlashcard,
                                onNext = { onNextFlashcard(filteredFlashcards.size) },
                                onPrev = { onPrevFlashcard(filteredFlashcards.size) },
                                onShuffle = onShuffleFlashcards,
                                onMarkKnown = onMarkFlashcardKnown,
                                onMarkRevision = onMarkFlashcardRevision,
                                isFreeTier = isFreeTier,
                                referralEnabled = referralEnabled,
                                onUpgradeToBasic = onUpgradeToBasic,
                                modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            )
                        }
                    }
                }

                CourseSection.EXAMS -> {
                    if (!isAdmin && !appControls.examsEnabled) {
                        item(key = "course_exams_admin_disabled") {
                            ModuleDisabledNoticeCard(
                                title = "Exams Temporarily Unavailable",
                                message = "The admin has temporarily disabled exams. Please check back later.",
                                modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            )
                        }
                    } else if (isFreeTier) {
                        item(key = "course_exams_tab_free_locked") {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = ScreenBorderMargin)
                                    .testTag("free_course_exams_locked_card"),
                                shape = RoundedCornerShape(14.dp),
                                color = GoldAccent.copy(alpha = 0.14f),
                                border = BorderStroke(1.dp, GoldAccent),
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(22.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Lock,
                                        contentDescription = "Exams locked",
                                        tint = GoldAccent,
                                        modifier = Modifier.size(38.dp),
                                    )
                                    Text(
                                        text = "Mid & Final Exams Locked",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                        color = palette.textPrimary,
                                        textAlign = TextAlign.Center,
                                    )
                                    Text(
                                        text = if (referralEnabled) {
                                            "Free accounts cannot attempt Mid or Final exams. Pay 300 Birr or invite 25 approved & paid friends to unlock Basic Mode."
                                        } else {
                                            "Free accounts cannot attempt Mid or Final exams. Pay 300 Birr to unlock Basic Mode."
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                        textAlign = TextAlign.Center,
                                    )
                                    PrimaryGreenButton(
                                        text = "Unlock Basic Mode (300 Birr)",
                                        leadingIcon = Icons.Rounded.WorkspacePremium,
                                        showTrailingArrow = false,
                                        onClick = onUpgradeToBasic,
                                        modifier = Modifier.fillMaxWidth(),
                                        height = 48.dp,
                                        testTag = "free_course_exams_unlock_button",
                                    )
                                }
                            }
                        }
                    } else if (courseExams.isNotEmpty()) {
                        item(key = "course_exams_tab_section") {
                            CourseExamsSectionCard(
                                subject = course.subject,
                                courseExams = courseExams,
                                onStartCourseExam = onStartCourseExam,
                                onAllExams = null,
                                modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            )
                        }
                    } else {
                        item(key = "course_exams_tab_empty") {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = ScreenBorderMargin),
                                shape = RoundedCornerShape(8.dp),
                                color = palette.card,
                                border = BorderStroke(1.dp, palette.softBorder),
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.AssignmentTurnedIn,
                                        contentDescription = null,
                                        tint = primaryAccent,
                                        modifier = Modifier.size(36.dp),
                                    )
                                    Text(
                                        text = "${course.subject} Mid & Final Exams",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = palette.textPrimary,
                                    )
                                    Text(
                                        text = "Browse the Exam Hub for National Entrance & Model exams by year (1995–2018 E.C.).",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                        textAlign = TextAlign.Center,
                                    )
                                    PrimaryGreenButton(
                                        text = "Open Exam Hub",
                                        onClick = onPracticeExam,
                                        height = 48.dp,
                                        showTrailingArrow = true,
                                    )
                                }
                            }
                        }
                    }
                }

                CourseSection.ABOUT -> {
                    item {
                        CourseAboutSection(
                            course = course,
                            allCourses = allCourses,
                            onToggleDownload = onToggleDownloadCourse,
                            onOpenFlashcards = { onSelectSection(CourseSection.FLASHCARDS) },
                            onPracticeExam = onPracticeExam,
                            onAddToPlanner = onAddToPlanner,
                            onOpenRelatedCourse = onOpenRelatedCourse,
                            modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                        )
                    }
                }
            }
        }
    }

    val readingLesson = activeReadingLessonId?.let { lid -> course.lessons.firstOrNull { it.id == lid } }
    if (readingLesson != null) {
        LessonReaderDialog(
            course = course,
            lesson = readingLesson,
            onToggleComplete = { onToggleLessonComplete(readingLesson.id) },
            onSelectLesson = { targetId -> onOpenLessonReader(targetId) },
            onToggleBookmarkCourse = onToggleBookmarkCourse,
            onOpenUnitQuiz = {
                onOpenLessonReader(null)
                onOpenQuizForLesson(readingLesson.id)
            },
            onDismiss = { onOpenLessonReader(null) },
        )
    }

    activeTextbook?.let { book ->
        if (isAdmin || appControls.textbooksEnabled) {
            TextbookViewerDialog(
                book = book,
                activeBlue = primaryAccent,
                cardBg = if (isClassicLight) PureWhite else palette.card,
                cardBorder = primaryAccent.copy(alpha = if (isClassicLight) 0.42f else 0.72f),
                isFreeTier = isFreeTier,
                freePreviewEnabled = appControls.freePreviewEnabled,
                onUpgradeToBasic = {
                    activeTextbook = null
                    onUpgradeToBasic()
                },
                onEnsureTextbookLoaded = onEnsureTextbookLoaded,
                onDismiss = { activeTextbook = null },
            )
        }
    }
}

@Composable
private fun CourseSectionSegmentedBar(
    activeSection: CourseSection,
    onSelectSection: (CourseSection) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val primaryBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary

    val primaryTabs = remember {
        listOf(
            CourseSection.SUBJECTS,
            CourseSection.NOTES,
            CourseSection.QUIZZES,
            CourseSection.FLASHCARDS,
            CourseSection.EXAMS,
        )
    }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = ScreenBorderMargin),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            primaryTabs.forEach { section ->
                val selected = section == activeSection ||
                    (activeSection == CourseSection.ABOUT && section == CourseSection.SUBJECTS)
                val label = when (section) {
                    CourseSection.SUBJECTS -> "Subject"
                    CourseSection.NOTES -> strings.notesTab
                    CourseSection.QUIZZES -> "Quizzes"
                    CourseSection.FLASHCARDS -> strings.flashcardsTab
                    CourseSection.EXAMS -> "Exams"
                    CourseSection.ABOUT -> "Subject"
                }
                Column(
                    modifier = Modifier
                        .clickable { onSelectSection(section) }
                        .padding(horizontal = 4.dp)
                        .testTag("course_section_${section.name.lowercase()}"),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontSize = 14.sp,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        ),
                        color = if (selected) primaryBlue else palette.textSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(vertical = 10.dp),
                    )
                    Box(
                        modifier = Modifier
                            .width(48.dp)
                            .height(3.dp)
                            .background(if (selected) primaryBlue else Color.Transparent),
                    )
                }
            }
        }
        HorizontalDivider(
            thickness = 2.dp,
            color = primaryBlue.copy(alpha = if (isClassicLight) 0.35f else 0.60f),
        )
    }
}

@Composable
private fun ChapterTimelineAccordionRow(
    lesson: CourseLesson,
    linkedVideo: VideoLesson?,
    courseTheme: SubjectTheme,
    isFirst: Boolean,
    isLast: Boolean,
    initiallyExpanded: Boolean,
    flashcardCount: Int,
    onPlayVideo: (String?) -> Unit,
    onOpenNotes: () -> Unit,
    onOpenFlashcards: () -> Unit,
    onOpenQuiz: () -> Unit,
    onToggleComplete: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val primaryBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val softBadgeBg = if (isClassicLight) GlassMint else palette.glassMint
    var expanded by remember(lesson.id) { mutableStateOf(initiallyExpanded) }
    var internalSubTab by remember(lesson.id) { mutableStateOf(0) } // 0 = Lesson & Notes, 1 = Video & Tools

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
    ) {
        Column(
            modifier = Modifier
                .width(22.dp)
                .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .height(22.dp)
                    .background(if (isFirst) Color.Transparent else primaryBlue.copy(alpha = 0.35f)),
            )
            Box(
                modifier = Modifier
                    .size(13.dp)
                    .clip(CircleShape)
                    .background(
                        if (lesson.isCompleted) {
                            primaryBlue
                        } else if (isClassicLight) {
                            PureWhite
                        } else {
                            palette.card
                        },
                    )
                    .border(1.dp, primaryBlue, CircleShape),
            )
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .weight(1f)
                    .background(if (isLast) Color.Transparent else primaryBlue.copy(alpha = 0.35f)),
            )
        }

        Spacer(Modifier.width(6.dp))

        Surface(
            modifier = Modifier
                .weight(1f)
                .testTag("lesson_card_${lesson.id}"),
            shape = RoundedCornerShape(6.dp),
            color = if (isClassicLight) PureWhite else palette.card,
            border = BorderStroke(1.dp, palette.softBorder),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(6.dp))
                        .clickable { expanded = !expanded },
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(softBadgeBg)
                            .border(1.dp, primaryBlue.copy(alpha = 0.35f), RoundedCornerShape(6.dp)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = when {
                                lesson.isCompleted -> Icons.Rounded.CheckCircle
                                courseTheme == SubjectTheme.MATH -> Icons.Rounded.Functions
                                courseTheme == SubjectTheme.PHYSICS -> Icons.Rounded.Science
                                courseTheme == SubjectTheme.BIOLOGY -> Icons.Rounded.Biotech
                                else -> Icons.Rounded.MenuBook
                            },
                            contentDescription = null,
                            tint = primaryBlue,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Chapter ${lesson.number} • ${lesson.durationMinutes} min",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontSize = 13.sp,
                                fontWeight = FontWeight.ExtraBold,
                            ),
                            color = defaultStudySubtitleColor(palette),
                        )
                        Text(
                            text = stripMarkdownSigns(lesson.title),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontSize = 17.sp,
                                lineHeight = 23.sp,
                                fontWeight = FontWeight.ExtraBold,
                            ),
                            color = defaultStudyUnitTitleColor(palette),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    Icon(
                        imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = if (expanded) "Collapse" else "Expand",
                        tint = palette.textSecondary,
                        modifier = Modifier.size(24.dp),
                    )
                }

                AnimatedVisibility(visible = expanded) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        run {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                ChapterActionItem(
                                    icon = Icons.Rounded.Article,
                                    title = "Open Lesson Reader",
                                    subtitle = buildString {
                                        append("${lesson.formulas.size} key formulas")
                                        if (lesson.subLessons.isNotEmpty()) {
                                            append(" • ${lesson.subLessons.size} sub-lessons")
                                        } else {
                                            append(" • Full study guide")
                                        }
                                    },
                                    tint = primaryBlue,
                                    onClick = onOpenNotes,
                                )
                                if (lesson.subLessons.isNotEmpty()) {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = softBadgeBg,
                                        border = BorderStroke(1.dp, primaryBlue.copy(alpha = 0.35f)),
                                        onClick = onOpenNotes,
                                        modifier = Modifier.fillMaxWidth(),
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                            verticalArrangement = Arrangement.spacedBy(4.dp),
                                        ) {
                                            Text(
                                                text = "Sub-Lessons (${lesson.subLessons.size})",
                                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                color = primaryBlue,
                                            )
                                            lesson.subLessons.forEachIndexed { subIdx, sub ->
                                                val subColor = studySubLessonAccent(subIdx, palette).titleColor
                                                Text(
                                                    text = "${lesson.number}.${subIdx + 1} ${stripMarkdownSigns(sub.title)}",
                                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                                    color = subColor,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis,
                                                )
                                            }
                                        }
                                    }
                                }
                                ChapterActionItem(
                                    icon = Icons.Rounded.Style,
                                    title = "Flashcards Deck ($flashcardCount Cards)",
                                    subtitle = "Flip cards & test key concepts",
                                    tint = Color(0xFF0284C7),
                                    onClick = onOpenFlashcards,
                                    modifier = Modifier.testTag("chapter_flashcards_${lesson.id}"),
                                )
                                ChapterActionItem(
                                    icon = Icons.Rounded.Quiz,
                                    title = "Chapter ${lesson.number} Hard Quiz (40 Qs)",
                                    subtitle = "40 hard instant-feedback questions • no submit needed",
                                    tint = Color(0xFFEA580C),
                                    onClick = onOpenQuiz,
                                )
                                ChapterActionItem(
                                    icon = if (lesson.isCompleted) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                    title = if (lesson.isCompleted) "Marked Completed" else "Mark Chapter Completed",
                                    subtitle = "Update course completion progress",
                                    tint = if (lesson.isCompleted) SuccessGreen else palette.textSecondary,
                                    onClick = onToggleComplete,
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
private fun ChapterActionItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    tint: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(6.dp),
        color = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) SoftCanvas else palette.glassMint,
        border = BorderStroke(1.dp, palette.softBorder),
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(tint.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, null, tint = tint, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                    color = palette.textPrimary,
                )
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.5.sp),
                    color = palette.textSecondary,
                )
            }
            Icon(Icons.Rounded.ChevronRight, null, tint = palette.textSecondary, modifier = Modifier.size(20.dp))
        }
    }
}

@Composable
private fun CourseAboutSection(
    course: Course,
    allCourses: List<Course>,
    onToggleDownload: () -> Unit,
    onOpenFlashcards: () -> Unit,
    onPracticeExam: () -> Unit,
    onAddToPlanner: () -> Unit,
    onOpenRelatedCourse: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val primaryBlue = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) RoyalBlue else palette.accentPrimary
    val relatedCourses = remember(allCourses, course) {
        allCourses.filter {
            it.grade == course.grade &&
                it.stream == course.stream &&
                it.id != course.id &&
                it.isPublished &&
                !it.isAdminPrivate
        }.sortedBy { if (it.curriculumOrder > 0) it.curriculumOrder else Int.MAX_VALUE }
    }

    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Surface(
            shape = RoundedCornerShape(6.dp),
            color = palette.card,
            border = BorderStroke(1.dp, palette.softBorder),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("Course Overview", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                Text(course.overviewSummary, style = MaterialTheme.typography.bodyMedium, color = palette.textSecondary)
                HorizontalDivider(thickness = 2.dp, color = palette.softBorder)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Instructor: ${course.instructor}", style = MaterialTheme.typography.labelMedium, color = palette.textPrimary)
                    Text("${course.flashcards.size} Flashcards • ${course.notes.size} Notes", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = primaryBlue)
                }
            }
        }

        Surface(
            shape = RoundedCornerShape(6.dp),
            color = palette.card,
            border = BorderStroke(1.dp, palette.softBorder),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text("Study Tools", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    PrimaryGreenButton(
                        text = "${course.flashcards.size} Flashcards",
                        leadingIcon = Icons.Rounded.Style,
                        showTrailingArrow = false,
                        onClick = onOpenFlashcards,
                        modifier = Modifier.weight(1f),
                        height = 50.dp,
                        testTag = "course_about_flashcards_button",
                    )
                    SecondaryGreenButton(
                        text = "Practice Exam",
                        leadingIcon = Icons.Rounded.AssignmentTurnedIn,
                        onClick = onPracticeExam,
                        modifier = Modifier.weight(1f),
                        height = 50.dp,
                        testTag = "course_practice_exam_button",
                    )
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    SecondaryGreenButton(
                        text = if (course.isDownloaded) "Saved Offline ✓" else "Save Offline",
                        leadingIcon = if (course.isDownloaded) Icons.Rounded.CloudDone else Icons.Rounded.CloudDownload,
                        onClick = onToggleDownload,
                        modifier = Modifier.weight(1f),
                        height = 48.dp,
                        testTag = "course_offline_toggle_button",
                    )
                    SecondaryGreenButton(
                        text = "Study Planner",
                        leadingIcon = Icons.Rounded.CalendarMonth,
                        onClick = onAddToPlanner,
                        modifier = Modifier.weight(1f),
                        height = 48.dp,
                        testTag = "course_add_planner_button",
                    )
                }
            }
        }

        if (relatedCourses.isNotEmpty()) {
            ComponentSectionBox {
                SectionTitleRow(
                    title = "More in ${course.stream.label}",
                    icon = Icons.Rounded.AccountTree,
                    actionText = "${relatedCourses.size} Subjects",
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    relatedCourses.forEach { sibling ->
                        GlassCard(
                            modifier = Modifier
                                .width(164.dp)
                                .testTag("related_course_${sibling.id}"),
                            cornerRadius = 6.dp,
                            containerColor = palette.card,
                            onClick = { onOpenRelatedCourse(sibling.id) },
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                CourseCardArtwork(
                                    theme = sibling.theme,
                                    grade = sibling.grade,
                                    stream = sibling.stream,
                                    subject = sibling.subject,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(176.dp),
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = sibling.title,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = "${sibling.totalLessonsLabel} • ${sibling.durationText}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.textSecondary,
                                    maxLines = 1,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


@SuppressLint("SetJavaScriptEnabled")
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LessonReaderDialog(
    course: Course,
    lesson: CourseLesson,
    onToggleComplete: () -> Unit,
    onSelectLesson: (String) -> Unit,
    onToggleBookmarkCourse: () -> Unit = {},
    onOpenUnitQuiz: () -> Unit = {},
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val primaryBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val softBadgeBg = if (isClassicLight) GlassMint else palette.glassMint
    val lessonIndex = remember(course.lessons, lesson.id) {
        course.lessons.indexOfFirst { it.id == lesson.id }
    }
    val prevLesson = course.lessons.getOrNull(lessonIndex - 1)?.takeIf { !it.isLocked }
    val nextLesson = course.lessons.getOrNull(lessonIndex + 1)?.takeIf { !it.isLocked }
    val linkedVideo = remember(course.videos, lesson.id, lessonIndex) {
        course.videos.firstOrNull {
            it.id == "vid_${lesson.id}" || it.number == lesson.number
        } ?: course.videos.getOrNull(lessonIndex)
    }
    val embedUrl = remember(linkedVideo?.youtubeId) {
        linkedVideo?.youtubeId?.let { YouTubeUtils.buildEmbedUrl(it) }
    }
    var showVideoPlayer by remember(lesson.id) { mutableStateOf(false) }
    var readerFontSizeSp by remember { mutableStateOf(18f) }
    val sectionGroups = remember(lesson.lessonText, palette.isDark, palette.accentPrimary) {
        groupRichStudyBlocks(parseRichStudyBlocks(lesson.lessonText, palette), palette)
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = if (isClassicLight) PureWhite else palette.canvas,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                SmartBlueCurvedHeader(
                    title = "Unit ${lesson.number}: ${stripMarkdownSigns(lesson.title)}",
                    subtitle = "${stripMarkdownSigns(course.title)} • ${lesson.durationMinutes} min read",
                    centerTitle = false,
                    onBack = onDismiss,
                    backTestTag = "reader_back_button",
                ) {
                    val actionShape = RoundedCornerShape(6.dp)
                    val actionBorder = PureWhite.copy(alpha = 0.44f)
                    Surface(
                        shape = actionShape,
                        color = PureWhite.copy(alpha = 0.16f),
                        border = BorderStroke(1.dp, actionBorder),
                        onClick = {
                            readerFontSizeSp = when {
                                readerFontSizeSp < 17.5f -> 18f
                                readerFontSizeSp < 19.5f -> 20f
                                readerFontSizeSp < 21.5f -> 22f
                                else -> 16.5f
                            }
                        },
                        modifier = Modifier.size(48.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "Aa",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = PureWhite,
                            )
                        }
                    }
                    Surface(
                        shape = actionShape,
                        color = PureWhite.copy(alpha = 0.16f),
                        border = BorderStroke(1.dp, actionBorder),
                        onClick = onToggleComplete,
                        modifier = Modifier.size(48.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (lesson.isCompleted) Icons.Rounded.CheckCircle else Icons.Rounded.CheckCircleOutline,
                                contentDescription = "Mark Complete",
                                tint = if (lesson.isCompleted) MintHighlight else PureWhite,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                    }
                }
            },
            bottomBar = {
                Surface(
                    color = if (isClassicLight) GlassMint else palette.card,
                    border = BorderStroke(1.dp, primaryBlue.copy(alpha = 0.45f)),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = ScreenBorderMargin, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Surface(
                                modifier = Modifier.heightIn(min = 48.dp),
                                shape = RoundedCornerShape(6.dp),
                                color = if (isClassicLight) PureWhite else palette.glassMint,
                                border = BorderStroke(1.dp, palette.softBorder),
                                enabled = prevLesson != null,
                                onClick = { if (prevLesson != null) onSelectLesson(prevLesson.id) },
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Icon(Icons.Rounded.ChevronLeft, null, tint = if (prevLesson != null) primaryBlue else palette.textMuted, modifier = Modifier.size(18.dp))
                                    Text("Prev Unit", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = if (prevLesson != null) palette.textPrimary else palette.textMuted)
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = if (lesson.isCompleted) SuccessGreen.copy(alpha = 0.14f) else palette.card,
                                border = BorderStroke(1.dp, if (lesson.isCompleted) SuccessGreen else palette.softBorder),
                                onClick = onToggleComplete,
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center,
                                ) {
                                    Icon(
                                        imageVector = if (lesson.isCompleted) Icons.Rounded.CheckCircle else Icons.Outlined.BookmarkBorder,
                                        contentDescription = "Complete",
                                        tint = if (lesson.isCompleted) SuccessGreen else primaryBlue,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        text = if (lesson.isCompleted) "Completed ✓" else "Mark Complete",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = if (lesson.isCompleted) SuccessGreen else palette.textPrimary,
                                        maxLines = 1,
                                    )
                                }
                            }
                            PrimaryGreenButton(
                                text = if (nextLesson != null) "Next Unit" else "Finish",
                                onClick = {
                                    if (nextLesson != null) onSelectLesson(nextLesson.id) else onDismiss()
                                },
                                height = 48.dp,
                                showTrailingArrow = true,
                            )
                        }
                    }
                }
            },
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(horizontal = ScreenBorderMargin, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                // Comfortable Header Hero Card with Vibrant Colored Titles & Subtitles
                item {
                    val heroTitleColor = defaultStudyUnitTitleColor(palette)
                    val heroSubtitleColor = defaultStudySubtitleColor(palette)
                    val heroBorderColor = if (palette.isDark) heroTitleColor.copy(alpha = 0.48f) else heroTitleColor.copy(alpha = 0.30f)
                    val heroBgColor = if (palette.isDark) Color(0xFF0F172A) else Color(0xFFF8FAFF)
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = heroBgColor,
                        border = BorderStroke(1.dp, heroBorderColor),
                        shadowElevation = if (palette.isDark) 0.dp else 2.dp,
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(5.dp)
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(
                                                heroTitleColor,
                                                heroSubtitleColor,
                                                studyExampleAccentColor(palette),
                                            ),
                                        ),
                                    ),
                            )
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                ) {
                                    SeparatedCourseCover(
                                        grade = course.grade,
                                        stream = course.stream,
                                        subject = course.subject,
                                        contentDescription = "${course.grade.label} ${course.subject} cover",
                                        cornerRadius = 8.dp,
                                        borderColor = heroBorderColor,
                                        modifier = Modifier.size(width = 62.dp, height = 82.dp),
                                    )
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(6.dp),
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically,
                                        ) {
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = Color.Transparent,
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .background(
                                                            Brush.horizontalGradient(
                                                                listOf(palette.accentDeep, palette.accentPrimary),
                                                            ),
                                                        )
                                                        .padding(horizontal = 10.dp, vertical = 4.dp),
                                                ) {
                                                    Text(
                                                        text = "UNIT ${lesson.number} OF ${course.lessons.size}",
                                                        style = MaterialTheme.typography.labelSmall.copy(
                                                            fontWeight = FontWeight.ExtraBold,
                                                            letterSpacing = 0.5.sp,
                                                        ),
                                                        color = PureWhite,
                                                    )
                                                }
                                            }
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = heroSubtitleColor.copy(alpha = if (palette.isDark) 0.18f else 0.11f),
                                            ) {
                                                Text(
                                                    text = "${lesson.durationMinutes} min study",
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                    color = heroSubtitleColor,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                                )
                                            }
                                        }
                                        Text(
                                            text = stripMarkdownSigns(lesson.title),
                                            style = MaterialTheme.typography.headlineMedium.copy(
                                                fontSize = 21.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                lineHeight = 27.sp,
                                            ),
                                            color = heroTitleColor,
                                        )
                                    }
                                }
                                if (lesson.subtitle.isNotBlank()) {
                                    Text(
                                        text = stripMarkdownSigns(lesson.subtitle),
                                        style = MaterialTheme.typography.bodyLarge.copy(
                                            fontSize = 15.5.sp,
                                            fontWeight = FontWeight.Medium,
                                            lineHeight = 22.5.sp,
                                        ),
                                        color = heroSubtitleColor,
                                    )
                                }

                                // Lesson video player hidden inside course view to keep course study focused
                                if (false && embedUrl != null) {
                                    Text("", modifier = Modifier.size(0.dp))
                                }
                            }
                        }
                    }
                }

                // Key Formulas Pill Chips
                if (lesson.formulas.isNotEmpty()) {
                    item {
                        val formulaInk = studyFormulaInkColor(palette)
                        val formulaBg = studyFormulaBgColor(palette)
                        val formulaBorder = studyFormulaBorderColor(palette)
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = palette.card,
                            border = BorderStroke(1.dp, formulaBorder),
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(30.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(formulaBg),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Functions,
                                            contentDescription = null,
                                            tint = formulaInk,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    }
                                    Text(
                                        text = "Key Formulas & Expressions",
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontSize = 17.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                        ),
                                        color = formulaInk,
                                    )
                                }
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    lesson.formulas.forEach { formula ->
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = formulaBg,
                                            border = BorderStroke(1.dp, formulaBorder),
                                        ) {
                                            Text(
                                                text = stripMarkdownSigns(formula),
                                                style = MaterialTheme.typography.labelLarge.copy(
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 15.sp,
                                                ),
                                                color = formulaInk,
                                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Every Section (Main Points, Objectives, Key Concepts, Activities, Exercises, Examples, Summary)
                // renders in its own distinct rounded container with colored border & icon header.
                items(
                    count = sectionGroups.size,
                    key = { idx -> "lesson_sec_${lesson.id}_$idx" },
                ) { idx ->
                    RichStudySectionCard(
                        group = sectionGroups[idx],
                        palette = palette,
                        fontSizeSp = readerFontSizeSp,
                    )
                }

                if (lesson.subLessons.isNotEmpty()) {
                    item {
                        val subHeaderColor = studyExampleAccentColor(palette)
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(top = 4.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(studyExampleContainerColor(palette)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Layers,
                                    contentDescription = null,
                                    tint = subHeaderColor,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                            Text(
                                text = "Sub-Lessons (${lesson.subLessons.size})",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontSize = 18.5.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                ),
                                color = subHeaderColor,
                            )
                        }
                    }
                    items(lesson.subLessons.size, key = { idx -> lesson.subLessons[idx].id }) { subIdx ->
                        val sub = lesson.subLessons[subIdx]
                        val accent = studySubLessonAccent(subIdx, palette)
                        val formulaInk = studyFormulaInkColor(palette)
                        val formulaBg = studyFormulaBgColor(palette)
                        val formulaBorder = studyFormulaBorderColor(palette)
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isClassicLight) PureWhite else palette.card,
                            border = BorderStroke(1.dp, accent.borderColor),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(IntrinsicSize.Min),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(5.dp)
                                        .fillMaxHeight()
                                        .background(
                                            Brush.verticalGradient(listOf(accent.barColor, accent.titleColor)),
                                        ),
                                )
                                Column(
                                    modifier = Modifier.weight(1f).padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = accent.containerColor,
                                    ) {
                                        Text(
                                            text = "SUB-LESSON ${lesson.number}.${subIdx + 1}",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontWeight = FontWeight.ExtraBold,
                                                letterSpacing = 0.5.sp,
                                            ),
                                            color = accent.titleColor,
                                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                                        )
                                    }
                                    Text(
                                        text = stripMarkdownSigns(sub.title),
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontSize = 18.5.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            lineHeight = 24.sp,
                                        ),
                                        color = accent.titleColor,
                                    )
                                    if (sub.content.isNotBlank()) {
                                        RichStudyContentColumn(
                                            rawText = sub.content,
                                            palette = palette,
                                            fontSizeSp = readerFontSizeSp,
                                        )
                                    }
                                    if (sub.keyPoints.isNotEmpty()) {
                                        Surface(
                                            shape = RoundedCornerShape(10.dp),
                                            color = accent.containerColor.copy(alpha = 0.7f),
                                            border = BorderStroke(1.dp, accent.borderColor.copy(alpha = 0.65f)),
                                        ) {
                                            Column(
                                                modifier = Modifier.fillMaxWidth().padding(12.dp),
                                                verticalArrangement = Arrangement.spacedBy(7.dp),
                                            ) {
                                                Text(
                                                    text = "Key Points",
                                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                                                    color = accent.titleColor,
                                                )
                                                sub.keyPoints.forEach { pt ->
                                                    Row(
                                                        modifier = Modifier.fillMaxWidth(),
                                                        verticalAlignment = Alignment.Top,
                                                    ) {
                                                        Box(
                                                            modifier = Modifier
                                                                .padding(top = 8.dp)
                                                                .size(7.dp)
                                                                .clip(CircleShape)
                                                                .background(accent.barColor),
                                                        )
                                                        Spacer(Modifier.width(9.dp))
                                                        Text(
                                                            text = buildStyledStudyAnnotatedString(
                                                                raw = pt,
                                                                palette = palette,
                                                                boldColor = accent.titleColor,
                                                                bodyColor = palette.textPrimary,
                                                                autoBoldLeadColon = true,
                                                            ),
                                                            style = MaterialTheme.typography.bodyMedium.copy(
                                                                fontSize = (readerFontSizeSp - 1.5f).sp,
                                                                lineHeight = (readerFontSizeSp + 6.5f).sp,
                                                            ),
                                                            modifier = Modifier.weight(1f),
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (sub.formulas.isNotEmpty()) {
                                        FlowRow(
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp),
                                        ) {
                                            sub.formulas.forEach { f ->
                                                Surface(
                                                    shape = RoundedCornerShape(8.dp),
                                                    color = formulaBg,
                                                    border = BorderStroke(1.dp, formulaBorder),
                                                ) {
                                                    Text(
                                                        text = stripMarkdownSigns(f),
                                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                        color = formulaInk,
                                                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
                                                    )
                                                }
                                            }
                                        }
                                    }
                                    if (sub.workedExamples.isNotEmpty()) {
                                        val exAccent = studyExampleAccentColor(palette)
                                        val exContainer = studyExampleContainerColor(palette)
                                        val exBorder = studyExampleBorderColor(palette)
                                        sub.workedExamples.forEachIndexed { exIdx, ex ->
                                            Surface(
                                                shape = RoundedCornerShape(10.dp),
                                                color = exContainer,
                                                border = BorderStroke(1.dp, exBorder),
                                            ) {
                                                Column(
                                                    modifier = Modifier.fillMaxWidth().padding(13.dp),
                                                    verticalArrangement = Arrangement.spacedBy(6.dp),
                                                ) {
                                                    Text(
                                                        text = "WORKED EXAMPLE ${exIdx + 1}",
                                                        style = MaterialTheme.typography.labelSmall.copy(
                                                            fontWeight = FontWeight.ExtraBold,
                                                            letterSpacing = 0.5.sp,
                                                        ),
                                                        color = exAccent,
                                                    )
                                                    RichStudyContentColumn(
                                                        rawText = ex,
                                                        palette = palette,
                                                        fontSizeSp = (readerFontSizeSp - 1f).coerceAtLeast(15f),
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (lesson.workedExamples.isNotEmpty()) {
                    item {
                        val exAccent = studyExampleAccentColor(palette)
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(top = 4.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(studyExampleContainerColor(palette)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Calculate,
                                    contentDescription = null,
                                    tint = exAccent,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                            Text(
                                text = "Worked Textbook Examples",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontSize = 18.5.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                ),
                                color = exAccent,
                            )
                        }
                    }
                    items(lesson.workedExamples.size) { exIdx ->
                        val ex = lesson.workedExamples[exIdx]
                        val exAccent = studyExampleAccentColor(palette)
                        val exContainer = studyExampleContainerColor(palette)
                        val exBorder = studyExampleBorderColor(palette)
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = exContainer,
                            border = BorderStroke(1.dp, exBorder),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(IntrinsicSize.Min),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(5.dp)
                                        .fillMaxHeight()
                                        .background(exAccent),
                                )
                                Column(
                                    modifier = Modifier.weight(1f).padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Text(
                                        text = "EXAMPLE ${exIdx + 1}",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.ExtraBold,
                                            letterSpacing = 0.6.sp,
                                        ),
                                        color = exAccent,
                                    )
                                    RichStudyContentColumn(
                                        rawText = ex,
                                        palette = palette,
                                        fontSizeSp = readerFontSizeSp,
                                    )
                                }
                            }
                        }
                    }
                }

                // Quiz Separated from Notes — Student Attempts Whenever Ready
                item {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = palette.card,
                        border = BorderStroke(1.dp, GreenForestDeep.copy(alpha = 0.55f)),
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.Quiz, null, tint = GreenForestDeep, modifier = Modifier.size(22.dp))
                                Text(
                                    text = "Ready to Test Your Understanding?",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                )
                            }
                            Text(
                                text = "Unit ${lesson.number} has 40 hard instant-feedback quiz questions waiting in Quizzes — tap any option to see if you are right immediately!",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary,
                            )
                            PrimaryGreenButton(
                                text = "Start 40 Hard Unit Quizzes",
                                leadingIcon = Icons.Rounded.PlayArrow,
                                onClick = onOpenUnitQuiz,
                                modifier = Modifier.fillMaxWidth(),
                                height = 50.dp,
                                testTag = "reader_open_unit_quiz_button",
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CourseExamsSectionCard(
    subject: String,
    courseExams: List<ExamItem>,
    onStartCourseExam: (String, ExamMode) -> Unit,
    onAllExams: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val primaryBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val softBadgeBg = if (isClassicLight) GlassMint else palette.glassMint
    val orderedExams = remember(courseExams) {
        courseExams.sortedBy {
            when (it.examType) {
                ExamType.MID -> 0
                ExamType.FINAL -> 1
                else -> 2
            }
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        SectionTitleRow(
            title = "$subject Mid & Final Exams",
            icon = Icons.Rounded.AssignmentTurnedIn,
            actionText = if (onAllExams != null) "Exams Tab" else "${orderedExams.size} Paper(s)",
            onActionClick = onAllExams,
        )
        orderedExams.forEach { exam ->
            val isMid = exam.examType == ExamType.MID
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (isClassicLight) PureWhite else palette.card,
                border = BorderStroke(1.dp, primaryBlue.copy(alpha = 0.45f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("course_exam_card_${exam.id}"),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        CourseCardArtwork(
                            theme = exam.theme,
                            grade = exam.grade,
                            stream = exam.stream,
                            subject = exam.subject,
                            modifier = Modifier.size(width = 58.dp, height = 76.dp),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = if (isMid) Color(0xFF0284C7) else GreenForestDeep,
                            ) {
                                Text(
                                    text = if (isMid) "MIDTERM EXAM" else "FINAL EXAM",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = PureWhite,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = exam.title,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                color = palette.textPrimary,
                            )
                            Text(
                                text = "${exam.questions.size} Questions • ${exam.durationMinutes} min • ${exam.difficulty.label}",
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.textSecondary,
                            )
                            if (!exam.setLabel.isNullOrBlank()) {
                                Text(
                                    text = exam.setLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = primaryBlue,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        PrimaryGreenButton(
                            text = "Start Timed",
                            leadingIcon = Icons.Rounded.Timer,
                            onClick = { onStartCourseExam(exam.id, ExamMode.TIMED) },
                            modifier = Modifier.weight(1f),
                            height = 48.dp,
                            showTrailingArrow = false,
                            testTag = "course_exam_${exam.examType.name.lowercase()}_timed_${exam.id}",
                        )
                        SecondaryGreenButton(
                            text = "Practice Mode",
                            leadingIcon = Icons.Rounded.School,
                            onClick = { onStartCourseExam(exam.id, ExamMode.PRACTICE) },
                            modifier = Modifier.weight(1f),
                            height = 48.dp,
                            testTag = "course_exam_${exam.examType.name.lowercase()}_practice_${exam.id}",
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CourseQuizHeaderCard(
    course: Course,
    activeLesson: CourseLesson?,
    totalCount: Int,
    answeredCount: Int,
    correctCount: Int,
    wrongCount: Int,
    accuracyPercent: Int,
    isFreeTier: Boolean = false,
    onSelectLesson: (String?) -> Unit,
    onResetCurrent: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val exerciseAccent = studyExerciseAccentColor(palette)
    val exerciseStyle = studyAccentForHeading("exercise", isMajor = false, palette = palette)
    val quizProgress = if (totalCount > 0) (answeredCount.toFloat() / totalCount.toFloat()).coerceIn(0f, 1f) else 0f
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        // Teal gradient hero card matching "Practice All Chapters" screenshot
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color.Transparent,
            shadowElevation = if (palette.isDark) 0.dp else 2.dp,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            if (palette.isDark) listOf(Color(0xFF0D443E), Color(0xFF0A332F))
                            else listOf(Color(0xFF00897B), Color(0xFF00695C)),
                        ),
                    )
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(PureWhite.copy(alpha = 0.18f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Layers,
                                contentDescription = null,
                                tint = PureWhite,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = "${course.subject} Chapter Quizzes",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.5.sp,
                                ),
                                color = PureWhite,
                            )
                            Text(
                                text = "$totalCount Questions • ✓ $correctCount  ✕ $wrongCount • Instant check",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Normal),
                                color = PureWhite.copy(alpha = 0.88f),
                            )
                        }
                    }
                    if (answeredCount > 0) {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = PureWhite.copy(alpha = 0.20f),
                            onClick = onResetCurrent,
                            modifier = Modifier.minimumInteractiveComponentSize(),
                        ) {
                            Text(
                                text = "Reset",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = PureWhite,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            )
                        }
                    } else {
                        Text(
                            text = "$accuracyPercent%",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = PureWhite,
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    LinearProgressIndicator(
                        progress = { quizProgress },
                        modifier = Modifier
                            .weight(1f)
                            .height(5.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = PureWhite,
                        trackColor = PureWhite.copy(alpha = 0.24f),
                    )
                    Text(
                        text = "$answeredCount/$totalCount",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = PureWhite.copy(alpha = 0.92f),
                    )
                }
            }
        }

        if (course.lessons.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                course.lessons.forEach { lesson ->
                    val isChapterLocked = isFreeTier && lesson.number > 1
                    val selected = !isChapterLocked && activeLesson?.id == lesson.id
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = when {
                            selected -> palette.accentDeep
                            isChapterLocked -> palette.lockedBg
                            else -> palette.card
                        },
                        border = BorderStroke(
                            1.dp,
                            when {
                                selected -> palette.accentDeep
                                isChapterLocked -> GoldAccent.copy(alpha = 0.45f)
                                else -> palette.softBorder
                            },
                        ),
                        shadowElevation = if (palette.isDark) 0.dp else 1.dp,
                        onClick = { onSelectLesson(lesson.id) },
                        modifier = Modifier.heightIn(min = 48.dp),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(7.dp),
                        ) {
                            // Stacked CH / 01 mint badge matching screenshot
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(RoundedCornerShape(9.dp))
                                    .background(if (selected) PureWhite.copy(alpha = 0.20f) else palette.glassMint),
                                contentAlignment = Alignment.Center,
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "CH",
                                        fontSize = 7.sp,
                                        fontWeight = FontWeight.Bold,
                                        lineHeight = 8.sp,
                                        color = if (selected) PureWhite.copy(alpha = 0.85f) else palette.accentDeep,
                                    )
                                    Text(
                                        text = lesson.number.toString().padStart(2, '0'),
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        lineHeight = 12.sp,
                                        color = if (selected) PureWhite else palette.accentDeep,
                                    )
                                }
                            }
                            if (isChapterLocked) {
                                Icon(
                                    imageVector = Icons.Rounded.Lock,
                                    contentDescription = "Locked unit quizzes",
                                    tint = GoldAccent,
                                    modifier = Modifier.size(14.dp),
                                )
                            }
                            Text(
                                text = if (isFreeTier && lesson.number == 1) "Unit 1 (9)" else "Unit ${lesson.number} (40)",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = when {
                                    selected -> PureWhite
                                    isChapterLocked -> palette.textSecondary
                                    else -> palette.textPrimary
                                },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InstantQuizQuestionCard(
    questionNumber: Int,
    unitTitle: String,
    exercise: LessonExercise,
    chosenIndex: Int?,
    onSelectOption: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val isAnswered = chosenIndex != null
    val isCorrect = chosenIndex == exercise.correctOptionIndex
    val accent = studySubLessonAccent(questionNumber - 1, palette)
    val cardBorderColor = when {
        isAnswered && isCorrect -> SuccessGreen
        isAnswered && !isCorrect -> CoralRed
        else -> accent.borderColor
    }
    val cardBg = if (palette.isDark) palette.card else PureWhite

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = cardBg,
        border = BorderStroke(if (isAnswered) 2.dp else 1.5.dp, cardBorderColor),
        shadowElevation = if (palette.isDark) 0.dp else 1.dp,
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min),
        ) {
            Box(
                modifier = Modifier
                    .width(5.dp)
                    .fillMaxHeight()
                    .background(cardBorderColor),
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f),
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = accent.containerColor,
                            border = BorderStroke(1.dp, accent.borderColor),
                        ) {
                            Text(
                                text = "Q$questionNumber",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                color = accent.titleColor,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                            )
                        }
                        Text(
                            text = stripMarkdownSigns(unitTitle),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = palette.textSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    Spacer(Modifier.width(6.dp))
                    Surface(
                        shape = RoundedCornerShape(5.dp),
                        color = when {
                            isAnswered && isCorrect -> SuccessGreen.copy(alpha = 0.16f)
                            isAnswered && !isCorrect -> CoralRed.copy(alpha = 0.16f)
                            else -> CoralRed.copy(alpha = if (palette.isDark) 0.22f else 0.10f)
                        },
                    ) {
                        Text(
                            text = when {
                                isAnswered && isCorrect -> "CORRECT"
                                isAnswered && !isCorrect -> "INCORRECT"
                                else -> "HARD"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.5.sp,
                            ),
                            color = when {
                                isAnswered && isCorrect -> SuccessGreen
                                isAnswered && !isCorrect -> CoralRed
                                else -> if (palette.isDark) Color(0xFFFCA5A5) else CoralRed
                            },
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                        )
                    }
                }

                Text(
                    text = stripMarkdownSigns(exercise.question),
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 15.5.sp,
                        lineHeight = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                    ),
                    color = palette.textPrimary,
                )

                exercise.options.forEachIndexed { optIdx, optionText ->
                    val isOptionPicked = chosenIndex == optIdx
                    val isOptionRight = optIdx == exercise.correctOptionIndex
                    val showRightHighlight = isAnswered && !exercise.isRestrictedKey && isOptionRight
                    val showWrongHighlight = isAnswered && isOptionPicked && !isCorrect

                    val optionBg = when {
                        showRightHighlight -> SuccessGreen.copy(alpha = if (palette.isDark) 0.24f else 0.13f)
                        showWrongHighlight -> CoralRed.copy(alpha = if (palette.isDark) 0.24f else 0.11f)
                        else -> if (palette.isDark) Color(0xFF0F172A).copy(alpha = 0.60f) else Color(0xFFF8FAFC)
                    }
                    val optionBorder = when {
                        showRightHighlight -> SuccessGreen
                        showWrongHighlight -> CoralRed
                        else -> palette.softBorder.copy(alpha = 0.85f)
                    }
                    val badgeColor = when {
                        showRightHighlight -> SuccessGreen
                        showWrongHighlight -> CoralRed
                        else -> accent.titleColor
                    }

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = optionBg,
                        border = BorderStroke(if (showRightHighlight || showWrongHighlight) 2.dp else 1.2.dp, optionBorder),
                        onClick = { onSelectOption(optIdx) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("quiz_q${questionNumber}_opt_$optIdx"),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(26.dp)
                                    .clip(RoundedCornerShape(7.dp))
                                    .background(
                                        if (showRightHighlight || showWrongHighlight) badgeColor
                                        else accent.containerColor,
                                    ),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = ('A' + optIdx).toString(),
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = if (showRightHighlight || showWrongHighlight) PureWhite else badgeColor,
                                )
                            }
                            Text(
                                text = stripMarkdownSigns(optionText),
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontSize = 14.5.sp,
                                    lineHeight = 20.sp,
                                    fontWeight = if (showRightHighlight || showWrongHighlight) FontWeight.Bold else FontWeight.Normal,
                                ),
                                color = palette.textPrimary,
                                modifier = Modifier.weight(1f),
                            )
                            if (showRightHighlight) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = "Correct option",
                                    tint = SuccessGreen,
                                    modifier = Modifier.size(20.dp),
                                )
                            } else if (showWrongHighlight) {
                                Icon(
                                    imageVector = Icons.Rounded.Cancel,
                                    contentDescription = "Incorrect option",
                                    tint = CoralRed,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                        }
                    }
                }

                // Instant Explanation Container — appears immediately on tap (zero submit/check needed!)
                if (isAnswered) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (isCorrect) {
                            SuccessGreen.copy(alpha = if (palette.isDark) 0.20f else 0.10f)
                        } else {
                            CoralRed.copy(alpha = if (palette.isDark) 0.20f else 0.08f)
                        },
                        border = BorderStroke(
                            1.5.dp,
                            if (isCorrect) SuccessGreen.copy(alpha = 0.75f) else CoralRed.copy(alpha = 0.75f),
                        ),
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = when {
                                    exercise.isRestrictedKey -> "Answer recorded."
                                    isCorrect -> "✓ Correct! Well done."
                                    else -> "✕ Incorrect — Correct answer: ${('A' + exercise.correctOptionIndex)}"
                                },
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = if (isCorrect) SuccessGreen else CoralRed,
                            )
                            if (!exercise.isRestrictedKey && exercise.answerExplanation.isNotBlank()) {
                                Text(
                                    text = stripMarkdownSigns(exercise.answerExplanation),
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontSize = 13.5.sp,
                                        lineHeight = 19.sp,
                                    ),
                                    color = palette.textPrimary,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun splitReadableParagraphs(text: String, maxChunkChars: Int = 1400): List<String> =
    splitRichStudyParagraphs(text = text, maxChunkChars = maxChunkChars)

@Composable
private fun LessonChalkboardThumbnail(lesson: CourseLesson) {
    Box(
        modifier = Modifier
            .width(76.dp)
            .height(54.dp)
            .clip(RoundedCornerShape(6.dp))
            .border(1.dp, EmeraldBorderBrush, RoundedCornerShape(6.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(CobaltDeep, RoyalBlue),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            drawCircle(
                color = BrightGreen.copy(alpha = 0.16f),
                radius = w * 0.42f,
                center = Offset(w * 0.85f, h * 0.2f),
            )
            when (lesson.number) {
                1 -> {
                    val leftPage = Path().apply {
                        moveTo(w * 0.5f, h * 0.68f)
                        quadraticTo(w * 0.3f, h * 0.58f, w * 0.15f, h * 0.68f)
                        lineTo(w * 0.15f, h * 0.88f)
                        quadraticTo(w * 0.3f, h * 0.78f, w * 0.5f, h * 0.88f)
                        close()
                    }
                    val rightPage = Path().apply {
                        moveTo(w * 0.5f, h * 0.68f)
                        quadraticTo(w * 0.7f, h * 0.58f, w * 0.85f, h * 0.68f)
                        lineTo(w * 0.85f, h * 0.88f)
                        quadraticTo(w * 0.7f, h * 0.78f, w * 0.5f, h * 0.88f)
                        close()
                    }
                    drawPath(leftPage, color = PureWhite.copy(alpha = 0.88f))
                    drawPath(rightPage, color = GlassMint.copy(alpha = 0.92f))
                }
                2 -> {
                    val tri = Path().apply {
                        moveTo(w * 0.52f, h * 0.20f)
                        lineTo(w * 0.78f, h * 0.76f)
                        lineTo(w * 0.22f, h * 0.68f)
                        close()
                    }
                    drawPath(
                        tri,
                        color = PureWhite.copy(alpha = 0.92f),
                        style = Stroke(width = 2.6f, join = StrokeJoin.Round),
                    )
                }
                3 -> {
                    drawLine(
                        color = PureWhite.copy(alpha = 0.55f),
                        start = Offset(w * 0.14f, h * 0.55f),
                        end = Offset(w * 0.86f, h * 0.55f),
                        strokeWidth = 1.6f,
                    )
                    drawLine(
                        color = PureWhite.copy(alpha = 0.55f),
                        start = Offset(w * 0.5f, h * 0.16f),
                        end = Offset(w * 0.5f, h * 0.84f),
                        strokeWidth = 1.6f,
                    )
                    val parabola = Path().apply {
                        moveTo(w * 0.24f, h * 0.22f)
                        quadraticTo(w * 0.5f, h * 0.92f, w * 0.76f, h * 0.22f)
                    }
                    drawPath(
                        parabola,
                        color = PureWhite.copy(alpha = 0.95f),
                        style = Stroke(width = 2.4f, cap = StrokeCap.Round),
                    )
                }
                else -> {
                    val rightTri = Path().apply {
                        moveTo(w * 0.24f, h * 0.74f)
                        lineTo(w * 0.74f, h * 0.26f)
                        lineTo(w * 0.74f, h * 0.74f)
                        close()
                    }
                    drawPath(
                        rightTri,
                        color = PureWhite.copy(alpha = 0.92f),
                        style = Stroke(width = 2.4f, join = StrokeJoin.Round),
                    )
                    drawArc(
                        color = GlassMint,
                        startAngle = 180f,
                        sweepAngle = 45f,
                        useCenter = false,
                        topLeft = Offset(w * 0.22f, h * 0.60f),
                        size = Size(w * 0.24f, h * 0.24f),
                        style = Stroke(width = 1.8f),
                    )
                }
            }
        }
        if (lesson.number == 1 || lesson.number > 4) {
            Text(
                text = lesson.equationBadge,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontFamily = OutfitFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp,
                ),
                color = PureWhite,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 8.dp, start = 4.dp, end = 4.dp),
            )
        }
    }
}

@Composable
private fun CourseNotesSection(
    notes: List<NoteArticle>,
    searchQuery: String,
    activeNoteId: String?,
    onSearchChange: (String) -> Unit,
    onSelectNote: (String?) -> Unit,
    onToggleBookmark: (String) -> Unit,
    grade: GradeLevel? = null,
    stream: AcademicStream? = null,
    subject: String? = null,
    isFreeTier: Boolean = false,
    freePreviewEnabled: Boolean = true,
    referralEnabled: Boolean = true,
    onUpgradeToBasic: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    var noteFilter by remember { mutableStateOf("All") }
    var categoryFilter by remember { mutableStateOf<NoteCategory?>(null) }

    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        val activeIndex = notes.indexOfFirst { it.id == activeNoteId }
        val activeNote = if (activeIndex >= 0) notes[activeIndex] else null

        if (activeNote != null) {
            val prevNote = notes.getOrNull(activeIndex - 1)
            val nextNote = notes.getOrNull(activeIndex + 1)

            Dialog(
                onDismissRequest = { onSelectNote(null) },
                properties = DialogProperties(usePlatformDefaultWidth = false),
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = if (palette.isDark) palette.canvas else PureWhite,
                ) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        // Clean minimal editorial top bar matching Short Notes screenshot
                        Surface(
                            color = if (palette.isDark) palette.card else PureWhite,
                            shadowElevation = 1.dp,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .statusBarsPadding()
                                    .padding(horizontal = 6.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                IconButton(
                                    onClick = { onSelectNote(null) },
                                    modifier = Modifier.testTag("note_back_to_list_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                        contentDescription = "Back",
                                        tint = palette.textPrimary,
                                    )
                                }
                                Text(
                                    text = stripMarkdownSigns(activeNote.title),
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontSize = 17.sp,
                                        fontWeight = FontWeight.SemiBold,
                                    ),
                                    color = palette.textPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f),
                                )
                                IconButton(
                                    onClick = { onToggleBookmark(activeNote.id) },
                                    modifier = Modifier.testTag("note_reader_bookmark_${activeNote.id}"),
                                ) {
                                    Icon(
                                        imageVector = if (activeNote.isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                        contentDescription = "Bookmark Note",
                                        tint = if (activeNote.isBookmarked) palette.accentDeep else palette.textPrimary,
                                    )
                                }
                            }
                        }

                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .verticalScroll(rememberScrollState())
                                .padding(horizontal = 14.dp, vertical = 14.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            // Editorial topic heading with thin teal left bar matching screenshot
                            Row(
                                modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(4.dp)
                                        .fillMaxHeight()
                                        .clip(RoundedCornerShape(2.dp))
                                        .background(palette.accentDeep),
                                )
                                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(
                                        text = stripMarkdownSigns(activeNote.title),
                                        style = MaterialTheme.typography.titleLarge.copy(
                                            fontSize = 19.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            lineHeight = 24.sp,
                                        ),
                                        color = palette.textPrimary,
                                    )
                                    Text(
                                        text = "${stripMarkdownSigns(activeNote.chapter.ifBlank { "Unit ${activeIndex + 1}" })} • ${activeNote.readTimeMinutes} min read",
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                                        ),
                                        color = palette.textSecondary,
                                    )
                                }
                            }

                            // Amber KEY IDEA Callout matching reference screenshot
                            if (activeNote.definition.isNotBlank()) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (palette.isDark) Color(0xFF2D2514) else Color(0xFFFFF8E7),
                                    border = BorderStroke(0.75.dp, if (palette.isDark) Color(0xFF6B531B) else Color(0xFFF3E2B8)),
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(IntrinsicSize.Min),
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .width(4.dp)
                                                .fillMaxHeight()
                                                .background(Color(0xFFD97706)),
                                        )
                                        Column(
                                            modifier = Modifier
                                                .weight(1f)
                                                .padding(14.dp),
                                            verticalArrangement = Arrangement.spacedBy(5.dp),
                                        ) {
                                            Text(
                                                text = "KEY IDEA",
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    letterSpacing = 0.6.sp,
                                                ),
                                                color = if (palette.isDark) Color(0xFFFBBF24) else Color(0xFFB45309),
                                            )
                                            Text(
                                                text = buildStyledStudyAnnotatedString(
                                                    raw = activeNote.definition,
                                                    palette = palette,
                                                    boldColor = defaultStudyUnitTitleColor(palette),
                                                    bodyColor = palette.textPrimary,
                                                ),
                                                style = MaterialTheme.typography.bodyLarge.copy(
                                                    fontSize = 15.5.sp,
                                                    lineHeight = 23.sp,
                                                ),
                                            )
                                        }
                                    }
                                }
                            }

                            // Light-blue Definition / Framework Box matching reference screenshot
                            if (activeNote.formula.isNotBlank()) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (palette.isDark) Color(0xFF13262E) else Color(0xFFEFF6FA),
                                    border = BorderStroke(0.75.dp, if (palette.isDark) Color(0xFF234D5C) else Color(0xFFD0E6F2)),
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .width(4.dp)
                                                .fillMaxHeight()
                                                .background(Color(0xFF0284C7)),
                                        )
                                        Column(
                                            modifier = Modifier.weight(1f).padding(14.dp),
                                            verticalArrangement = Arrangement.spacedBy(5.dp),
                                        ) {
                                            Text(
                                                text = "KEY CHRONOLOGY & FRAMEWORK",
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    letterSpacing = 0.6.sp,
                                                ),
                                                color = if (palette.isDark) Color(0xFF7DD3FC) else Color(0xFF0369A1),
                                            )
                                            Text(
                                                text = stripMarkdownSigns(activeNote.formula),
                                                style = MaterialTheme.typography.titleMedium.copy(
                                                    fontFamily = OutfitFontFamily,
                                                    fontSize = 15.5.sp,
                                                    fontWeight = FontWeight.SemiBold,
                                                    lineHeight = 23.sp,
                                                ),
                                                color = palette.textPrimary,
                                            )
                                        }
                                    }
                                }
                            }

                            // Structured Detailed Study Content (clean open editorial layout)
                            if (activeNote.explanation.isNotBlank()) {
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Text(
                                        text = "Detailed Study Notes",
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontSize = 17.sp,
                                            fontWeight = FontWeight.Bold,
                                        ),
                                        color = palette.accentDeep,
                                    )
                                    HorizontalDivider(thickness = 1.dp, color = palette.softBorder)
                                    StructuredNoteNarrative(
                                        rawText = activeNote.explanation,
                                        palette = palette,
                                    )
                                }
                            }

                            // Historical Case Study / Worked Example
                            if (activeNote.example.isNotBlank()) {
                                GlassCard(
                                    cornerRadius = 8.dp,
                                    containerColor = palette.mintSurface.copy(alpha = 0.58f),
                                    elevation = 1.dp,
                                ) {
                                    Column(
                                        modifier = Modifier.padding(16.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp),
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Rounded.Lightbulb, null, tint = palette.accentPrimary, modifier = Modifier.size(18.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text(
                                                text = "Case Study & Exam Insight",
                                                style = MaterialTheme.typography.titleSmall.copy(
                                                    fontSize = 16.5.sp,
                                                    fontWeight = FontWeight.Bold,
                                                ),
                                                color = palette.emeraldText,
                                            )
                                        }
                                        RichStudyContentColumn(
                                            rawText = activeNote.example,
                                            palette = palette,
                                            fontSizeSp = 16f,
                                        )
                                    }
                                }
                            }

                            // Key Takeaways Checklist
                            if (activeNote.keyTakeaways.isNotEmpty()) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = palette.card,
                                    border = BorderStroke(1.dp, palette.softBorder),
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        verticalArrangement = Arrangement.spacedBy(9.dp),
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Rounded.TaskAlt, null, tint = palette.accentPrimary, modifier = Modifier.size(19.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text(
                                                text = "Key Takeaways",
                                                style = MaterialTheme.typography.titleMedium.copy(
                                                    fontSize = 17.sp,
                                                    fontWeight = FontWeight.ExtraBold,
                                                ),
                                                color = palette.textPrimary,
                                            )
                                        }
                                        activeNote.keyTakeaways.forEach { point ->
                                            Row(verticalAlignment = Alignment.Top) {
                                                Icon(
                                                    Icons.Rounded.CheckCircle,
                                                    null,
                                                    tint = palette.accentPrimary,
                                                    modifier = Modifier
                                                        .padding(top = 3.dp)
                                                        .size(18.dp),
                                                )
                                                Spacer(Modifier.width(8.dp))
                                                Text(
                                                    text = buildStyledStudyAnnotatedString(
                                                        raw = point,
                                                        palette = palette,
                                                        boldColor = studyAccentForHeading("overview", isMajor = false, palette = palette).titleColor,
                                                        bodyColor = palette.textPrimary,
                                                        autoBoldLeadColon = true,
                                                    ),
                                                    style = MaterialTheme.typography.bodyLarge.copy(
                                                        fontSize = 16.sp,
                                                        lineHeight = 24.sp,
                                                    ),
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Bottom Navigation Bar for Prev / Next Unit
                        Surface(
                            color = palette.card,
                            border = BorderStroke(1.dp, palette.accentPrimary.copy(alpha = 0.45f)),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .navigationBarsPadding()
                                    .padding(horizontal = ScreenBorderMargin, vertical = 12.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                if (prevNote != null) {
                                    SecondaryGreenButton(
                                        text = "Prev Unit",
                                        leadingIcon = Icons.AutoMirrored.Rounded.ArrowBack,
                                        onClick = { onSelectNote(prevNote.id) },
                                        modifier = Modifier.weight(1f),
                                        height = 50.dp,
                                        testTag = "note_prev_unit_button",
                                    )
                                } else {
                                    Spacer(Modifier.weight(1f))
                                }
                                if (nextNote != null) {
                                    PrimaryGreenButton(
                                        text = "Next Unit",
                                        onClick = { onSelectNote(nextNote.id) },
                                        modifier = Modifier.weight(1f),
                                        height = 50.dp,
                                        testTag = "note_next_unit_button",
                                    )
                                }
                            }
                        }
                    }
                }
            }
        } else {
            // Study Guide Hero Stats Card
            if (notes.isNotEmpty()) {
                val readCount = notes.count { it.isRead }
                val readFraction = (readCount.toFloat() / notes.size.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
                GlassCard(
                    cornerRadius = 6.dp,
                    containerColor = palette.glassMint.copy(alpha = 0.88f),
                    elevation = 1.dp,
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
                        ) {
                            if (grade != null && !subject.isNullOrBlank()) {
                                SeparatedCourseCover(
                                    grade = grade,
                                    stream = stream,
                                    subject = subject,
                                    contentDescription = "${grade.label} $subject cover",
                                    cornerRadius = 6.dp,
                                    modifier = Modifier.size(width = 50.dp, height = 66.dp),
                                )
                            } else {
                                Box(
                                    modifier = Modifier
                                        .size(46.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(Brush.linearGradient(listOf(palette.accentBright, palette.accentDeep))),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(Icons.Rounded.School, null, tint = PureWhite, modifier = Modifier.size(24.dp))
                                }
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                val extremeCount = notes.count { it.category == NoteCategory.EXTREME_SERIES }
                                val guideCount = notes.count { it.category == NoteCategory.STUDY_GUIDE || it.category == NoteCategory.OFFICIAL_HANDOUT }
                                Text(
                                    text = "Complete Study Guide Notes",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                )
                                Text(
                                    text = "${notes.size} Notes • $guideCount Guides • $extremeCount Extreme • $readCount Read",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = palette.emeraldText,
                                )
                            }
                        }
                        LinearProgressIndicator(
                            progress = { readFraction },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = palette.accentPrimary,
                            trackColor = palette.card,
                        )
                    }
                }
            }

            // Search Input
            GlassCard(cornerRadius = 6.dp, elevation = 1.dp) {
                TextField(
                    value = searchQuery,
                    onValueChange = onSearchChange,
                    placeholder = { Text("Search units, key terms, or study notes...", color = palette.textSecondary) },
                    leadingIcon = { Icon(Icons.Rounded.Search, null, tint = palette.accentPrimary) },
                    trailingIcon = {
                        if (searchQuery.isNotBlank()) {
                            IconButton(onClick = { onSearchChange("") }) {
                                Icon(Icons.Rounded.Close, "Clear search", tint = palette.textSecondary)
                            }
                        }
                    },
                    singleLine = true,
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
                        .testTag("notes_search_input"),
                )
            }

            // Category Pills (All / Study Guides / Extreme Series / Official Handouts)
            if (notes.isNotEmpty()) {
                val categoryOptions: List<Pair<NoteCategory?, String>> = listOf(
                    null to "All (${notes.size})",
                    NoteCategory.STUDY_GUIDE to "Study Guides",
                    NoteCategory.EXTREME_SERIES to "Extreme Series",
                    NoteCategory.OFFICIAL_HANDOUT to "Unit Guides",
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    categoryOptions.forEach { (cat, label) ->
                        val selected = categoryFilter == cat
                        val tag = when (cat) {
                            null -> "notes_cat_all"
                            NoteCategory.STUDY_GUIDE -> "notes_cat_study_guide"
                            NoteCategory.EXTREME_SERIES -> "notes_cat_extreme_series"
                            NoteCategory.OFFICIAL_HANDOUT -> "notes_cat_official_handout"
                        }
                        val pillFill = when {
                            !selected -> palette.card
                            cat == NoteCategory.EXTREME_SERIES -> GoldAccent
                            else -> palette.accentDeep
                        }
                        val pillText = when {
                            !selected -> palette.textPrimary
                            cat == NoteCategory.EXTREME_SERIES -> CobaltDeep
                            else -> PureWhite
                        }
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = pillFill,
                            border = BorderStroke(
                                2.dp,
                                when {
                                    cat == NoteCategory.EXTREME_SERIES && !selected -> GoldAccent.copy(alpha = 0.7f)
                                    selected -> palette.accentBright
                                    else -> palette.softBorder
                                },
                            ),
                            onClick = { categoryFilter = cat },
                            modifier = Modifier
                                .heightIn(min = 42.dp)
                                .testTag(tag),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                            ) {
                                if (cat == NoteCategory.EXTREME_SERIES) {
                                    Icon(
                                        Icons.Rounded.Bolt,
                                        null,
                                        tint = if (selected) CobaltDeep else GoldAccent,
                                        modifier = Modifier.size(15.dp),
                                    )
                                } else if (cat == NoteCategory.OFFICIAL_HANDOUT) {
                                    Icon(
                                        Icons.Rounded.Verified,
                                        null,
                                        tint = if (selected) PureWhite else palette.accentPrimary,
                                        modifier = Modifier.size(15.dp),
                                    )
                                }
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = pillText,
                                )
                            }
                        }
                    }
                }

                // Status Filter Pills (All / Bookmarked / Unread)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    listOf("All", "Bookmarked", "Unread").forEach { chip ->
                        val selected = noteFilter == chip
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = if (selected) palette.accentDeep else palette.card,
                            border = BorderStroke(1.dp, if (selected) palette.accentBright else palette.softBorder),
                            onClick = { noteFilter = chip },
                            modifier = Modifier
                                .heightIn(min = 42.dp)
                                .testTag("notes_filter_${chip.lowercase()}"),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = chip,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = if (selected) PureWhite else palette.textPrimary,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp),
                                )
                            }
                        }
                    }
                }
            }

            val filtered = notes.filter { note ->
                val matchesCategory = categoryFilter == null || note.category == categoryFilter
                val matchesFilter = when (noteFilter) {
                    "Bookmarked" -> note.isBookmarked
                    "Unread" -> !note.isRead
                    else -> true
                }
                val matchesQuery = searchQuery.isBlank() ||
                    note.title.contains(searchQuery, ignoreCase = true) ||
                    note.chapter.contains(searchQuery, ignoreCase = true) ||
                    note.definition.contains(searchQuery, ignoreCase = true) ||
                    note.explanation.contains(searchQuery, ignoreCase = true)
                matchesCategory && matchesFilter && matchesQuery
            }

            if (filtered.isEmpty()) {
                GlassCard(cornerRadius = 6.dp) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Icon(Icons.Rounded.Description, null, tint = palette.accentPrimary, modifier = Modifier.size(36.dp))
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = if (notes.isEmpty()) {
                                "Structured notes coming soon for this course."
                            } else {
                                "No study notes match your current filter or search."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = palette.textSecondary,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            } else {
                filtered.forEachIndexed { idx, note ->
                    val noteIndex = notes.indexOfFirst { it.id == note.id }.let { if (it >= 0) it else idx }
                    val unitNumber = noteIndex + 1
                    val isNoteLocked = isFreeTier && (!freePreviewEnabled || noteIndex >= com.example.data.AccessPolicy.FREE_NOTE_LIMIT)
                    val snippet = remember(note.id) {
                        stripMarkdownSigns(note.definition.ifBlank { note.explanation })
                    }
                    val unitBadgeColor = if (unitNumber == 1) Color(0xFF059669) else Color(0xFF0284C7)
                    GlassCard(
                        cornerRadius = 16.dp,
                        containerColor = if (isNoteLocked) palette.lockedBg else palette.card,
                        elevation = 1.5.dp,
                        onClick = { if (isNoteLocked) onUpgradeToBasic() else onSelectNote(note.id) },
                        modifier = Modifier.testTag("note_card_${note.id}"),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                // Solid rounded-square UNIT badge with checkmark when read (matching screenshot)
                                Box(modifier = Modifier.size(54.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .size(48.dp)
                                            .align(Alignment.CenterStart)
                                            .clip(RoundedCornerShape(13.dp))
                                            .background(unitBadgeColor),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text(
                                                text = "UNIT",
                                                fontSize = 8.5.sp,
                                                fontWeight = FontWeight.Bold,
                                                lineHeight = 9.sp,
                                                color = PureWhite.copy(alpha = 0.90f),
                                            )
                                            Text(
                                                text = "$unitNumber",
                                                fontSize = 17.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                lineHeight = 18.sp,
                                                color = PureWhite,
                                            )
                                        }
                                    }
                                    if (note.isRead) {
                                        Box(
                                            modifier = Modifier
                                                .size(20.dp)
                                                .align(Alignment.BottomEnd)
                                                .clip(CircleShape)
                                                .background(Color(0xFF059669))
                                                .border(1.dp, palette.card, CircleShape),
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Check,
                                                contentDescription = "Read",
                                                tint = PureWhite,
                                                modifier = Modifier.size(12.dp),
                                            )
                                        }
                                    }
                                }
                                Spacer(Modifier.width(8.dp))
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(
                                        text = stripMarkdownSigns(note.title),
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontSize = 15.5.sp,
                                            lineHeight = 20.sp,
                                            fontWeight = FontWeight.Bold,
                                        ),
                                        color = palette.textPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Text(
                                        text = snippet,
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontSize = 13.sp,
                                            lineHeight = 18.sp,
                                        ),
                                        color = palette.textSecondary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                                Spacer(Modifier.width(4.dp))
                                IconButton(
                                    onClick = { onToggleBookmark(note.id) },
                                    modifier = Modifier.testTag("note_bookmark_${note.id}"),
                                ) {
                                    Icon(
                                        imageVector = if (note.isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                        contentDescription = "Bookmark note",
                                        tint = if (note.isBookmarked) palette.accentDeep else palette.textMuted,
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                NoteCategoryBadge(category = note.category, palette = palette)
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = palette.glassMint,
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Icon(Icons.Rounded.Schedule, null, tint = palette.accentPrimary, modifier = Modifier.size(12.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text(
                                            text = "${note.readTimeMinutes}m",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                            color = palette.emeraldText,
                                        )
                                    }
                                }
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = if (note.isRead) palette.glassMint else palette.goldContainer,
                                    border = BorderStroke(
                                        1.5.dp,
                                        if (note.isRead) palette.accentPrimary.copy(alpha = 0.55f) else GoldAccent.copy(alpha = 0.65f),
                                    ),
                                ) {
                                    Text(
                                        text = if (note.isRead) "✓ Read" else "New",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = if (note.isRead) palette.emeraldText else palette.textPrimary,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    )
                                }
                                Spacer(Modifier.weight(1f))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (isNoteLocked) {
                                        Icon(Icons.Rounded.Lock, contentDescription = "Locked note", tint = GoldAccent, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text(
                                            text = "Locked • Basic",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = GoldAccent,
                                        )
                                    } else {
                                        Text(
                                            text = "Read",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = palette.accentDeep,
                                        )
                                        Spacer(Modifier.width(2.dp))
                                        Icon(Icons.Rounded.ChevronRight, null, tint = palette.accentDeep, modifier = Modifier.size(16.dp))
                                    }
                                }
                            }
                        }
                    }
                }
                if (isFreeTier && (!freePreviewEnabled || notes.size > com.example.data.AccessPolicy.FREE_NOTE_LIMIT)) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = GoldAccent.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, GoldAccent),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("free_notes_upgrade_card"),
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(Icons.Rounded.Lock, contentDescription = "More notes locked", tint = GoldAccent, modifier = Modifier.size(28.dp))
                            Text(
                                text = if (!freePreviewEnabled) {
                                    "All Study Notes Locked (Preview Paused)"
                                } else {
                                    "Unit 2–${notes.size} Notes Locked (Free Tier)"
                                },
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                color = palette.textPrimary,
                                textAlign = TextAlign.Center,
                            )
                            Text(
                                text = run {
                                    val referralHint = if (referralEnabled) " or invite 25 approved & paid friends" else ""
                                    if (!freePreviewEnabled) {
                                        "The admin paused free note previews. Pay 300 Birr$referralHint to unlock all study notes!"
                                    } else {
                                        "Free accounts unlock only the first lesson note. Pay 300 Birr$referralHint to unlock all study notes!"
                                    }
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary,
                                textAlign = TextAlign.Center,
                            )
                            PrimaryGreenButton(
                                text = "Unlock Basic Mode (300 Birr)",
                                leadingIcon = Icons.Rounded.WorkspacePremium,
                                showTrailingArrow = false,
                                onClick = onUpgradeToBasic,
                                height = 48.dp,
                                testTag = "free_notes_unlock_button",
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StructuredNoteNarrative(
    rawText: String,
    palette: SmartStudentPalette,
) {
    val groups = remember(rawText, palette.isDark, palette.accentPrimary) {
        groupRichStudyBlocks(parseRichStudyBlocks(rawText, palette), palette)
    }
    if (groups.size > 16) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 240.dp, max = 520.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(groups.size) { index ->
                RichStudySectionCard(group = groups[index], palette = palette, fontSizeSp = 16.5f)
            }
        }
    } else {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            groups.forEach { group ->
                RichStudySectionCard(group = group, palette = palette, fontSizeSp = 16.5f)
            }
        }
    }
}

@Composable
private fun NoteCategoryBadge(
    category: NoteCategory,
    palette: SmartStudentPalette,
) {
    when (category) {
        NoteCategory.EXTREME_SERIES -> Surface(
            shape = RoundedCornerShape(4.dp),
            color = palette.goldContainer,
            border = BorderStroke(1.dp, GoldAccent),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                Icon(Icons.Rounded.Bolt, null, tint = GoldAccent, modifier = Modifier.size(12.dp))
                Text(
                    text = "EXTREME SERIES",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold, fontSize = 10.sp),
                    color = palette.textPrimary,
                )
            }
        }
        NoteCategory.OFFICIAL_HANDOUT -> Surface(
            shape = RoundedCornerShape(4.dp),
            color = palette.accentDeep,
            border = BorderStroke(1.dp, palette.accentBright.copy(alpha = 0.6f)),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                Icon(Icons.Rounded.Verified, null, tint = PureWhite, modifier = Modifier.size(12.dp))
                Text(
                    text = "UNIT GUIDE",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold, fontSize = 10.sp),
                    color = PureWhite,
                )
            }
        }
        NoteCategory.STUDY_GUIDE -> Surface(
            shape = RoundedCornerShape(4.dp),
            color = palette.mintSurface.copy(alpha = 0.55f),
            border = BorderStroke(1.dp, palette.softBorder),
        ) {
            Text(
                text = "STUDY GUIDE",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 10.sp),
                color = palette.emeraldText,
                modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp),
            )
        }
    }
}

@Composable
private fun CourseFlashcardsSection(
    lessons: List<CourseLesson>,
    allFlashcards: List<FlashcardItem>,
    flashcards: List<FlashcardItem>,
    activeCategory: String?,
    onSelectCategory: (String?) -> Unit,
    currentIndex: Int,
    isFlipped: Boolean,
    onFlip: () -> Unit,
    onNext: () -> Unit,
    onPrev: () -> Unit,
    onShuffle: () -> Unit,
    onMarkKnown: (String) -> Unit,
    onMarkRevision: (String) -> Unit,
    isFreeTier: Boolean = false,
    referralEnabled: Boolean = true,
    onUpgradeToBasic: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (lessons.isNotEmpty() && allFlashcards.isNotEmpty()) {
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("flashcard_chapter_filter_row"),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                item(key = "fc_cat_all") {
                    val selected = activeCategory.isNullOrBlank()
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (selected) palette.accentPrimary else palette.card,
                        border = BorderStroke(1.dp, if (selected) palette.accentPrimary else palette.softBorder),
                        onClick = { onSelectCategory(null) },
                        modifier = Modifier.heightIn(min = 42.dp).testTag("flashcard_filter_all"),
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "All (${allFlashcards.size})",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (selected) PureWhite else palette.textPrimary,
                            )
                        }
                    }
                }
                items(lessons, key = { "fc_cat_${it.id}" }) { lesson ->
                    val count = remember(allFlashcards, lesson.title) {
                        allFlashcards.count { it.category.equals(lesson.title, ignoreCase = true) }
                    }
                    if (count > 0) {
                        val isChapterLocked = isFreeTier && lesson.number > 1
                        val selected = !isChapterLocked && activeCategory?.equals(lesson.title, ignoreCase = true) == true
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = when {
                                selected -> palette.accentPrimary
                                isChapterLocked -> palette.lockedBg
                                else -> palette.card
                            },
                            border = BorderStroke(
                                1.5.dp,
                                when {
                                    selected -> palette.accentPrimary
                                    isChapterLocked -> GoldAccent.copy(alpha = 0.6f)
                                    else -> palette.softBorder
                                },
                            ),
                            onClick = { onSelectCategory(lesson.title) },
                            modifier = Modifier.heightIn(min = 48.dp).testTag("flashcard_filter_ch_${lesson.number}"),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                if (isChapterLocked) {
                                    Icon(Icons.Rounded.Lock, contentDescription = "Locked chapter flashcards", tint = GoldAccent, modifier = Modifier.size(13.dp))
                                }
                                Text(
                                    text = if (isFreeTier && lesson.number == 1) {
                                        "Ch 1 ($count)"
                                    } else {
                                        "Ch ${lesson.number} ($count)"
                                    },
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = when {
                                        selected -> PureWhite
                                        isChapterLocked -> palette.textSecondary
                                        else -> palette.textPrimary
                                    },
                                )
                            }
                        }
                    }
                }
            }
        }

        if (flashcards.isEmpty()) {
            GlassCard(cornerRadius = 6.dp) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Icon(Icons.Rounded.Style, null, tint = palette.accentPrimary, modifier = Modifier.size(38.dp))
                    Spacer(Modifier.height(8.dp))
                    Text("No flashcards added for this course yet.", style = MaterialTheme.typography.bodyMedium, color = palette.textSecondary)
                }
            }
            return
        }

        val safeIndex = currentIndex.coerceIn(0, flashcards.lastIndex)
        val card = flashcards[safeIndex]
        val knownCount = flashcards.count { it.isKnown }

        GlassCard(cornerRadius = 6.dp, elevation = 1.dp) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "Card ${safeIndex + 1} of ${flashcards.size} • $knownCount Known",
                    style = MaterialTheme.typography.labelLarge,
                    color = palette.textPrimary,
                )
                SecondaryGreenButton(
                    text = "Shuffle",
                    leadingIcon = Icons.Rounded.Shuffle,
                    onClick = onShuffle,
                    height = 46.dp,
                )
            }
        }

        val rotation by animateFloatAsState(
            targetValue = if (isFlipped) 180f else 0f,
            animationSpec = tween(durationMillis = 360),
            label = "flashcard_flip",
        )

        GlassCard(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 12f * density
                }
                .testTag("flashcard_card"),
            cornerRadius = 6.dp,
            containerColor = if (rotation <= 90f) palette.card else palette.glassMint,
            elevation = 1.dp,
            onClick = onFlip,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
                    .graphicsLayer {
                        if (rotation > 90f) rotationY = 180f
                    },
            ) {
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = if (rotation <= 90f) palette.glassMint else palette.card,
                    border = BorderStroke(1.dp, palette.softBorder),
                    modifier = Modifier.align(Alignment.TopStart),
                ) {
                    Text(
                        text = if (rotation <= 90f) "${card.category} • Question" else "Answer",
                        style = MaterialTheme.typography.labelSmall,
                        color = palette.emeraldText,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }

                Text(
                    text = stripMarkdownSigns(if (rotation <= 90f) card.front else card.back),
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.textPrimary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.align(Alignment.Center),
                )

                Text(
                    text = "Tap card to flip",
                    style = MaterialTheme.typography.labelSmall,
                    color = palette.emeraldText,
                    modifier = Modifier.align(Alignment.BottomCenter),
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            SecondaryGreenButton(
                text = if (card.needsRevision) "Marked Revise" else "Revise",
                leadingIcon = Icons.Rounded.Replay,
                onClick = { onMarkRevision(card.id) },
                modifier = Modifier.weight(1f),
                height = 52.dp,
            )
            PrimaryGreenButton(
                text = if (card.isKnown) "Known ✓" else "Mark Known",
                leadingIcon = Icons.Rounded.CheckCircle,
                showTrailingArrow = false,
                onClick = { onMarkKnown(card.id) },
                modifier = Modifier.weight(1f),
                height = 52.dp,
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            SecondaryGreenButton(
                text = strings.previous,
                leadingIcon = Icons.AutoMirrored.Rounded.ArrowBack,
                onClick = onPrev,
                modifier = Modifier.weight(1f),
                height = 50.dp,
            )
            PrimaryGreenButton(
                text = strings.next,
                onClick = onNext,
                modifier = Modifier.weight(1f),
                height = 50.dp,
            )
        }

        if (isFreeTier && allFlashcards.size > flashcards.size) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = GoldAccent.copy(alpha = 0.14f),
                border = BorderStroke(1.dp, GoldAccent),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("free_flashcards_upgrade_card"),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(Icons.Rounded.Lock, contentDescription = "More flashcards locked", tint = GoldAccent, modifier = Modifier.size(28.dp))
                    Text(
                        text = "${flashcards.size} of ${allFlashcards.size} Flashcards Unlocked (Free Tier)",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                        color = palette.textPrimary,
                        textAlign = TextAlign.Center,
                    )
                    Text(
                        text = if (referralEnabled) {
                            "Free accounts include all Chapter 1 flashcards. Pay 300 Birr or invite 25 approved & paid friends to unlock all chapters!"
                        } else {
                            "Free accounts include all Chapter 1 flashcards. Pay 300 Birr to unlock all chapters!"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary,
                        textAlign = TextAlign.Center,
                    )
                    PrimaryGreenButton(
                        text = "Unlock Basic Mode (300 Birr)",
                        leadingIcon = Icons.Rounded.WorkspacePremium,
                        showTrailingArrow = false,
                        onClick = onUpgradeToBasic,
                        height = 48.dp,
                        testTag = "free_flashcards_unlock_button",
                    )
                }
            }
        }
    }
}

@Composable
private fun ModuleDisabledNoticeCard(
    title: String,
    message: String,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = palette.lockedBg,
        border = BorderStroke(1.dp, palette.softBorder),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(Icons.Rounded.PauseCircleOutline, contentDescription = null, tint = palette.textSecondary, modifier = Modifier.size(36.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = palette.textPrimary,
                textAlign = TextAlign.Center,
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodySmall,
                color = palette.textSecondary,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
private fun CourseVideosSection(
    videos: List<VideoLesson>,
    activeVideoId: String?,
    onSelectVideo: (String?) -> Unit,
    onToggleCompleted: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val primaryBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary

    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (videos.isEmpty()) {
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = palette.card,
                border = BorderStroke(1.dp, palette.softBorder),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Icon(Icons.Rounded.PlayCircle, null, tint = primaryBlue, modifier = Modifier.size(38.dp))
                    Spacer(Modifier.height(8.dp))
                    Text("No video lessons added yet. Admin can attach a YouTube URL in Admin Studio.", style = MaterialTheme.typography.bodyMedium, color = palette.textSecondary, textAlign = TextAlign.Center)
                }
            }
            return
        }

        val currentIdx = videos.indexOfFirst { it.id == activeVideoId }.let { if (it >= 0) it else 0 }
        val currentVideo = videos[currentIdx]
        val prevVideo = videos.getOrNull(currentIdx - 1)
        val nextVideo = videos.getOrNull(currentIdx + 1)
        val embedUrl = remember(currentVideo.youtubeId) {
            YouTubeUtils.buildEmbedUrl(currentVideo.youtubeId)
        }

        // Top Video Info Header Card
        Surface(
            shape = RoundedCornerShape(6.dp),
            color = palette.card,
            border = BorderStroke(1.dp, palette.softBorder),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(Brush.linearGradient(listOf(primaryBlue, CobaltDeep))),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(Icons.Rounded.VideoLibrary, null, tint = PureWhite, modifier = Modifier.size(24.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${currentVideo.number}. ${currentVideo.title}",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = palette.textPrimary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Spacer(Modifier.height(3.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Schedule, null, tint = primaryBlue, modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(currentVideo.durationText, style = MaterialTheme.typography.labelMedium, color = palette.textSecondary)
                        Text("  |  ", color = palette.softBorder)
                        Text(
                            text = if (currentVideo.isCompleted) "Completed ✓" else "YouTube HD",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = primaryBlue,
                        )
                    }
                }
            }
        }

        // Embedded YouTube Player (WebView iframe)
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = Color(0xFF0F172A),
            border = BorderStroke(1.dp, palette.softBorder),
        ) {
            Column {
                if (embedUrl != null) {
                    var webViewInitFailed by remember(embedUrl) { mutableStateOf(false) }
                    val localContext = androidx.compose.ui.platform.LocalContext.current
                    if (!webViewInitFailed) {
                        AndroidView(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                                .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                .testTag("youtube_webview_player"),
                            factory = { ctx ->
                                runCatching {
                                    WebView(ctx).apply {
                                        settings.javaScriptEnabled = true
                                        settings.domStorageEnabled = true
                                        settings.mediaPlaybackRequiresUserGesture = false
                                        settings.loadWithOverviewMode = true
                                        settings.useWideViewPort = true
                                        settings.mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
                                        webChromeClient = WebChromeClient()
                                        webViewClient = WebViewClient()
                                        loadUrl(embedUrl)
                                    }
                                }.getOrElse {
                                    webViewInitFailed = true
                                    android.widget.FrameLayout(ctx)
                                }
                            },
                            update = { view ->
                                val webView = view as? WebView ?: return@AndroidView
                                if (webView.tag != embedUrl) {
                                    webView.tag = embedUrl
                                    runCatching { webView.loadUrl(embedUrl) }
                                }
                            },
                            onRelease = { view ->
                                val webView = view as? WebView ?: return@AndroidView
                                runCatching {
                                    webView.stopLoading()
                                    webView.destroy()
                                }
                            },
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                                .background(Brush.linearGradient(listOf(CobaltDeep, CobaltHeroStart)))
                                .clickable {
                                    runCatching {
                                        localContext.startActivity(
                                            Intent(Intent.ACTION_VIEW, Uri.parse(embedUrl))
                                                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
                                        )
                                    }
                                },
                            contentAlignment = Alignment.Center,
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(16.dp)) {
                                Icon(Icons.Rounded.PlayCircleFilled, null, tint = PureWhite, modifier = Modifier.size(44.dp))
                                Spacer(Modifier.height(6.dp))
                                Text("Tap to open lesson video externally", style = MaterialTheme.typography.titleSmall, color = PureWhite)
                            }
                        }
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                            .background(Brush.linearGradient(listOf(CobaltDeep, CobaltHeroStart))),
                        contentAlignment = Alignment.Center,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(16.dp)) {
                            Icon(Icons.Rounded.PlayCircleFilled, null, tint = PureWhite.copy(alpha = 0.85f), modifier = Modifier.size(48.dp))
                            Spacer(Modifier.height(8.dp))
                            Text(currentVideo.title, style = MaterialTheme.typography.titleSmall, color = PureWhite, textAlign = TextAlign.Center)
                            Text("Lesson video reference: ${currentVideo.youtubeId}", style = MaterialTheme.typography.labelSmall, color = PureWhite.copy(alpha = 0.7f))
                        }
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (currentVideo.isCompleted) primaryBlue else PureWhite.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.30f)),
                        onClick = { onToggleCompleted(currentVideo.id) },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("video_mark_completed_btn"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                        ) {
                            Icon(Icons.Rounded.CheckCircle, null, tint = PureWhite, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = if (currentVideo.isCompleted) "Completed ✓" else "Mark Completed",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = PureWhite,
                            )
                        }
                    }
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = PureWhite.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.30f)),
                        enabled = prevVideo != null,
                        onClick = { if (prevVideo != null) onSelectVideo(prevVideo.id) },
                        modifier = Modifier.size(48.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.Rounded.SkipPrevious,
                                contentDescription = "Previous video",
                                tint = if (prevVideo != null) PureWhite else PureWhite.copy(alpha = 0.35f),
                                modifier = Modifier.size(22.dp),
                            )
                        }
                    }
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = primaryBlue,
                        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.35f)),
                        enabled = nextVideo != null,
                        onClick = { if (nextVideo != null) onSelectVideo(nextVideo.id) },
                        modifier = Modifier.size(48.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.Rounded.SkipNext,
                                contentDescription = "Next video",
                                tint = if (nextVideo != null) PureWhite else PureWhite.copy(alpha = 0.45f),
                                modifier = Modifier.size(22.dp),
                            )
                        }
                    }
                }
            }
        }

        if (currentVideo.description.isNotBlank()) {
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = palette.card,
                border = BorderStroke(1.dp, palette.softBorder),
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Lesson Summary", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                    Text(currentVideo.description, style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
                }
            }
        }

        // Video Playlist
        videos.forEach { video ->
            val selected = video.id == currentVideo.id
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = palette.card,
                border = BorderStroke(1.dp, if (selected) primaryBlue else palette.softBorder),
                onClick = { onSelectVideo(video.id) },
                modifier = Modifier.testTag("video_playlist_item_${video.id}"),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (selected) primaryBlue else palette.glassMint),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.Rounded.PlayArrow, null, tint = if (selected) PureWhite else primaryBlue)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${video.number}. ${video.title}", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                        Text("${video.durationText} • ${video.youtubeId}", style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
                    }
                    if (video.isCompleted) {
                        Icon(Icons.Rounded.CheckCircle, null, tint = SuccessGreen)
                    }
                }
            }
        }
    }
}

