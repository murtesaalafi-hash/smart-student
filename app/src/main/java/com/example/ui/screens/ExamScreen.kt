package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.FormatListBulleted
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.model.*
import com.example.ui.components.*
import com.example.ui.localization.LocalAppStrings
import com.example.ui.localization.LocalExtendedStrings
import com.example.ui.localization.localizedExamTypeLabel
import com.example.ui.localization.localizedGradeLabel
import com.example.ui.localization.localizedStreamLabel
import com.example.ui.theme.*

@Composable
fun ExamScreen(
    exams: List<ExamItem>,
    selectedGrade: GradeLevel,
    selectedExamType: ExamType,
    selectedSemester: Semester,
    selectedSubject: String,
    selectedExamStream: AcademicStream? = null,
    selectedExamYear: Int? = null,
    averageScore: Int,
    examsTakenCount: Int,
    bestScore: Int,
    unreadNotifications: Int,
    onSelectGrade: (GradeLevel) -> Unit,
    onSelectExamType: (ExamType) -> Unit,
    onSelectSemester: (Semester) -> Unit,
    onSelectSubject: (String) -> Unit,
    onSelectExamStream: (AcademicStream?) -> Unit = {},
    onSelectExamYear: (Int?) -> Unit = {},
    onStartExam: (String) -> Unit,
    onNotificationsClick: () -> Unit,
    onOpenCourseForExam: (ExamItem) -> Unit = {},
    isAdmin: Boolean = false,
    profileStream: AcademicStream = AcademicStream.availableFor(selectedGrade).first(),
    onProfileClick: () -> Unit = {},
    onBack: () -> Unit = {},
    isSignedIn: Boolean = true,
    showHeader: Boolean = false,
    subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
    onUpgradeToPremium: () -> Unit = {},
    onStartExamWithMode: (String, ExamMode) -> Unit = { id, _ -> onStartExam(id) },
    hasPaidOrEarnedBasic: Boolean = true,
    freePreviewEnabled: Boolean = true,
    referralEnabled: Boolean = true,
    paymentEnabled: Boolean = true,
    onUpgradeToBasic: () -> Unit = onUpgradeToPremium,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val ext = LocalExtendedStrings.current
    val appLanguage = LocalAppLanguage.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val activeBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val cardBg = if (isClassicLight) PureWhite else palette.card
    val cardBorder = palette.softBorder

    var previewExam by remember { mutableStateOf<ExamItem?>(null) }
    var activeSection by remember(selectedGrade) { mutableStateOf("ALL") }

    val canBrowseAllTiers = isAdmin || !isSignedIn || !paymentEnabled || subscriptionPackage == SubscriptionPackage.PREMIUM
    val isBasicStudent = isSignedIn && !isAdmin && paymentEnabled && subscriptionPackage == SubscriptionPackage.BASIC
    val effectiveStreamFilter = if (canBrowseAllTiers) selectedExamStream else profileStream

    val isFreePreviewPausedForStudent = isSignedIn && !isAdmin && paymentEnabled && !hasPaidOrEarnedBasic && !freePreviewEnabled

    val accessibleExams = remember(
        exams,
        selectedGrade,
        effectiveStreamFilter,
        isAdmin,
        isSignedIn,
        paymentEnabled,
        subscriptionPackage,
        hasPaidOrEarnedBasic,
        isFreePreviewPausedForStudent,
    ) {
        if (isFreePreviewPausedForStudent) {
            emptyList()
        } else {
            exams.filter { exam ->
                val isExamPageType = exam.examType == ExamType.ENTRANCE || exam.examType == ExamType.MODEL
                if (!isExamPageType) {
                    false
                } else if (isAdmin) {
                    exam.isAccessibleTo(
                        studentGrade = selectedGrade,
                        studentStream = effectiveStreamFilter,
                        isAdmin = true,
                        subscriptionPackage = SubscriptionPackage.PREMIUM,
                        isSignedIn = true,
                        hasPaidOrEarnedBasic = true,
                    ) && exam.grade == selectedGrade
                } else if (!isSignedIn || !paymentEnabled) {
                    true
                } else {
                    exam.isAccessibleTo(
                        studentGrade = selectedGrade,
                        studentStream = effectiveStreamFilter,
                        isAdmin = false,
                        subscriptionPackage = subscriptionPackage,
                        isSignedIn = true,
                        hasPaidOrEarnedBasic = hasPaidOrEarnedBasic,
                    )
                }
            }
        }
    }

    val subjectPriority = remember { rememberSubjectPriorityOrder() }

    val orderedExams = remember(accessibleExams, subjectPriority, selectedExamYear, activeSection) {
        val sectionFiltered = when (activeSection) {
            "ENTRANCE" -> accessibleExams.filter { it.examType == ExamType.ENTRANCE }
            "MODEL" -> accessibleExams.filter { it.examType == ExamType.MODEL }
            else -> accessibleExams
        }
        val yearFiltered = if (selectedExamYear != null) {
            sectionFiltered.filter { exam ->
                if (exam.examType == ExamType.ENTRANCE) {
                    exam.examYear == selectedExamYear
                } else {
                    activeSection != "ENTRANCE" && (exam.examYear == null || exam.examYear == selectedExamYear)
                }
            }
        } else {
            sectionFiltered
        }

        yearFiltered.sortedWith(
            compareBy<ExamItem>(
                {
                    when (it.examType) {
                        ExamType.ENTRANCE -> 0
                        ExamType.MODEL -> 1
                        ExamType.FINAL -> 2
                        ExamType.MID -> 3
                    }
                },
                // Order Entrance & Model exams primarily by selected/descending Year (2017 down to 1995)
                { if (it.examType == ExamType.ENTRANCE || it.examType == ExamType.MODEL) -(it.examYear ?: 0) else 0 },
                { subjectPriority[it.subject.lowercase()] ?: 99 },
                { it.subject },
                { it.title },
            ),
        )
    }

    val categoryOrder = remember(activeSection) {
        when (activeSection) {
            "ENTRANCE" -> listOf(ExamType.ENTRANCE)
            "MODEL" -> listOf(ExamType.MODEL)
            else -> listOf(ExamType.ENTRANCE, ExamType.MODEL)
        }
    }
    val examsByCategory = remember(orderedExams, categoryOrder) {
        categoryOrder.mapNotNull { type ->
            val items = orderedExams.filter { it.examType == type }
            if (items.isEmpty()) null else type to items
        }
    }
    var collapsedCategories by remember(selectedGrade, profileStream) {
        mutableStateOf<Set<ExamType>>(emptySet())
    }

    val completedCount = remember(accessibleExams) {
        accessibleExams.count { it.status == ExamStatus.COMPLETED }
    }
    val totalAccessible = accessibleExams.size.coerceAtLeast(1)
    val progressPct = ((completedCount * 100f) / totalAccessible).toInt().coerceIn(0, 100)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("exam_lazy_list"),
        contentPadding = PaddingValues(top = if (showHeader) 0.dp else 14.dp, bottom = if (showHeader) 112.dp else 28.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (showHeader) {
            item(key = "exam_header", contentType = "header") {
                SmartStudentHeader(
                    unreadCount = unreadNotifications,
                    onNotificationsClick = onNotificationsClick,
                    onSettingsClick = null,
                    onProfileClick = onProfileClick,
                )
            }
        }

        // 2. "Our Exams" Hero Row (matching "Our Courses" & "My Profile" typography and spacing)
        item(key = "exam_hero_title", contentType = "hero_title") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = ScreenBorderMargin),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        shape = RoundedCornerShape(SmartCardCorner),
                        color = cardBg,
                        border = BorderStroke(SmartBorderWidthBold, cardBorder),
                        modifier = Modifier
                            .weight(1.15f)
                            .heightIn(min = 106.dp)
                            .shadow(
                                1.5.dp,
                                RoundedCornerShape(SmartCardCorner),
                                ambientColor = Color.Black.copy(alpha = 0.08f),
                            ),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            contentAlignment = Alignment.CenterStart,
                        ) {
                            Text(
                                text = ext.ourExamsTitle,
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    fontSize = 26.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = (-0.3).sp,
                                ),
                                color = palette.textPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Surface(
                        shape = RoundedCornerShape(SmartCardCorner),
                        color = Color(0xFFEAF3FF),
                        border = BorderStroke(SmartBorderWidthBold, cardBorder),
                        modifier = Modifier
                            .size(width = 112.dp, height = 106.dp)
                            .shadow(
                                1.5.dp,
                                RoundedCornerShape(SmartCardCorner),
                                ambientColor = Color.Black.copy(alpha = 0.08f),
                            ),
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_trophy_hero),
                            contentDescription = "Exam readiness trophy",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                }
            }
        }

        // 3. Separated Exam Sections Bar (All / Entrance Exams / Model Exams)
        item(key = "exam_section_tabs_card", contentType = "section_tabs") {
            val sectionOptions = listOf(
                "ALL" to ext.allExamsFilter,
                "ENTRANCE" to "${ext.entranceExamsLabel} (${accessibleExams.count { it.examType == ExamType.ENTRANCE }})",
                "MODEL" to "${ext.modelExamsLabel} (${accessibleExams.count { it.examType == ExamType.MODEL }})",
            )
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("exam_section_tabs"),
                contentPadding = PaddingValues(horizontal = ScreenBorderMargin),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(sectionOptions, key = { it.first }) { (key, label) ->
                    val selected = activeSection == key
                    Surface(
                        shape = RoundedCornerShape(SmartButtonCorner),
                        color = if (selected) activeBlue else cardBg,
                        border = BorderStroke(SmartBorderWidthBold, if (selected) palette.textPrimary else cardBorder),
                        onClick = { activeSection = key },
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("exam_section_tab_${key.lowercase()}"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            val icon = when (key) {
                                "ENTRANCE" -> Icons.Rounded.WorkspacePremium
                                "MODEL" -> Icons.Rounded.AssignmentTurnedIn
                                "COURSE" -> Icons.Rounded.School
                                else -> Icons.Rounded.Apps
                            }
                            Icon(
                                imageVector = icon,
                                contentDescription = label,
                                tint = if (selected) PureWhite else activeBlue,
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.Bold,
                                ),
                                color = if (selected) PureWhite else palette.textPrimary,
                            )
                        }
                    }
                }
            }
        }

        // 4. Year Selection Bar ABOVE Exams (1995 to 2017 E.C.)
        if (selectedGrade == GradeLevel.GRADE_12 || accessibleExams.any { it.examYear != null }) {
            item(key = "exam_year_selector_bar", contentType = "year_bar") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = ScreenBorderMargin)
                        .shadow(
                            1.5.dp,
                            RoundedCornerShape(SmartCardCorner),
                            ambientColor = Color.Black.copy(alpha = 0.08f),
                        )
                        .testTag("exam_year_bar"),
                    shape = RoundedCornerShape(SmartCardCorner),
                    color = cardBg,
                    border = BorderStroke(SmartBorderWidthBold, cardBorder),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CalendarMonth,
                                    contentDescription = null,
                                    tint = activeBlue,
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = if (activeSection == "MODEL") "Model Exam Years (2017–2018 E.C.)" else "Entrance Exam Years (1995–2018 E.C.)",
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontSize = 12.5.sp,
                                        fontWeight = FontWeight.Bold,
                                    ),
                                    color = palette.textPrimary,
                                )
                            }
                            if (selectedExamYear != null) {
                                Text(
                                    text = "Year $selectedExamYear",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = GoldAccent,
                                )
                            }
                        }

                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 14.dp),
                            horizontalArrangement = Arrangement.spacedBy(7.dp),
                        ) {
                            item(key = "year_all") {
                                val selected = selectedExamYear == null
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = if (selected) activeBlue else if (isClassicLight) SoftCanvas else palette.glassMint,
                                    border = BorderStroke(1.dp, if (selected) activeBlue else cardBorder),
                                    onClick = { onSelectExamYear(null) },
                                    modifier = Modifier
                                        .heightIn(min = 40.dp)
                                        .testTag("exam_year_all"),
                                ) {
                                    Box(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Text(
                                            text = "All Years",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = if (selected) PureWhite else palette.textPrimary,
                                        )
                                    }
                                }
                            }
                            items(if (activeSection == "MODEL") listOf(2018, 2017) else ENTRANCE_EXAM_YEARS.reversed(), key = { "year_$it" }) { year ->
                                val selected = selectedExamYear == year
                                val lockedForBasic = isBasicStudent && activeSection != "MODEL" && year !in com.example.data.AccessPolicy.BASIC_ENTRANCE_YEARS
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = when {
                                        selected -> GoldAccent
                                        lockedForBasic -> palette.lockedBg
                                        isClassicLight -> SoftCanvas
                                        else -> palette.glassMint
                                    },
                                    border = BorderStroke(
                                        1.5.dp,
                                        when {
                                            selected -> GoldAccent
                                            lockedForBasic -> palette.neutralBorder
                                            else -> cardBorder
                                        },
                                    ),
                                    onClick = { onSelectExamYear(year) },
                                    modifier = Modifier
                                        .heightIn(min = 40.dp)
                                        .testTag("exam_year_$year"),
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    ) {
                                        if (lockedForBasic) {
                                            Icon(
                                                imageVector = Icons.Rounded.Lock,
                                                contentDescription = "Premium year",
                                                tint = palette.textSecondary,
                                                modifier = Modifier.size(12.dp),
                                            )
                                        }
                                        Text(
                                            text = "$year E.C.",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontFamily = OutfitFontFamily,
                                                fontWeight = FontWeight.Bold,
                                            ),
                                            color = when {
                                                selected -> PureWhite
                                                lockedForBasic -> palette.textSecondary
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
        }

        // 5. Separated Category-Organized Exam Sections (Entrance, Model, Midterm, Final)
        if (examsByCategory.isEmpty()) {
            val isBlockedByBasicTier = isBasicStudent && hasPaidOrEarnedBasic && activeSection != "MODEL" && selectedExamYear != null && selectedExamYear !in com.example.data.AccessPolicy.BASIC_ENTRANCE_YEARS
            item(key = "exam_empty_filter") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = ScreenBorderMargin),
                    shape = RoundedCornerShape(SmartCardCorner),
                    color = cardBg,
                    border = BorderStroke(
                        SmartBorderWidthBold,
                        if (isBlockedByBasicTier || isFreePreviewPausedForStudent) GoldAccent else cardBorder,
                    ),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = when {
                                isFreePreviewPausedForStudent -> Icons.Rounded.Lock
                                isBlockedByBasicTier -> Icons.Rounded.WorkspacePremium
                                else -> Icons.Rounded.SearchOff
                            },
                            contentDescription = null,
                            tint = if (isBlockedByBasicTier || isFreePreviewPausedForStudent) GoldAccent else activeBlue,
                            modifier = Modifier.size(38.dp),
                        )
                        Text(
                            text = when {
                                isFreePreviewPausedForStudent -> {
                                    val referralHint = if (referralEnabled) " or invite 25 approved & paid friends" else ""
                                    "Free Exam Preview Paused — Pay 300 Birr$referralHint to unlock 2013, 2016–2018 & Model exams!"
                                }
                                isBlockedByBasicTier ->
                                    "Basic Package includes 2013, 2016, 2017 & 2018 E.C. Entrance Exams plus all Model Exams. Upgrade to Premium (500 Birr) to unlock ${selectedExamYear} E.C. & all years."
                                selectedGrade != GradeLevel.GRADE_12 ->
                                    "Mid & Final exams are available inside each subject under Courses. National Entrance & Model exams unlock above."
                                else ->
                                    ext.noExamsFound
                            },
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                            color = palette.textPrimary,
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            if (isFreePreviewPausedForStudent) {
                                PrimaryGreenButton(
                                    text = "Unlock Basic Mode (300 Birr)",
                                    showTrailingArrow = false,
                                    onClick = onUpgradeToBasic,
                                    height = 48.dp,
                                    testTag = "exam_unlock_basic_button",
                                )
                            } else if (isBlockedByBasicTier) {
                                PrimaryGreenButton(
                                    text = ext.upgradeFullLabel,
                                    showTrailingArrow = false,
                                    onClick = onUpgradeToPremium,
                                    height = 48.dp,
                                    testTag = "exam_upgrade_premium_button",
                                )
                            }
                            if (selectedExamYear != null || activeSection != "ALL") {
                                SecondaryGreenButton(
                                    text = ext.resetFiltersLabel,
                                    onClick = {
                                        onSelectExamYear(null)
                                        activeSection = "ALL"
                                    },
                                    height = 48.dp,
                                )
                            }
                        }
                    }
                }
            }
        } else {
            examsByCategory.forEach { (categoryType, categoryExams) ->
                val isExpanded = categoryType !in collapsedCategories
                item(key = "exam_category_${categoryType.name}", contentType = "category_banner") {
                    ExamCategoryHeaderCard(
                        examType = categoryType,
                        examCount = categoryExams.size,
                        completedCount = categoryExams.count { it.status == ExamStatus.COMPLETED },
                        isExpanded = isExpanded,
                        isClassicLight = isClassicLight,
                        onToggleExpand = {
                            collapsedCategories = if (isExpanded) {
                                collapsedCategories + categoryType
                            } else {
                                collapsedCategories - categoryType
                            }
                        },
                        modifier = Modifier
                            .padding(horizontal = ScreenBorderMargin)
                            .testTag("exam_category_${categoryType.name.lowercase()}"),
                    )
                }

                if (isExpanded) {
                    items(
                        items = categoryExams,
                        key = { exam -> "exam_row_${exam.id}" },
                        contentType = { "exam_card" },
                    ) { exam ->
                        val previewClick = remember(exam.id) { { previewExam = exam } }
                        ExamListCard(
                            exam = exam,
                            fallbackStream = profileStream,
                            isClassicLight = isClassicLight,
                            onCardClick = previewClick,
                            onStartClick = previewClick,
                            modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                        )
                    }
                }
            }
        }

        // 6. Bottom Exam Progress Card
        item(key = "exam_progress_banner", contentType = "progress_banner") {
            ExamProgressTrophyBanner(
                completedCount = completedCount,
                totalCount = accessibleExams.size,
                progressPercent = progressPct,
                isClassicLight = isClassicLight,
                modifier = Modifier.padding(horizontal = ScreenBorderMargin, vertical = 4.dp),
            )
        }
    }

    previewExam?.let { modalExam ->
        ExamOverviewModal(
            exam = modalExam,
            isClassicLight = isClassicLight,
            onStartExam = { chosenMode ->
                previewExam = null
                onStartExamWithMode(modalExam.id, chosenMode)
            },
            onOpenCourse = {
                previewExam = null
                onOpenCourseForExam(modalExam)
            },
            onDismiss = { previewExam = null },
        )
    }
}

