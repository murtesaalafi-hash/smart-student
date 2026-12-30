package com.example.ui.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppThemeMode
import com.example.model.Course
import com.example.model.MainTab
import com.example.model.StudentProfile
import com.example.model.UpcomingActivity
import com.example.ui.components.*
import com.example.ui.localization.LocalAppStrings
import com.example.ui.localization.LocalExtendedStrings
import com.example.ui.localization.localizedGradeLabel
import com.example.ui.theme.*

private data class HomeQuickGridAction(
    val key: String,
    val title: String,
    val subtitle: String,
    val artType: QuickAccessArtType,
    val testTag: String,
    val onClick: () -> Unit,
)

@Composable
fun HomeScreen(
    profile: StudentProfile,
    motivationalQuote: String,
    featuredCourse: Course?,
    upcomingActivity: UpcomingActivity?,
    completedLessonsCount: Int,
    unreadNotifications: Int,
    onNotificationsClick: () -> Unit,
    onContinueLearning: (String) -> Unit,
    onQuickShortcut: (String) -> Unit,
    onNavigateTab: (MainTab) -> Unit,
    onViewUpcomingExam: (String?) -> Unit,
    onOpenAiAssistant: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    popularCourses: List<Course> = emptyList(),
    isSignedIn: Boolean = false,
    onOpenSignIn: () -> Unit = {},
    examsTakenCount: Int = 3,
    todayCompletionPercent: Int = 45,
    dailyGoalText: String = "Study for 1 hour today",
    onOpenStudyPlanner: () -> Unit = { onQuickShortcut("Study Plan") },
    showHeader: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val ext = LocalExtendedStrings.current
    val lang = LocalAppLanguage.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val activeBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val cardBg = if (isClassicLight) PureWhite else palette.card
    val cardBorder = palette.softBorder

    val heroContinueClick = remember(featuredCourse?.id) {
        {
            featuredCourse?.let { onContinueLearning(it.id) }
                ?: onNavigateTab(MainTab.COURSES)
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = if (showHeader) 0.dp else 10.dp, bottom = if (showHeader) 104.dp else 72.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        if (showHeader) {
            item(key = "home_header", contentType = "header") {
                SmartStudentHeader(
                    unreadCount = unreadNotifications,
                    onNotificationsClick = onNotificationsClick,
                    onSettingsClick = null,
                    onProfileClick = onProfileClick,
                )
            }
        }

        // 2. Boxed Greeting Card with bold border & Ask AI button
        item(key = "home_greeting", contentType = "greeting") {
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = ScreenBorderMargin),
                cornerRadius = SmartCardCorner,
                containerColor = cardBg,
                borderColor = cardBorder,
                borderWidth = SmartBorderWidthBold,
                elevation = 1.5.dp,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = buildAnnotatedString {
                                withStyle(SpanStyle(color = palette.textPrimary, fontWeight = FontWeight.ExtraBold)) {
                                    append("${strings.helloGreeting},\n")
                                }
                                withStyle(SpanStyle(color = activeBlue, fontWeight = FontWeight.ExtraBold)) {
                                    append("${profile.firstName}!")
                                }
                            },
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontSize = 23.sp,
                                lineHeight = 27.sp,
                                letterSpacing = (-0.3).sp,
                            ),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isSignedIn) motivationalQuote else ext.keepLearningAchieveMore,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.SemiBold,
                            ),
                            color = palette.textSecondary,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Surface(
                        shape = RoundedCornerShape(SmartButtonCorner),
                        color = palette.glassMint,
                        border = BorderStroke(SmartBorderWidthBold, cardBorder),
                        shadowElevation = 2.dp,
                        onClick = onOpenAiAssistant,
                        modifier = Modifier
                            .heightIn(min = 50.dp)
                            .testTag("home_ask_ai_button"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = ext.askAiShort,
                                tint = activeBlue,
                                modifier = Modifier.size(20.dp),
                            )
                            Text(
                                text = ext.askAiShort,
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                ),
                                color = activeBlue,
                            )
                        }
                    }
                }
            }
        }

        // 3. Vibrant Blue Hero Banner with overhanging 3D Graduation Cap, Books & Pencil Mug
        item(key = "home_hero_showcase", contentType = "hero") {
            val heroBrush = remember(isClassicLight, palette) {
                if (isClassicLight) {
                    Brush.linearGradient(
                        colors = listOf(Color(0xFF4F93FF), RoyalBlue, CobaltDeep),
                        start = Offset.Zero,
                        end = Offset(900f, 450f),
                    )
                } else {
                    Brush.linearGradient(colors = listOf(palette.accentBright, palette.accentPrimary, palette.accentDeep))
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = ScreenBorderMargin)
                    .padding(top = 6.dp),
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 1.5.dp,
                            shape = RoundedCornerShape(8.dp),
                            ambientColor = activeBlue.copy(alpha = 0.25f),
                            spotColor = activeBlue.copy(alpha = 0.25f),
                        ),
                    shape = RoundedCornerShape(SmartCardCorner),
                    border = BorderStroke(SmartBorderWidthBold, palette.textPrimary),
                    color = Color.Transparent,
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(heroBrush),
                    ) {
                        // Subtle translucent wave sheen inside blue hero card
                        Canvas(modifier = Modifier.matchParentSize()) {
                            val w = size.width
                            val h = size.height
                            val wave = Path().apply {
                                moveTo(0f, h * 0.78f)
                                cubicTo(w * 0.35f, h * 0.55f, w * 0.65f, h * 1.05f, w, h * 0.55f)
                                lineTo(w, h)
                                lineTo(0f, h)
                                close()
                            }
                            drawPath(wave, PureWhite.copy(alpha = 0.10f))
                            drawCircle(
                                color = PureWhite.copy(alpha = 0.10f),
                                radius = w * 0.32f,
                                center = Offset(w * 0.76f, h * 0.32f),
                            )
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth(0.62f)
                                .padding(start = 16.dp, top = 14.dp, bottom = 14.dp, end = 6.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = ext.heroBannerTitle,
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    fontSize = 21.sp,
                                    lineHeight = 25.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                ),
                                color = PureWhite,
                                maxLines = 2,
                            )
                            Text(
                                text = ext.heroBannerSubtitle,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontSize = 12.5.sp,
                                    lineHeight = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                ),
                                color = PureWhite.copy(alpha = 0.96f),
                                maxLines = 2,
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Surface(
                                shape = RoundedCornerShape(SmartButtonCorner),
                                color = PureWhite,
                                border = BorderStroke(SmartBorderWidth, palette.textPrimary),
                                shadowElevation = 1.5.dp,
                                onClick = if (isSignedIn) heroContinueClick else onOpenSignIn,
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag(if (isSignedIn) "home_continue_learning_button" else "home_sign_in_button"),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center,
                                ) {
                                    Text(
                                        text = if (isSignedIn) ext.continueBtn else ext.startLearning,
                                        style = MaterialTheme.typography.labelLarge.copy(
                                            fontSize = 13.5.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                        ),
                                        color = activeBlue,
                                    )
                                    Spacer(Modifier.width(5.dp))
                                    Icon(
                                        imageVector = Icons.Rounded.ChevronRight,
                                        contentDescription = null,
                                        tint = activeBlue,
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                            }
                        }
                    }
                }

                // 3D stacked books + cap + pencil cup rising cleanly at top-right of banner
                HeroGraduationBooksArtwork(
                    modifier = Modifier
                        .size(width = 160.dp, height = 152.dp)
                        .align(Alignment.TopEnd)
                        .offset(x = (-6).dp, y = (-20).dp),
                )
            }
        }

        // 4. Continue Learning Card
        if (featuredCourse != null) {
            item(key = "home_continue_learning", contentType = "continue_learning") {
                val activeLesson = remember(featuredCourse) {
                    featuredCourse.lessons.firstOrNull { !it.isCompleted } ?: featuredCourse.lessons.firstOrNull()
                }
                val lessonLine = if (activeLesson != null) {
                    "${ext.lessonWord} ${activeLesson.number}: ${activeLesson.title}"
                } else {
                    featuredCourse.totalLessonsLabel
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = ScreenBorderMargin),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    HomeSectionHeaderRow(
                        icon = Icons.Rounded.PlayCircle,
                        iconTint = activeBlue,
                        title = strings.continueLearning,
                        actionLabel = strings.seeAll,
                        accentColor = activeBlue,
                        onActionClick = { onNavigateTab(MainTab.COURSES) },
                    )

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(
                                1.5.dp,
                                RoundedCornerShape(SmartCardCorner),
                                ambientColor = Color.Black.copy(alpha = 0.08f),
                            )
                            .testTag("home_continue_course_card"),
                        shape = RoundedCornerShape(SmartCardCorner),
                        color = cardBg,
                        border = BorderStroke(SmartBorderWidthBold, cardBorder),
                        onClick = { onContinueLearning(featuredCourse.id) },
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(15.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            CourseCardArtwork(
                                theme = featuredCourse.theme,
                                grade = featuredCourse.grade,
                                stream = featuredCourse.stream,
                                subject = featuredCourse.subject,
                                modifier = Modifier.size(width = 86.dp, height = 110.dp),
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(5.dp),
                            ) {
                                Text(
                                    text = featuredCourse.title,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontSize = 15.sp,
                                        lineHeight = 19.sp,
                                        fontWeight = FontWeight.Bold,
                                    ),
                                    color = palette.textPrimary,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(4.dp),
                                        color = if (isClassicLight) GlassMint else palette.glassMint,
                                        border = BorderStroke(1.dp, cardBorder),
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.School,
                                                contentDescription = null,
                                                tint = activeBlue,
                                                modifier = Modifier.size(12.dp),
                                            )
                                            Text(
                                                text = localizedGradeLabel(featuredCourse.grade, lang),
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.ExtraBold,
                                                ),
                                                color = activeBlue,
                                            )
                                        }
                                    }

                                    SmartPillCtaButton(
                                        text = ext.continueBtn,
                                        leadingIcon = Icons.Rounded.PlayArrow,
                                        onClick = { onContinueLearning(featuredCourse.id) },
                                        height = 48.dp,
                                        horizontalPadding = 14.dp,
                                        fontSize = 12.5.sp,
                                    )
                                }

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.PlayCircle,
                                        contentDescription = null,
                                        tint = activeBlue,
                                        modifier = Modifier.size(13.dp),
                                    )
                                    Text(
                                        text = lessonLine,
                                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                                        color = palette.textSecondary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    LinearProgressIndicator(
                                        progress = { (featuredCourse.progressPercent.coerceIn(0, 100)) / 100f },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(7.dp)
                                            .clip(RoundedCornerShape(3.dp)),
                                        color = activeBlue,
                                        trackColor = if (isClassicLight) Color(0xFFE3ECFA) else palette.glassMint,
                                    )
                                    Text(
                                        text = "${featuredCourse.progressPercent}%",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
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

        // 6. Recommended Courses (2-column style horizontal row matching reference)
        if (popularCourses.isNotEmpty()) {
            item(key = "home_recommended_courses", contentType = "recommended_courses") {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    HomeSectionHeaderRow(
                        icon = Icons.Rounded.Star,
                        iconTint = GoldAccent,
                        title = ext.recommendedCourses,
                        actionLabel = strings.seeAll,
                        accentColor = activeBlue,
                        onActionClick = { onNavigateTab(MainTab.COURSES) },
                        modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                    )

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = ScreenBorderMargin),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(items = popularCourses.take(6), key = { "rec_${it.id}" }) { course ->
                            val openCourse = remember(course.id) { { onContinueLearning(course.id) } }
                            HomeRecommendedCourseCard(
                                course = course,
                                activeBlue = activeBlue,
                                cardBg = cardBg,
                                cardBorder = cardBorder,
                                onStartClick = openCourse,
                            )
                        }
                    }
                }
            }
        }

        // 7. Boxed Quick Study Tools Row (My Results + Study Planner + Exams + Courses)
        item(key = "home_quick_tools_row", contentType = "quick_tools") {
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = ScreenBorderMargin),
                cornerRadius = SmartCardCorner,
                containerColor = cardBg,
                borderColor = cardBorder,
                borderWidth = SmartBorderWidthBold,
                elevation = 1.5.dp,
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = ext.quickNavLabel,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = palette.textPrimary,
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        SmartPillCtaButton(
                            text = strings.resultsTab,
                            leadingIcon = Icons.Rounded.Assessment,
                            onClick = { onQuickShortcut("My Results") },
                            modifier = Modifier.weight(1f),
                            height = 50.dp,
                            horizontalPadding = 12.dp,
                            fontSize = 13.sp,
                            testTag = "quick_access_my_results",
                        )
                        SmartPillCtaButton(
                            text = ext.studyPlanBtn,
                            leadingIcon = Icons.Rounded.EventNote,
                            onClick = onOpenStudyPlanner,
                            modifier = Modifier.weight(1f),
                            height = 50.dp,
                            horizontalPadding = 12.dp,
                            fontSize = 13.sp,
                            testTag = "quick_access_study_plan",
                        )
                    }
                }
            }
        }

        // 8. Optional Live Upcoming Activity
        if (upcomingActivity != null) {
            item(key = "home_upcoming", contentType = "upcoming") {
                ComponentSectionBox {
                    SectionTitleRow(
                        title = strings.upcomingActivities,
                        icon = Icons.Rounded.CalendarMonth,
                        actionText = strings.seeAll,
                        onActionClick = { onNavigateTab(MainTab.EXAM) },
                    )
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = palette.glassMint.copy(alpha = 0.85f),
                        border = BorderStroke(1.dp, cardBorder),
                        onClick = { onViewUpcomingExam(upcomingActivity.linkedExamId) },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Surface(
                                modifier = Modifier.width(54.dp),
                                shape = RoundedCornerShape(4.dp),
                                color = palette.card,
                                border = BorderStroke(1.dp, cardBorder),
                            ) {
                                Column(
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                ) {
                                    Text(upcomingActivity.monthShort, style = MaterialTheme.typography.labelSmall, color = activeBlue, fontWeight = FontWeight.Bold)
                                    Text(upcomingActivity.dayNumber, style = MaterialTheme.typography.titleMedium, color = palette.textPrimary)
                                    Text(upcomingActivity.weekdayShort, style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(upcomingActivity.title, style = MaterialTheme.typography.titleSmall, color = palette.textPrimary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(upcomingActivity.subtitle, style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
                            }
                            SecondaryGreenButton(
                                text = strings.viewDetails,
                                leadingIcon = Icons.Rounded.Event,
                                onClick = { onViewUpcomingExam(upcomingActivity.linkedExamId) },
                                height = 44.dp,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeSectionHeaderRow(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    actionLabel: String,
    accentColor: Color,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(19.dp),
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = 16.5.sp,
                    fontWeight = FontWeight.Bold,
                ),
                color = palette.textPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }

        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .clickable(onClick = onActionClick)
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = actionLabel,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                ),
                color = accentColor,
            )
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = actionLabel,
                tint = accentColor,
                modifier = Modifier.size(15.dp),
            )
        }
    }
}

@Composable
private fun HomeRecommendedCourseCard(
    course: Course,
    activeBlue: Color,
    cardBg: Color,
    cardBorder: Color,
    onStartClick: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val ext = LocalExtendedStrings.current
    val lang = LocalAppLanguage.current
    val chaptersCount = remember(course.lessons) {
        val units = course.lessons.map { it.unitTitle }.distinct().size
        maxOf(units, course.lessons.size).coerceAtLeast(1)
    }

    Surface(
        modifier = Modifier
            .width(256.dp)
            .shadow(
                1.5.dp,
                RoundedCornerShape(SmartCardCorner),
                ambientColor = Color.Black.copy(alpha = 0.08f),
            ),
        shape = RoundedCornerShape(SmartCardCorner),
        color = cardBg,
        border = BorderStroke(SmartBorderWidthBold, cardBorder),
        onClick = onStartClick,
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                CourseCardArtwork(
                    theme = course.theme,
                    grade = course.grade,
                    stream = course.stream,
                    subject = course.subject,
                    modifier = Modifier.size(width = 72.dp, height = 94.dp),
                )
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp),
                ) {
                    Text(
                        text = "${course.subject}\n${localizedGradeLabel(course.grade, lang)}",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontSize = 13.5.sp,
                            lineHeight = 17.sp,
                            fontWeight = FontWeight.ExtraBold,
                        ),
                        color = palette.textPrimary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = course.description,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 11.sp,
                            lineHeight = 14.sp,
                        ),
                        color = palette.textSecondary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                        contentDescription = null,
                        tint = activeBlue,
                        modifier = Modifier.size(14.dp),
                    )
                    Text(
                        text = "$chaptersCount ${ext.chaptersWord}",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp, fontWeight = FontWeight.SemiBold),
                        color = palette.textSecondary,
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Schedule,
                        contentDescription = null,
                        tint = palette.textSecondary,
                        modifier = Modifier.size(14.dp),
                    )
                    Text(
                        text = course.durationText,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp, fontWeight = FontWeight.SemiBold),
                        color = palette.textSecondary,
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(3.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = null,
                        tint = GoldAccent,
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = "${course.rating}",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                        ),
                        color = palette.textPrimary,
                    )
                    Text(
                        text = "(12K)",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                        color = palette.textSecondary,
                    )
                }

                SmartPillCtaButton(
                    text = ext.startLearning,
                    onClick = onStartClick,
                    height = 48.dp,
                    horizontalPadding = 12.dp,
                    fontSize = 12.sp,
                )
            }
        }
    }
}