private fun rememberSubjectPriorityOrder(): Map<String, Int> = mapOf(
    "sat" to 0,
    "english" to 1,
    "mathematics" to 2,
    "physics" to 3,
    "chemistry" to 4,
    "biology" to 5,
    "information technology" to 6,
    "ict" to 6,
    "economics" to 7,
    "history" to 8,
    "geography" to 9,
    "agriculture" to 10,
    "civics" to 11,
    "citizenship education" to 11,
    "health and physical education" to 12,
)

@Composable
private fun ExamCategoryHeaderCard(
    examType: ExamType,
    examCount: Int,
    completedCount: Int,
    isExpanded: Boolean,
    isClassicLight: Boolean,
    onToggleExpand: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val accentBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val (categoryTitle, categorySubtitle, categoryIcon, categoryAccent) = when (examType) {
        ExamType.ENTRANCE -> listOf("National Entrance Exams", "Official past papers & practice", Icons.Rounded.WorkspacePremium, GoldAccent)
        ExamType.MODEL -> listOf("Model Exams", "Full-length readiness simulations", Icons.Rounded.AssignmentTurnedIn, GreenForestDeep)
        ExamType.FINAL -> listOf("Final Semester Exams", "Comprehensive end-of-term papers", Icons.Rounded.School, accentBlue)
        ExamType.MID -> listOf("Midterm Exams", "Focused unit & checkpoint tests", Icons.Rounded.Quiz, accentBlue)
    }
    val accent = categoryAccent as Color
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(SmartCardCorner),
        color = if (isClassicLight) GlassMint else palette.glassMint,
        border = BorderStroke(SmartBorderWidthBold, accent),
        onClick = onToggleExpand,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(accent.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = categoryIcon as ImageVector,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(22.dp),
                )
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = categoryTitle as String,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 16.5.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                    color = palette.textPrimary,
                )
                Text(
                    text = "${categorySubtitle as String} • $completedCount/$examCount done",
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.5.sp),
                    color = palette.textSecondary,
                )
            }
            Surface(
                shape = RoundedCornerShape(4.dp),
                color = palette.card,
                border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
            ) {
                Text(
                    text = "$examCount",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = accent,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
            }
            Icon(
                imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                contentDescription = if (isExpanded) "Collapse section" else "Expand section",
                tint = palette.textPrimary,
                modifier = Modifier.size(22.dp),
            )
        }
    }
}

@Composable
private fun ExamListCard(
    exam: ExamItem,
    fallbackStream: AcademicStream,
    isClassicLight: Boolean,
    onCardClick: () -> Unit,
    onStartClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val ext = LocalExtendedStrings.current
    val accentBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val cardBg = if (isClassicLight) PureWhite else palette.card
    val cardBorder = palette.softBorder

    val infoBg = when (exam.status) {
        ExamStatus.COMPLETED -> if (isClassicLight) Color(0xFFECFDF5) else palette.glassMint
        ExamStatus.LOCKED -> palette.lockedBg
        else -> if (isClassicLight) SoftCanvas else palette.glassMint.copy(alpha = 0.85f)
    }
    val infoTint = when (exam.status) {
        ExamStatus.COMPLETED -> SuccessGreen
        ExamStatus.LOCKED -> palette.textSecondary
        else -> accentBlue
    }
    val statusMessage = when (exam.status) {
        ExamStatus.COMPLETED -> "Completed — review or retake"
        ExamStatus.IN_PROGRESS -> "In progress — resume attempt"
        ExamStatus.LOCKED -> "Locked — complete prerequisites"
        ExamStatus.NOT_STARTED -> "Ready for timed attempt"
    }
    val yearPillText = if (exam.examType == ExamType.ENTRANCE) {
        buildString {
            if (exam.examYear != null) append("EE ${exam.examYear} E.C.")
            else if (!exam.setLabel.isNullOrBlank()) append(exam.setLabel)
            else append("National Entrance")
            exam.stream?.shortLabel?.let { append(" • $it") }
        }
    } else {
        when {
            exam.examYear != null -> "${exam.grade.label} • EE ${exam.examYear}"
            !exam.setLabel.isNullOrBlank() -> "${exam.grade.label} • ${exam.setLabel}"
            exam.semester != null -> "${exam.grade.label} • ${exam.semester.label}"
            else -> exam.grade.label
        }
    }
    val totalPoints = remember(exam.id, exam.questions.size, exam.expectedQuestionCount) {
        if (exam.questions.isNotEmpty()) exam.questions.sumOf { it.marks }.coerceAtLeast(exam.questions.size)
        else exam.expectedQuestionCount
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                1.5.dp,
                RoundedCornerShape(SmartCardCorner),
                ambientColor = Color.Black.copy(alpha = 0.08f),
            )
            .testTag("exam_card_${exam.id}"),
        shape = RoundedCornerShape(SmartCardCorner),
        color = cardBg,
        border = BorderStroke(SmartBorderWidthBold, cardBorder),
        onClick = onCardClick,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (exam.examType == ExamType.ENTRANCE) {
                EntranceExamCoverArtwork(
                    subject = exam.subject,
                    theme = exam.theme,
                    examYear = exam.examYear,
                    stream = exam.stream ?: fallbackStream,
                    subjectCode = exam.subjectCode,
                    bookletCode = exam.bookletCode,
                    modifier = Modifier
                        .size(width = 80.dp, height = 104.dp)
                        .testTag("entrance_exam_cover_${exam.id}"),
                )
            } else {
                CourseCardArtwork(
                    theme = exam.theme,
                    grade = exam.grade,
                    stream = exam.stream ?: fallbackStream,
                    subject = exam.subject,
                    modifier = Modifier.size(width = 80.dp, height = 104.dp),
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = exam.title,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontSize = 15.5.sp,
                            fontWeight = FontWeight.Bold,
                            lineHeight = 19.sp,
                        ),
                        color = palette.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(Brush.horizontalGradient(listOf(RoyalBlue, SkyCobalt))),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ChevronRight,
                            contentDescription = "Preview ${exam.title}",
                            tint = PureWhite,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }

                // Light-blue grade/year + ExamType badge row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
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
                                tint = accentBlue,
                                modifier = Modifier.size(12.dp),
                            )
                            Text(
                                text = yearPillText,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                ),
                                color = accentBlue,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }

                    val examTypeBg = when (exam.examType) {
                        ExamType.MODEL -> GreenForestDeep.copy(alpha = 0.14f)
                        ExamType.ENTRANCE -> GoldAccent.copy(alpha = 0.18f)
                        ExamType.FINAL -> RoyalBlue.copy(alpha = 0.14f)
                        ExamType.MID -> palette.glassMint
                    }
                    val examTypeTint = when (exam.examType) {
                        ExamType.MODEL -> GreenForestDeep
                        ExamType.ENTRANCE -> GoldAccent
                        else -> accentBlue
                    }
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = examTypeBg,
                        border = BorderStroke(1.dp, examTypeTint.copy(alpha = 0.45f)),
                    ) {
                        Text(
                            text = localizedExamTypeLabel(exam.examType, strings),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.ExtraBold,
                            ),
                            color = examTypeTint,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                        )
                    }
                }

                // Metrics strip matching Courses card separator style
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    ExamMiniMetric(
                        icon = Icons.Rounded.Schedule,
                        text = "${exam.durationMinutes} ${ext.minutesShort}",
                        tint = palette.textSecondary,
                    )
                    Text("|", style = MaterialTheme.typography.labelSmall, color = cardBorder)
                    ExamMiniMetric(
                        icon = Icons.AutoMirrored.Rounded.FormatListBulleted,
                        text = "${exam.displayQuestionCount} ${ext.questionsShort}",
                        tint = palette.textSecondary,
                    )
                    Text("|", style = MaterialTheme.typography.labelSmall, color = cardBorder)
                    ExamMiniMetric(
                        icon = Icons.Rounded.BarChart,
                        text = "$totalPoints pts",
                        tint = palette.textSecondary,
                    )
                }

                // Status + Gradient Pill CTA row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(6.dp),
                        color = infoBg,
                        border = BorderStroke(1.dp, cardBorder.copy(alpha = 0.55f)),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Info,
                                contentDescription = null,
                                tint = infoTint,
                                modifier = Modifier.size(13.dp),
                            )
                            Text(
                                text = statusMessage,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.Medium,
                                ),
                                color = infoTint,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }

                    if (exam.status == ExamStatus.LOCKED) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = palette.lockedBg,
                            border = BorderStroke(1.dp, palette.neutralBorder),
                            modifier = Modifier.heightIn(min = 42.dp),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(Icons.Rounded.Lock, strings.lockedLabel, tint = palette.textSecondary, modifier = Modifier.size(14.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(strings.lockedLabel, style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
                            }
                        }
                    } else {
                        val ctaLabel = when {
                            exam.status == ExamStatus.COMPLETED -> strings.retake
                            exam.status == ExamStatus.IN_PROGRESS -> "Resume"
                            else -> "Start Exam"
                        }
                        SmartPillCtaButton(
                            text = ctaLabel,
                            leadingIcon = Icons.Rounded.PlayArrow,
                            onClick = onStartClick,
                            height = 42.dp,
                            horizontalPadding = 14.dp,
                            fontSize = 12.sp,
                            testTag = "exam_start_${exam.id}",
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ExamMiniMetric(
    icon: ImageVector,
    text: String,
    tint: Color,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(12.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp, fontWeight = FontWeight.Medium),
            color = tint,
            maxLines = 1,
        )
    }
}

@Composable
private fun ExamProgressTrophyBanner(
    completedCount: Int,
    totalCount: Int,
    progressPercent: Int,
    isClassicLight: Boolean,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val activeBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val cardBg = if (isClassicLight) PureWhite else palette.card
    val cardBorder = palette.softBorder
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(1.5.dp, RoundedCornerShape(SmartCardCorner), ambientColor = Color.Black.copy(alpha = 0.08f)),
        shape = RoundedCornerShape(SmartCardCorner),
        color = cardBg,
        border = BorderStroke(SmartBorderWidthBold, cardBorder),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_trophy_hero),
                contentDescription = "Exam progress trophy",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(6.dp)),
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Your Exam Progress",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                    color = palette.textPrimary,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "You have completed $completedCount of $totalCount exams",
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.5.sp),
                    color = activeBlue,
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            CircularProgressRing(
                percent = progressPercent,
                size = 54.dp,
                strokeWidth = 5.5.dp,
            )
        }
    }
}

@Composable
private fun ExamOverviewModal(
    exam: ExamItem,
    isClassicLight: Boolean,
    onStartExam: (ExamMode) -> Unit,
    onOpenCourse: () -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val accentBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val cardBg = if (isClassicLight) PureWhite else palette.card
    val cardBorder = accentBlue.copy(alpha = if (isClassicLight) 0.42f else 0.72f)
    var selectedMode by remember(exam.id) { mutableStateOf(ExamMode.TIMED) }
    val totalPoints = remember(exam.id, exam.questions.size, exam.expectedQuestionCount) {
        if (exam.questions.isNotEmpty()) exam.questions.sumOf { it.marks }.coerceAtLeast(exam.questions.size)
        else exam.expectedQuestionCount
    }
    val hours = exam.durationMinutes / 60
    val mins = exam.durationMinutes % 60
    val formattedCountdown = "%02d:%02d:00".format(hours, mins)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = if (isClassicLight) SoftCanvas else palette.canvas,
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                SmartBlueCurvedHeader(
                    title = exam.title,
                    subtitle = if (exam.examType == ExamType.ENTRANCE) {
                        "${exam.subject} • ${exam.examType.label}${exam.examYear?.let { " • EE $it E.C." } ?: ""}"
                    } else {
                        "${exam.grade.label} • ${exam.subject} • ${exam.examType.label}"
                    },
                    onBack = onDismiss,
                    backTestTag = "exam_overview_close_button",
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = PureWhite.copy(alpha = 0.16f),
                        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.42f)),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            Icon(Icons.Rounded.Schedule, null, tint = PureWhite, modifier = Modifier.size(15.dp))
                            Text(
                                text = if (selectedMode == ExamMode.PRACTICE) "Untimed" else formattedCountdown,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = OutfitFontFamily,
                                    fontWeight = FontWeight.Bold,
                                ),
                                color = PureWhite,
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = ScreenBorderMargin, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = cardBg,
                        border = BorderStroke(1.dp, cardBorder),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            if (exam.examType == ExamType.ENTRANCE) {
                                EntranceExamCoverArtwork(
                                    subject = exam.subject,
                                    theme = exam.theme,
                                    examYear = exam.examYear,
                                    stream = exam.stream,
                                    subjectCode = exam.subjectCode,
                                    bookletCode = exam.bookletCode,
                                    modifier = Modifier.size(width = 72.dp, height = 94.dp),
                                )
                            } else {
                                CourseCardArtwork(
                                    theme = exam.theme,
                                    grade = exam.grade,
                                    stream = exam.stream,
                                    subject = exam.subject,
                                    modifier = Modifier.size(width = 72.dp, height = 94.dp),
                                )
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = exam.title,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontSize = 17.sp,
                                        fontWeight = FontWeight.Bold,
                                    ),
                                    color = palette.textPrimary,
                                )
                                val subtitle = buildString {
                                    if (exam.examType == ExamType.ENTRANCE) {
                                        append("National ${exam.examType.label}")
                                    } else {
                                        append("${exam.grade.label} • ${exam.examType.label}")
                                    }
                                    if (exam.examYear != null) append(" • EE ${exam.examYear} E.C.")
                                    if (exam.stream != null) append(" • ${exam.stream.shortLabel}")
                                }
                                Text(
                                    text = subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textSecondary,
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (isClassicLight) SoftCanvas else palette.glassMint,
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        ) {
                                            Icon(Icons.AutoMirrored.Rounded.FormatListBulleted, null, tint = accentBlue, modifier = Modifier.size(12.dp))
                                            Text(
                                                text = "Questions: ${exam.displayQuestionCount}",
                                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp, fontWeight = FontWeight.SemiBold),
                                                color = palette.textPrimary,
                                            )
                                        }
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (isClassicLight) Color(0xFFFFF8E1) else palette.goldContainer,
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        ) {
                                            Icon(Icons.Rounded.EmojiEvents, null, tint = GoldAccent, modifier = Modifier.size(12.dp))
                                            Text(
                                                text = "Points: $totalPoints",
                                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp, fontWeight = FontWeight.SemiBold),
                                                color = palette.textPrimary,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Timed Exam vs Practice Mode Selector
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = cardBg,
                        border = BorderStroke(1.dp, cardBorder),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(Icons.Rounded.Tune, null, tint = GreenForestDeep, modifier = Modifier.size(20.dp))
                                Text(
                                    text = "Choose Exam Mode",
                                    style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp, fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                val timedSelected = selectedMode == ExamMode.TIMED
                                val practiceSelected = selectedMode == ExamMode.PRACTICE
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 66.dp)
                                        .testTag("exam_mode_timed"),
                                    shape = RoundedCornerShape(6.dp),
                                    color = if (timedSelected) GreenForestDeep else palette.glassMint,
                                    border = BorderStroke(1.dp, if (timedSelected) GreenForestDeep else cardBorder),
                                    onClick = { selectedMode = ExamMode.TIMED },
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp),
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Icon(Icons.Rounded.Timer, null, tint = if (timedSelected) PureWhite else accentBlue, modifier = Modifier.size(18.dp))
                                            Text(
                                                text = "Timed Mode",
                                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                                color = if (timedSelected) PureWhite else palette.textPrimary,
                                            )
                                        }
                                        Text(
                                            text = "${exam.durationMinutes} min strict countdown",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (timedSelected) PureWhite.copy(alpha = 0.88f) else palette.textSecondary,
                                        )
                                    }
                                }

                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 66.dp)
                                        .testTag("exam_mode_practice"),
                                    shape = RoundedCornerShape(6.dp),
                                    color = if (practiceSelected) GreenForestDeep else palette.glassMint,
                                    border = BorderStroke(1.dp, if (practiceSelected) GreenForestDeep else cardBorder),
                                    onClick = { selectedMode = ExamMode.PRACTICE },
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp),
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Icon(Icons.Rounded.AutoStories, null, tint = if (practiceSelected) PureWhite else GreenForestDeep, modifier = Modifier.size(18.dp))
                                            Text(
                                                text = "Practice Mode",
                                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                                color = if (practiceSelected) PureWhite else palette.textPrimary,
                                            )
                                        }
                                        Text(
                                            text = "No timer & check answers",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (practiceSelected) PureWhite.copy(alpha = 0.88f) else palette.textSecondary,
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(Icons.Rounded.BarChart, null, tint = accentBlue, modifier = Modifier.size(20.dp))
                        Text(
                            text = "Exam Overview",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = palette.textPrimary,
                        )
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OverviewStatCard(
                            icon = Icons.Rounded.Schedule,
                            iconTint = accentBlue,
                            label = if (selectedMode == ExamMode.PRACTICE) "Pace" else "Time Limit",
                            value = if (selectedMode == ExamMode.PRACTICE) "Untimed" else "${exam.durationMinutes} Minutes",
                            isClassicLight = isClassicLight,
                            modifier = Modifier.weight(1f),
                        )
                        OverviewStatCard(
                            icon = Icons.Rounded.Help,
                            iconTint = accentBlue,
                            label = "Questions",
                            value = "${exam.displayQuestionCount}",
                            isClassicLight = isClassicLight,
                            modifier = Modifier.weight(1f),
                        )
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OverviewStatCard(
                            icon = Icons.Rounded.EmojiEvents,
                            iconTint = GoldAccent,
                            label = "Total Points",
                            value = "$totalPoints",
                            isClassicLight = isClassicLight,
                            modifier = Modifier.weight(1f),
                        )
                        OverviewStatCard(
                            icon = Icons.Rounded.WorkspacePremium,
                            iconTint = accentBlue,
                            label = "Passing Score",
                            value = "50%",
                            isClassicLight = isClassicLight,
                            modifier = Modifier.weight(1f),
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = cardBg,
                        border = BorderStroke(1.dp, cardBorder),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(Icons.Rounded.Description, null, tint = accentBlue, modifier = Modifier.size(20.dp))
                                Text(
                                    text = "Instructions",
                                    style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp, fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                )
                            }
                            val instructions = if (selectedMode == ExamMode.PRACTICE) {
                                listOf(
                                    "Practice at your own pace with no countdown timer.",
                                    "Pick any option to see instantly if it is correct with full explanation.",
                                    "You can flag questions to revisit later.",
                                    "No need to submit each question — instant grading on tap.",
                                )
                            } else {
                                listOf(
                                    "Answer all questions before the timer expires.",
                                    "You can flag questions to revisit later.",
                                    "Manage your time carefully across sections.",
                                    "Receive automatic grading & solutions upon submit.",
                                )
                            }
                            instructions.forEach { rule ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = accentBlue,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Text(
                                        text = rule,
                                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.sp),
                                        color = palette.textPrimary,
                                    )
                                }
                            }
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (isClassicLight) GlassMint else palette.glassMint,
                        border = BorderStroke(1.dp, cardBorder),
                        onClick = onOpenCourse,
                        modifier = Modifier.heightIn(min = 50.dp),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 13.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(Icons.Rounded.MenuBook, null, tint = accentBlue, modifier = Modifier.size(19.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "Review ${exam.subject} Course Notes First",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                                color = accentBlue,
                                modifier = Modifier.weight(1f),
                            )
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, null, tint = accentBlue, modifier = Modifier.size(18.dp))
                        }
                    }
                }

                Surface(
                    color = cardBg,
                    border = BorderStroke(1.dp, cardBorder),
                    shape = RoundedCornerShape(0.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = ScreenBorderMargin, vertical = 14.dp),
                    ) {
                        PrimaryGreenButton(
                            text = if (selectedMode == ExamMode.PRACTICE) "Start Practice Mode" else "Start Timed Exam",
                            leadingIcon = Icons.Rounded.PlayArrow,
                            showTrailingArrow = false,
                            onClick = { onStartExam(selectedMode) },
                            modifier = Modifier.fillMaxWidth(),
                            height = 56.dp,
                            testTag = "exam_overview_start_button",
                        )
                    }
                }
            }
        }
    }
}

private fun activeBlueStroke(accent: Color): Color = accent.copy(alpha = 0.30f)

@Composable
private fun OverviewStatCard(
    icon: ImageVector,
    iconTint: Color,
    label: String,
    value: String,
    isClassicLight: Boolean,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val cardBorder = palette.softBorder
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(SmartCardCorner),
        color = if (isClassicLight) PureWhite else palette.card,
        border = BorderStroke(SmartBorderWidthBold, cardBorder),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(iconTint.copy(alpha = 0.14f))
                    .border(1.dp, iconTint.copy(alpha = 0.45f), RoundedCornerShape(6.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, contentDescription = label, tint = iconTint, modifier = Modifier.size(20.dp))
            }
            Column {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                    color = palette.textSecondary,
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = OutfitFontFamily,
                    ),
                    color = palette.textPrimary,
                )
            }
        }
    }
}
