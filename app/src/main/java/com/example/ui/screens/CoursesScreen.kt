package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.LocalAssetSeedLoader
import com.example.data.TextbookBookRepository
import com.example.model.*
import com.example.ui.components.*
import com.example.ui.localization.LocalAppStrings
import com.example.ui.localization.LocalExtendedStrings
import com.example.ui.localization.localizedGradeLabel
import com.example.ui.localization.localizedStreamLabel
import com.example.ui.theme.*

@Composable
fun CoursesScreen(
    profileGrade: GradeLevel,
    courses: List<Course>,
    activeFilter: CourseTabFilter,
    selectedGradeFilter: GradeLevel?,
    searchQuery: String,
    selectedSubjectFilter: String,
    unreadNotifications: Int,
    onFilterChange: (CourseTabFilter) -> Unit,
    onGradeFilterChange: (GradeLevel?) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onSubjectFilterChange: (String) -> Unit,
    onOpenCourse: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onNotificationsClick: () -> Unit,
    isAdmin: Boolean = false,
    profileStream: AcademicStream = AcademicStream.availableFor(profileGrade).first(),
    selectedStreamFilter: AcademicStream? = null,
    onStreamFilterChange: (AcademicStream?) -> Unit = {},
    onRestrictedCourseAttempt: (GradeLevel) -> Unit = {},
    onOpenCourseNotes: (String) -> Unit = onOpenCourse,
    onProfileClick: () -> Unit = {},
    onBack: () -> Unit = {},
    textbooks: List<TextbookItem> = emptyList(),
    onEnsureTextbookLoaded: (String) -> Unit = {},
    isSignedIn: Boolean = true,
    showHeader: Boolean = false,
    subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
    isFreeTier: Boolean = false,
    paymentEnabled: Boolean = true,
    textbooksEnabled: Boolean = true,
    freePreviewEnabled: Boolean = true,
    referralEnabled: Boolean = true,
    onUpgradeToBasic: () -> Unit = {},
    onUpgradeToPremium: () -> Unit = {},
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
    var showFilters by rememberSaveable { mutableStateOf(false) }
    var isBoxGridView by rememberSaveable { mutableStateOf(true) }
    var activeTextbook by remember { mutableStateOf<TextbookItem?>(null) }

    val canBrowseAllGrades = isAdmin || !isSignedIn || (!isFreeTier && subscriptionPackage == SubscriptionPackage.PREMIUM)

    val accessibleCourses = remember(
        courses,
        profileGrade,
        profileStream,
        isAdmin,
        isSignedIn,
        canBrowseAllGrades,
        subscriptionPackage,
        selectedGradeFilter,
        selectedStreamFilter,
    ) {
        if (canBrowseAllGrades) {
            courses.filter { c ->
                val matchesPublication = isAdmin || (c.isPublished && !c.isAdminPrivate)
                val matchesGrade = selectedGradeFilter == null || c.grade == selectedGradeFilter
                val matchesStream = selectedStreamFilter == null ||
                    c.stream == AcademicStream.GENERAL ||
                    c.stream == selectedStreamFilter
                matchesPublication && matchesGrade && matchesStream
            }
        } else {
            courses.filter {
                it.isAccessibleTo(
                    studentGrade = profileGrade,
                    studentStream = profileStream,
                    isAdmin = false,
                    subscriptionPackage = subscriptionPackage,
                    isSignedIn = isSignedIn,
                )
            }
        }
    }
    val accessibleTextbooks = remember(
        textbooks,
        profileGrade,
        profileStream,
        isAdmin,
        isSignedIn,
        isFreeTier,
        canBrowseAllGrades,
        subscriptionPackage,
        selectedGradeFilter,
        selectedStreamFilter,
        searchQuery,
    ) {
        val dummyProfile = StudentProfile(
            name = "Student",
            firstName = "Student",
            grade = profileGrade,
            schoolName = "",
            joinedDate = "",
            isVerified = true,
            enrolledCoursesCount = 0,
            overallProgressPercent = 0,
            dayStreak = 0,
            isAdmin = isAdmin,
            stream = profileStream,
            paymentStatus = if (isFreeTier) PaymentStatus.NONE else PaymentStatus.APPROVED,
            subscriptionPackage = subscriptionPackage,
        )
        textbooks.filter { book ->
            val baseAccess = book.isAccessibleTo(dummyProfile, isSignedIn)
            val matchesGrade = !canBrowseAllGrades || selectedGradeFilter == null || book.grade == selectedGradeFilter
            val matchesStream = !canBrowseAllGrades || selectedStreamFilter == null ||
                book.stream == AcademicStream.GENERAL ||
                book.stream == selectedStreamFilter
            val matchesQuery = searchQuery.isBlank() ||
                book.title.contains(searchQuery, ignoreCase = true) ||
                book.subject.contains(searchQuery, ignoreCase = true) ||
                book.summary.contains(searchQuery, ignoreCase = true)
            baseAccess && matchesGrade && matchesStream && matchesQuery
        }
    }

    val subjects = remember(accessibleCourses) {
        listOf("All") + accessibleCourses
            .map { it.subject }
            .distinct()
            .sortedWith(
                compareBy<String>(
                    { subj ->
                        accessibleCourses
                            .filter { c -> c.subject.equals(subj, ignoreCase = true) }
                            .minOfOrNull { c -> if (c.curriculumOrder > 0) c.curriculumOrder else 99 } ?: 99
                    },
                    { it },
                ),
            )
    }

    val filteredCourses = remember(accessibleCourses, activeFilter, selectedSubjectFilter, searchQuery) {
        accessibleCourses.filter { course ->
            val matchesTab = when (activeFilter) {
                CourseTabFilter.COURSES -> true
                CourseTabFilter.MY_COURSES -> course.isEnrolled
                CourseTabFilter.FAVORITES -> course.isFavorite
                CourseTabFilter.DOWNLOADS -> course.isDownloaded
            }
            val matchesSubject = when {
                selectedSubjectFilter == "All" -> true
                selectedSubjectFilter.equals("Information Technology", ignoreCase = true) ->
                    course.subject.equals("Information Technology", ignoreCase = true) ||
                        course.subject.equals("ICT", ignoreCase = true)
                else -> course.subject.equals(selectedSubjectFilter, ignoreCase = true)
            }
            val matchesQuery = searchQuery.isBlank() ||
                course.title.contains(searchQuery, ignoreCase = true) ||
                course.subject.contains(searchQuery, ignoreCase = true) ||
                course.stream.label.contains(searchQuery, ignoreCase = true) ||
                course.coverTag.contains(searchQuery, ignoreCase = true) ||
                course.description.contains(searchQuery, ignoreCase = true)
            matchesTab && matchesSubject && matchesQuery
        }.sortedWith(
            compareBy<Course>(
                { if (it.curriculumOrder > 0) it.curriculumOrder else Int.MAX_VALUE },
                { it.title },
            ),
        )
    }

    val featuredMathCourseId = remember(filteredCourses) {
        filteredCourses.firstOrNull { it.subject.equals("Mathematics", ignoreCase = true) }?.id
            ?: filteredCourses.firstOrNull()?.id
    }
    val hasActiveFilter = activeFilter != CourseTabFilter.COURSES || selectedSubjectFilter != "All"

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = if (showHeader) 0.dp else 14.dp, bottom = if (showHeader) 112.dp else 28.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (showHeader) {
            item(key = "courses_header", contentType = "header") {
                SmartStudentHeader(
                    unreadCount = unreadNotifications,
                    onNotificationsClick = onNotificationsClick,
                    onSettingsClick = null,
                    onProfileClick = onProfileClick,
                )
            }
        }

        // 2. "Our Courses" Hero Row + Pill Search Bar + Grade 9–12 Pills
        item(key = "courses_search_row", contentType = "search") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = ScreenBorderMargin),
                verticalArrangement = Arrangement.spacedBy(12.dp),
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
                            .weight(1.1f)
                            .shadow(
                                1.5.dp,
                                RoundedCornerShape(SmartCardCorner),
                                ambientColor = Color.Black.copy(alpha = 0.08f),
                            ),
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp),
                        ) {
                            Text(
                                text = ext.ourCoursesTitle,
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = (-0.3).sp,
                                ),
                                color = palette.textPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = ext.ourCoursesSubtitle,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontSize = 12.5.sp,
                                    lineHeight = 17.sp,
                                    fontWeight = FontWeight.Normal,
                                ),
                                color = palette.textSecondary,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Surface(
                        shape = RoundedCornerShape(SmartCardCorner),
                        color = palette.glassMint,
                        border = BorderStroke(SmartBorderWidthBold, cardBorder),
                        modifier = Modifier
                            .size(width = 128.dp, height = 98.dp)
                            .shadow(
                                1.5.dp,
                                RoundedCornerShape(SmartCardCorner),
                                ambientColor = Color.Black.copy(alpha = 0.08f),
                            ),
                    ) {
                        CoursesHeroCapScrollArtwork(
                            modifier = Modifier.fillMaxSize().padding(4.dp),
                        )
                    }
                }

                // Bold bordered search bar
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            1.5.dp,
                            RoundedCornerShape(SmartCardCorner),
                            ambientColor = Color.Black.copy(alpha = 0.08f),
                        ),
                    shape = RoundedCornerShape(SmartCardCorner),
                    color = cardBg,
                    border = BorderStroke(SmartBorderWidthBold, cardBorder),
                ) {
                    TextField(
                        value = searchQuery,
                        onValueChange = onSearchQueryChange,
                        placeholder = {
                            Text(
                                text = ext.searchCoursesPlaceholder,
                                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp, fontWeight = FontWeight.Medium),
                                color = palette.textSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = "Search courses",
                                tint = palette.textPrimary,
                                modifier = Modifier.size(21.dp),
                            )
                        },
                        trailingIcon = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(end = 6.dp),
                            ) {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { onSearchQueryChange("") }) {
                                        Icon(
                                            imageVector = Icons.Rounded.Close,
                                            contentDescription = "Clear search",
                                            tint = palette.textSecondary,
                                        )
                                    }
                                }
                                IconButton(
                                    onClick = { isBoxGridView = !isBoxGridView },
                                    modifier = Modifier.testTag("courses_layout_toggle"),
                                ) {
                                    Icon(
                                        imageVector = if (isBoxGridView) Icons.Rounded.ViewAgenda else Icons.Rounded.GridView,
                                        contentDescription = if (isBoxGridView) "Switch to list view" else "Switch to box grid view",
                                        tint = activeBlue,
                                        modifier = Modifier.size(20.dp),
                                    )
                                }
                                IconButton(
                                    onClick = { showFilters = !showFilters },
                                    modifier = Modifier.testTag("courses_filter_toggle"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Tune,
                                        contentDescription = "Toggle course filters",
                                        tint = if (showFilters || hasActiveFilter) activeBlue else palette.textSecondary,
                                        modifier = Modifier.size(20.dp),
                                    )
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
                            .testTag("courses_search_input"),
                    )
                }

                if (isAdmin || (isSignedIn && subscriptionPackage == SubscriptionPackage.PREMIUM)) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            val gradeOptions: List<GradeLevel?> = listOf(null) + GradeLevel.entries
                            gradeOptions.forEach { grade ->
                                val selected = selectedGradeFilter == grade
                                Surface(
                                    shape = RoundedCornerShape(SmartChipCorner),
                                    color = if (selected) activeBlue else cardBg,
                                    border = BorderStroke(SmartBorderWidth, if (selected) palette.textPrimary else cardBorder),
                                    onClick = { onGradeFilterChange(grade) },
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("courses_grade_filter_${grade?.name?.lowercase() ?: "all"}"),
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = grade?.let { localizedGradeLabel(it, appLanguage) } ?: ext.allGrades,
                                            style = MaterialTheme.typography.labelMedium.copy(
                                                fontWeight = FontWeight.ExtraBold,
                                            ),
                                            color = if (selected) PureWhite else palette.textPrimary,
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                        )
                                    }
                                }
                            }
                        }

                        if (selectedGradeFilter == null || selectedGradeFilter == GradeLevel.GRADE_11 || selectedGradeFilter == GradeLevel.GRADE_12) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                val streamOptions = listOf<AcademicStream?>(
                                    null,
                                    AcademicStream.NATURAL_SCIENCE,
                                    AcademicStream.SOCIAL_SCIENCE,
                                )
                                streamOptions.forEach { st ->
                                    val selected = selectedStreamFilter == st
                                    Surface(
                                        shape = RoundedCornerShape(SmartChipCorner),
                                        color = if (selected) GreenForestDeep else if (isClassicLight) SoftCanvas else palette.glassMint,
                                        border = BorderStroke(SmartBorderWidth, if (selected) palette.textPrimary else cardBorder),
                                        onClick = { onStreamFilterChange(st) },
                                        modifier = Modifier.heightIn(min = 48.dp),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = st?.let { localizedStreamLabel(it, appLanguage) } ?: ext.allStreams,
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontWeight = FontWeight.ExtraBold,
                                                ),
                                                color = if (selected) PureWhite else palette.textPrimary,
                                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (isSignedIn && !isAdmin && paymentEnabled) {
                    Surface(
                        shape = RoundedCornerShape(SmartCardCorner),
                        color = if (isClassicLight) GlassMint else palette.glassMint,
                        border = BorderStroke(SmartBorderWidthBold, cardBorder),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.School,
                                    contentDescription = "Current plan",
                                    tint = activeBlue,
                                    modifier = Modifier.size(20.dp),
                                )
                                Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                                    Text(
                                        text = "Basic • ${localizedGradeLabel(profileGrade, appLanguage)}",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                                        color = palette.textPrimary,
                                    )
                                    Text(
                                        text = "${localizedGradeLabel(profileGrade, appLanguage)} • ${ext.ourCoursesTitle}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = palette.textSecondary,
                                    )
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(SmartButtonCorner),
                                color = GoldAccent,
                                border = BorderStroke(SmartBorderWidth, palette.textPrimary),
                                onClick = onUpgradeToPremium,
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("courses_upgrade_premium_button"),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.WorkspacePremium,
                                        contentDescription = ext.upgradePremiumShort,
                                        tint = PureWhite,
                                        modifier = Modifier.size(16.dp),
                                    )
                                    Text(
                                        text = ext.upgradePremiumShort,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                        color = PureWhite,
                                    )
                                }
                            }
                        }
                    }
                }

                // Expandable Category & Subject Filters
                AnimatedVisibility(
                    visible = showFilters || hasActiveFilter,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically(),
                ) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(SmartCardCorner),
                        color = cardBg,
                        border = BorderStroke(SmartBorderWidthBold, cardBorder),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                CourseTabFilter.entries.forEach { tab ->
                                    val selected = tab == activeFilter
                                    val tabText = when (tab) {
                                        CourseTabFilter.COURSES -> ext.allTab
                                        CourseTabFilter.MY_COURSES -> ext.myCoursesTab
                                        CourseTabFilter.FAVORITES -> ext.favoritesTab
                                        CourseTabFilter.DOWNLOADS -> ext.downloadsTab
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(SmartChipCorner),
                                        color = if (selected) activeBlue else if (isClassicLight) SoftCanvas else palette.glassMint,
                                        border = BorderStroke(SmartBorderWidth, if (selected) palette.textPrimary else cardBorder),
                                        onClick = { onFilterChange(tab) },
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("courses_filter_${tab.name.lowercase()}"),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = tabText,
                                                style = MaterialTheme.typography.labelMedium.copy(
                                                    fontWeight = FontWeight.ExtraBold,
                                                ),
                                                color = if (selected) PureWhite else palette.textPrimary,
                                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                            )
                                        }
                                    }
                                }
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                subjects.forEach { subject ->
                                    val selected = selectedSubjectFilter == subject
                                    Surface(
                                        shape = RoundedCornerShape(SmartChipCorner),
                                        color = if (selected) (if (isClassicLight) GlassMint else palette.glassMint) else if (isClassicLight) SoftCanvas else palette.card,
                                        border = BorderStroke(
                                            SmartBorderWidth,
                                            if (selected) activeBlue else cardBorder,
                                        ),
                                        onClick = { onSubjectFilterChange(subject) },
                                        modifier = Modifier.heightIn(min = 48.dp),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = if (subject == "All") ext.allSubjects else subject,
                                                style = MaterialTheme.typography.labelMedium.copy(
                                                    fontWeight = FontWeight.ExtraBold,
                                                ),
                                                color = if (selected) activeBlue else palette.textPrimary,
                                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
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

        if (filteredCourses.isEmpty()) {
            item(key = "courses_empty", contentType = "empty") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = ScreenBorderMargin),
                    shape = RoundedCornerShape(SmartCardCorner),
                    color = cardBg,
                    border = BorderStroke(SmartBorderWidthBold, cardBorder),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.SearchOff,
                            contentDescription = null,
                            tint = activeBlue,
                            modifier = Modifier.size(44.dp),
                        )
                        Text(ext.noCoursesTitle, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = palette.textPrimary)
                        SecondaryGreenButton(
                            text = ext.resetFiltersLabel,
                            onClick = {
                                onSearchQueryChange("")
                                onFilterChange(CourseTabFilter.COURSES)
                                onSubjectFilterChange("All")
                            },
                            height = 48.dp,
                        )
                    }
                }
            }
        } else {
            if (isBoxGridView) {
                items(
                    items = filteredCourses.chunked(2),
                    key = { chunk -> "course_row_" + chunk.joinToString("_") { it.id } },
                    contentType = { "course_box_row" },
                ) { rowCourses ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Max)
                            .padding(horizontal = ScreenBorderMargin),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        rowCourses.forEach { course ->
                            val isFeaturedMath = course.id == featuredMathCourseId
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .testTag("course_box_card_${course.id}"),
                            ) {
                                CourseBoxCard(
                                    course = course,
                                    activeBlue = activeBlue,
                                    cardBg = cardBg,
                                    cardBorder = cardBorder,
                                    isClassicLight = isClassicLight,
                                    onOpen = { onOpenCourse(course.id) },
                                    modifier = Modifier
                                        .fillMaxHeight()
                                        .then(
                                            if (isFeaturedMath) {
                                                Modifier.testTag("featured_math_course_card")
                                            } else {
                                                Modifier
                                            },
                                        ),
                                )
                            }
                        }
                        if (rowCourses.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            } else {
                items(
                    items = filteredCourses,
                    key = { it.id },
                    contentType = { "course_card" },
                ) { course ->
                    val openAction = remember(course.id) { { onOpenCourse(course.id) } }
                    val isFeaturedMath = course.id == featuredMathCourseId
                    if (isFeaturedMath) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = ScreenBorderMargin)
                                .testTag("course_card_${course.id}"),
                        ) {
                            CourseListCard(
                                course = course,
                                activeBlue = activeBlue,
                                cardBg = cardBg,
                                cardBorder = cardBorder,
                                isClassicLight = isClassicLight,
                                onOpen = openAction,
                                modifier = Modifier.testTag("featured_math_course_card"),
                            )
                        }
                    } else {
                        CourseListCard(
                            course = course,
                            activeBlue = activeBlue,
                            cardBg = cardBg,
                            cardBorder = cardBorder,
                            isClassicLight = isClassicLight,
                            onOpen = openAction,
                            modifier = Modifier
                                .padding(horizontal = ScreenBorderMargin)
                                .testTag("course_card_${course.id}"),
                        )
                    }
                }
            }
        }

        if (accessibleTextbooks.isNotEmpty()) {
            item(key = "courses_textbooks_header", contentType = "textbooks_header") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = ScreenBorderMargin, vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    SectionTitleRow(
                        title = ext.textbooksTitle,
                        icon = Icons.Rounded.LibraryBooks,
                        actionText = if (!isAdmin && !textbooksEnabled) "Paused" else "${accessibleTextbooks.size}",
                    )
                }
            }

            if (!isAdmin && !textbooksEnabled) {
                item(key = "courses_textbooks_admin_disabled", contentType = "textbooks_disabled") {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = ScreenBorderMargin)
                            .testTag("courses_textbooks_disabled_card"),
                        shape = RoundedCornerShape(SmartCardCorner),
                        color = palette.lockedBg,
                        border = BorderStroke(SmartBorderWidthBold, cardBorder),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PauseCircleOutline,
                                contentDescription = "Textbooks paused",
                                tint = palette.textSecondary,
                                modifier = Modifier.size(34.dp),
                            )
                            Text(
                                text = "Digital Textbooks Temporarily Unavailable",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = palette.textPrimary,
                                textAlign = TextAlign.Center,
                            )
                            Text(
                                text = "The admin has temporarily disabled MOET textbook browsing. Please check back later.",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                }
            } else if (isBoxGridView) {
                items(
                    items = accessibleTextbooks.chunked(2),
                    key = { chunk -> "textbook_row_" + chunk.joinToString("_") { it.id } },
                    contentType = { "textbook_box_row" },
                ) { rowBooks ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Max)
                            .padding(horizontal = ScreenBorderMargin),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        rowBooks.forEach { book ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight(),
                            ) {
                                TextbookBoxCard(
                                    book = book,
                                    activeBlue = activeBlue,
                                    cardBg = cardBg,
                                    cardBorder = cardBorder,
                                    isClassicLight = isClassicLight,
                                    onOpen = { activeTextbook = book },
                                    modifier = Modifier
                                        .fillMaxHeight()
                                        .testTag("textbook_box_card_${book.id}"),
                                )
                            }
                        }
                        if (rowBooks.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            } else {
                items(
                    items = accessibleTextbooks,
                    key = { "textbook_${it.id}" },
                    contentType = { "textbook_card" },
                ) { book ->
                    TextbookShelfCard(
                        book = book,
                        activeBlue = activeBlue,
                        cardBg = cardBg,
                        cardBorder = cardBorder,
                        isClassicLight = isClassicLight,
                        onOpen = { activeTextbook = book },
                        modifier = Modifier
                            .padding(horizontal = ScreenBorderMargin)
                            .testTag("textbook_card_${book.id}"),
                    )
                }
            }
        }
    }

    activeTextbook?.let { book ->
        if (isAdmin || textbooksEnabled) {
            TextbookViewerDialog(
                book = book,
                activeBlue = activeBlue,
                cardBg = cardBg,
                cardBorder = cardBorder,
                isFreeTier = isFreeTier,
                freePreviewEnabled = freePreviewEnabled,
                referralEnabled = referralEnabled,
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
private fun CourseListCard(
    course: Course,
    activeBlue: Color,
    cardBg: Color,
    cardBorder: Color,
    isClassicLight: Boolean,
    onOpen: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val chaptersCount = remember(course.lessons) {
        val units = course.lessons.map { it.unitTitle }.distinct().size
        maxOf(units, course.lessons.size).coerceAtLeast(1)
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                1.5.dp,
                RoundedCornerShape(SmartCardCorner),
                ambientColor = Color.Black.copy(alpha = 0.08f),
            ),
        shape = RoundedCornerShape(SmartCardCorner),
        color = cardBg,
        border = BorderStroke(SmartBorderWidthBold, cardBorder),
        onClick = onOpen,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SeparatedCourseCover(
                grade = course.grade,
                stream = course.stream,
                subject = course.subject,
                contentDescription = "${course.grade.label} ${course.subject} cover",
                borderColor = cardBorder,
                modifier = Modifier.size(width = 88.dp, height = 116.dp),
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Text(
                            text = course.subject,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontSize = 17.5.sp,
                                fontWeight = FontWeight.Bold,
                            ),
                            color = palette.textPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        if (course.isFavorite) {
                            Icon(
                                imageVector = Icons.Rounded.Bookmark,
                                contentDescription = "Bookmarked",
                                tint = GoldAccent,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(activeBlue),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ChevronRight,
                            contentDescription = "Open ${course.title}",
                            tint = PureWhite,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }

                // Light-blue square badge with cap icon + Grade label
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
                            text = course.grade.label,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                            ),
                            color = activeBlue,
                        )
                    }
                }

                Text(
                    text = course.description,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 14.sp,
                        lineHeight = 19.sp,
                    ),
                    color = palette.textSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                            contentDescription = null,
                            tint = activeBlue,
                            modifier = Modifier.size(13.dp),
                        )
                        Text(
                            text = "$chaptersCount Chapters",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                            color = palette.textPrimary,
                        )
                    }
                    Text(
                        text = "|",
                        style = MaterialTheme.typography.labelSmall,
                        color = palette.softBorder,
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Schedule,
                            contentDescription = null,
                            tint = palette.textSecondary,
                            modifier = Modifier.size(13.dp),
                        )
                        Text(
                            text = course.durationText,
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                            color = palette.textPrimary,
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = null,
                        tint = GoldAccent,
                        modifier = Modifier.size(15.dp),
                    )
                    Text(
                        text = "${course.rating}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                        ),
                        color = palette.textPrimary,
                    )
                    Text(
                        text = "(12K)",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                        color = palette.textSecondary,
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    LinearProgressIndicator(
                        progress = { (course.progressPercent.coerceIn(0, 100)) / 100f },
                        modifier = Modifier
                            .weight(1f)
                            .height(7.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = activeBlue,
                        trackColor = if (isClassicLight) Color(0xFFE3ECFA) else palette.glassMint,
                    )
                    Text(
                        text = "${course.progressPercent}%",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                        ),
                        color = palette.textPrimary,
                    )
                }
            }
        }
    }
}

@Composable
fun TextbookShelfCard(
    book: TextbookItem,
    activeBlue: Color,
    cardBg: Color,
    cardBorder: Color,
    isClassicLight: Boolean,
    onOpen: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(1.5.dp, RoundedCornerShape(SmartCardCorner), ambientColor = Color.Black.copy(alpha = 0.08f)),
        shape = RoundedCornerShape(SmartCardCorner),
        color = cardBg,
        border = BorderStroke(SmartBorderWidthBold, cardBorder),
        onClick = onOpen,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            val resolvedStream = remember(book.subject, book.stream) {
                if (book.subject.contains("Geo", true) || book.subject.contains("Hist", true) || book.subject.contains("Econ", true)) {
                    AcademicStream.SOCIAL_SCIENCE
                } else {
                    book.stream
                }
            }
            SeparatedCourseCover(
                grade = book.grade,
                stream = resolvedStream,
                subject = book.subject,
                contentDescription = book.title,
                borderColor = cardBorder,
                modifier = Modifier.size(width = 62.dp, height = 82.dp),
            )
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = stripMarkdownSigns(book.title),
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 15.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        lineHeight = 20.sp,
                    ),
                    color = defaultStudyUnitTitleColor(palette),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = buildString {
                        append("${book.grade.label} • ${book.subject}")
                        if (book.pageCount > 0) append(" • ${book.pageCount} pages")
                        if (book.editionLabel.isNotBlank()) append(" • ${book.editionLabel}")
                    },
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = defaultStudySubtitleColor(palette),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (book.summary.isNotBlank()) {
                    Text(
                        text = stripMarkdownSigns(book.summary),
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = GreenForestDeep,
                modifier = Modifier.heightIn(min = 40.dp),
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "Read",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = PureWhite,
                    )
                }
            }
        }
    }
}

@Composable
fun TextbookViewerDialog(
    book: TextbookItem,
    activeBlue: Color,
    cardBg: Color,
    cardBorder: Color,
    isFreeTier: Boolean = false,
    freePreviewEnabled: Boolean = true,
    referralEnabled: Boolean = true,
    onUpgradeToBasic: () -> Unit = {},
    onEnsureTextbookLoaded: (String) -> Unit = {},
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val context = LocalContext.current
    val allBooks by TextbookBookRepository.booksFlow.collectAsStateWithLifecycle()
    val slug = book.assetBookSlug.trim()
    val bundledBook = remember(slug, allBooks) {
        if (slug.isBlank()) null else allBooks[slug] ?: LocalAssetSeedLoader.loadTextbookBookBySlug(slug)
    }
    LaunchedEffect(slug) {
        if (slug.isNotBlank()) {
            onEnsureTextbookLoaded(slug)
        }
    }
    var selectedUnitNumber by remember(book.id, bundledBook?.units?.size) {
        mutableIntStateOf(bundledBook?.units?.firstOrNull()?.unitNumber ?: 1)
    }
    var readerFontSizeSp by remember { mutableFloatStateOf(16.5f) }
    var openError by remember(book.id) { mutableStateOf<String?>(null) }
    val activeUnit = bundledBook?.units?.firstOrNull { it.unitNumber == selectedUnitNumber }
    val heroTitleColor = defaultStudyUnitTitleColor(palette)
    val heroSubtitleColor = defaultStudySubtitleColor(palette)
    val formulaInk = studyFormulaInkColor(palette)
    val formulaBg = studyFormulaBgColor(palette)
    val formulaBorder = studyFormulaBorderColor(palette)
    val keyPointsAccent = studyAccentForHeading("overview", isMajor = false, palette = palette)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = if (palette.isDark) palette.canvas else PureWhite,
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.fillMaxSize()) {
                    // Clean minimal textbook top bar matching reference screenshot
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
                                onClick = onDismiss,
                                modifier = Modifier.testTag("textbook_viewer_close_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = "Back",
                                    tint = palette.textPrimary,
                                )
                            }
                            Text(
                                text = stripMarkdownSigns(book.title),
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
                                onClick = {
                                    readerFontSizeSp = when {
                                        readerFontSizeSp < 17f -> 18f
                                        readerFontSizeSp < 19.5f -> 20f
                                        readerFontSizeSp < 21.5f -> 22f
                                        else -> 16.5f
                                    }
                                },
                                modifier = Modifier.testTag("textbook_font_size_button"),
                            ) {
                                Text(
                                    text = "Aa",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = palette.accentDeep,
                                )
                            }
                        }
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .navigationBarsPadding()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 8.dp, vertical = 10.dp)
                            .padding(bottom = 72.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        // Clean Textbook Hero Card
                        Surface(
                            shape = RoundedCornerShape(SmartCardCorner),
                            color = if (palette.isDark) palette.card else PureWhite,
                            border = BorderStroke(SmartBorderWidth, palette.softBorder),
                            shadowElevation = if (palette.isDark) 0.dp else 1.dp,
                        ) {
                        Column(modifier = Modifier.fillMaxWidth()) {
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
                                modifier = Modifier.fillMaxWidth().padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                ) {
                                    val resolvedStream = remember(book.subject, book.stream) {
                                        if (book.subject.contains("Geo", true) || book.subject.contains("Hist", true) || book.subject.contains("Econ", true)) {
                                            AcademicStream.SOCIAL_SCIENCE
                                        } else {
                                            book.stream
                                        }
                                    }
                                    SeparatedCourseCover(
                                        grade = book.grade,
                                        stream = resolvedStream,
                                        subject = book.subject,
                                        contentDescription = stripMarkdownSigns(book.title),
                                        cornerRadius = 8.dp,
                                        borderColor = heroTitleColor.copy(alpha = 0.35f),
                                        modifier = Modifier.size(width = 68.dp, height = 90.dp),
                                    )
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(6.dp),
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = heroSubtitleColor.copy(alpha = if (palette.isDark) 0.20f else 0.11f),
                                        ) {
                                            Text(
                                                text = "${book.grade.label.uppercase()} • ${book.subject.uppercase()}",
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontWeight = FontWeight.ExtraBold,
                                                    letterSpacing = 0.5.sp,
                                                ),
                                                color = heroSubtitleColor,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                            )
                                        }
                                        Text(
                                            text = stripMarkdownSigns(book.title),
                                            style = MaterialTheme.typography.titleMedium.copy(
                                                fontSize = 18.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                lineHeight = 23.sp,
                                            ),
                                            color = heroTitleColor,
                                        )
                                        Text(
                                            text = "Author: ${stripMarkdownSigns(book.author)} • ${book.editionLabel}${if (book.pageCount > 0) " • ${book.pageCount} pages" else ""}",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                            color = formulaInk,
                                        )
                                    }
                                }
                                if (book.summary.isNotBlank()) {
                                    Text(
                                        text = stripMarkdownSigns(book.summary),
                                        style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 21.sp),
                                        color = palette.textSecondary,
                                    )
                                }
                                val externalTarget = if (isFreeTier) null else (book.fileUri?.takeIf { it.isNotBlank() } ?: book.downloadUrl?.takeIf { it.isNotBlank() })
                                if (externalTarget != null) {
                                    PrimaryGreenButton(
                                        text = "Open Uploaded Textbook PDF / File",
                                        leadingIcon = Icons.Rounded.OpenInNew,
                                        showTrailingArrow = false,
                                        onClick = {
                                            openError = null
                                            runCatching {
                                                val parsed = Uri.parse(externalTarget)
                                                if (parsed.scheme.equals("file", ignoreCase = true)) {
                                                    error("Local file URI requires content provider access.")
                                                }
                                                val detectedMime = if (parsed.scheme.equals("content", ignoreCase = true)) {
                                                    context.contentResolver.getType(parsed) ?: "application/pdf"
                                                } else if (externalTarget.endsWith(".pdf", ignoreCase = true)) {
                                                    "application/pdf"
                                                } else {
                                                    null
                                                }
                                                val viewIntent = Intent(Intent.ACTION_VIEW).apply {
                                                    if (detectedMime != null) {
                                                        setDataAndType(parsed, detectedMime)
                                                    } else {
                                                        data = parsed
                                                    }
                                                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                                }
                                                context.startActivity(viewIntent)
                                            }.onFailure {
                                                openError = "No external PDF viewer found on this device. Review the textbook notes below."
                                            }
                                        },
                                        modifier = Modifier.fillMaxWidth(),
                                        height = 50.dp,
                                        testTag = "textbook_open_external_button",
                                    )
                                }
                                openError?.let { errorMsg ->
                                    Text(
                                        text = errorMsg,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = CoralRed,
                                    )
                                }
                            }
                        }
                    }

                    if (bundledBook != null && bundledBook.units.isNotEmpty()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            bundledBook.units.forEach { unit ->
                                val selected = unit.unitNumber == selectedUnitNumber
                                val lockedUnit = isFreeTier && (!freePreviewEnabled || unit.unitNumber > com.example.data.AccessPolicy.FREE_UNIT_LIMIT)
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (selected) palette.accentDeep else if (lockedUnit) GoldAccent.copy(alpha = 0.12f) else cardBg,
                                    border = BorderStroke(
                                        width = if (selected) 2.dp else 1.5.dp,
                                        color = if (selected) palette.accentPrimary else if (lockedUnit) GoldAccent.copy(alpha = 0.7f) else cardBorder,
                                    ),
                                    onClick = { selectedUnitNumber = unit.unitNumber },
                                    modifier = Modifier.heightIn(min = 48.dp),
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 15.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    ) {
                                        if (lockedUnit) {
                                            Icon(
                                                imageVector = Icons.Rounded.Lock,
                                                contentDescription = "Locked",
                                                tint = GoldAccent,
                                                modifier = Modifier.size(15.dp),
                                            )
                                        } else if (selected) {
                                            Box(
                                                modifier = Modifier
                                                    .size(7.dp)
                                                    .clip(CircleShape)
                                                    .background(MintHighlight),
                                            )
                                        }
                                        Text(
                                            text = "Unit ${unit.unitNumber}",
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                            color = if (selected) PureWhite else palette.textPrimary,
                                        )
                                    }
                                }
                            }
                        }

                        if (activeUnit != null) {
                            val isActiveUnitLocked = isFreeTier && (!freePreviewEnabled || activeUnit.unitNumber > com.example.data.AccessPolicy.FREE_UNIT_LIMIT)
                            if (isActiveUnitLocked) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = GoldAccent.copy(alpha = 0.14f),
                                    border = BorderStroke(1.dp, GoldAccent),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("free_textbook_locked_card"),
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
                                            contentDescription = "Unit locked",
                                            tint = GoldAccent,
                                            modifier = Modifier.size(40.dp),
                                        )
                                        Text(
                                            text = if (!freePreviewEnabled) {
                                                "Textbook Locked (Preview Paused)"
                                            } else {
                                                "Unit ${activeUnit.unitNumber} Locked (Free Tier)"
                                            },
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                            color = palette.textPrimary,
                                            textAlign = TextAlign.Center,
                                        )
                                        Text(
                                            text = run {
                                                val referralHint = if (referralEnabled) " or invite 25 approved & paid friends" else ""
                                                if (!freePreviewEnabled) {
                                                    "The admin paused free textbook previews. Pay 300 Birr$referralHint to unlock all units!"
                                                } else {
                                                    "Free accounts include Unit 1 of each textbook. Pay 300 Birr$referralHint to unlock all units!"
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
                                            modifier = Modifier.fillMaxWidth(),
                                            height = 48.dp,
                                            testTag = "free_textbook_unlock_button",
                                        )
                                    }
                                }
                            } else {
                            val unitDisplayTitle = remember(activeUnit.unitNumber, activeUnit.fullText) {
                                extractCleanUnitDisplayTitle(
                                    rawText = activeUnit.fullText,
                                    fallback = "Unit ${activeUnit.unitNumber}",
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (palette.isDark) palette.card else PureWhite,
                                border = BorderStroke(1.dp, if (palette.isDark) heroTitleColor.copy(alpha = 0.42f) else cardBorder),
                                shadowElevation = if (palette.isDark) 0.dp else 2.dp,
                            ) {
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(4.dp)
                                            .background(
                                                Brush.horizontalGradient(
                                                    listOf(
                                                        heroTitleColor,
                                                        heroSubtitleColor,
                                                        formulaInk,
                                                    ),
                                                ),
                                            ),
                                    )
                                    Column(
                                        modifier = Modifier.fillMaxWidth().padding(18.dp),
                                        verticalArrangement = Arrangement.spacedBy(14.dp),
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically,
                                        ) {
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = heroTitleColor.copy(alpha = if (palette.isDark) 0.20f else 0.10f),
                                            ) {
                                                Text(
                                                    text = "UNIT ${activeUnit.unitNumber} OF ${bundledBook.units.size}",
                                                    style = MaterialTheme.typography.labelSmall.copy(
                                                        fontWeight = FontWeight.ExtraBold,
                                                        letterSpacing = 0.6.sp,
                                                    ),
                                                    color = heroTitleColor,
                                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                                )
                                            }
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = formulaBg,
                                                border = BorderStroke(1.dp, formulaBorder),
                                            ) {
                                                Text(
                                                    text = "Pages ${activeUnit.pageStart}–${activeUnit.pageEnd}",
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                    color = formulaInk,
                                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                                                )
                                            }
                                        }
                                        Text(
                                            text = unitDisplayTitle,
                                            style = MaterialTheme.typography.headlineSmall.copy(
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                lineHeight = 26.sp,
                                            ),
                                            color = heroTitleColor,
                                        )

                                        if (activeUnit.keyPoints.isNotEmpty()) {
                                            Surface(
                                                shape = RoundedCornerShape(10.dp),
                                                color = keyPointsAccent.containerColor,
                                                border = BorderStroke(1.dp, keyPointsAccent.borderColor),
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
                                                            imageVector = Icons.Rounded.TaskAlt,
                                                            contentDescription = null,
                                                            tint = keyPointsAccent.titleColor,
                                                            modifier = Modifier.size(18.dp),
                                                        )
                                                        Text(
                                                            text = "Key Unit Highlights",
                                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                                            color = keyPointsAccent.titleColor,
                                                        )
                                                    }
                                                    activeUnit.keyPoints.take(6).forEach { point ->
                                                        Row(
                                                            modifier = Modifier.fillMaxWidth(),
                                                            verticalAlignment = Alignment.Top,
                                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                        ) {
                                                            Icon(
                                                                imageVector = Icons.Rounded.CheckCircle,
                                                                contentDescription = null,
                                                                tint = keyPointsAccent.barColor,
                                                                modifier = Modifier.padding(top = 3.dp).size(15.dp),
                                                            )
                                                            Text(
                                                                text = buildStyledStudyAnnotatedString(
                                                                    raw = point,
                                                                    palette = palette,
                                                                    boldColor = keyPointsAccent.titleColor,
                                                                    bodyColor = palette.textPrimary,
                                                                    autoBoldLeadColon = true,
                                                                ),
                                                                style = MaterialTheme.typography.bodyMedium.copy(
                                                                    fontSize = (readerFontSizeSp - 1f).coerceAtLeast(14.5f).sp,
                                                                    lineHeight = (readerFontSizeSp + 6f).sp,
                                                                ),
                                                                modifier = Modifier.weight(1f),
                                                            )
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        if (activeUnit.formulas.isNotEmpty()) {
                                            Surface(
                                                shape = RoundedCornerShape(10.dp),
                                                color = formulaBg,
                                                border = BorderStroke(1.dp, formulaBorder),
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
                                                            imageVector = Icons.Rounded.Functions,
                                                            contentDescription = null,
                                                            tint = formulaInk,
                                                            modifier = Modifier.size(18.dp),
                                                        )
                                                        Text(
                                                            text = "Key Formulas & Expressions",
                                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                                            color = formulaInk,
                                                        )
                                                    }
                                                    activeUnit.formulas.take(8).forEach { formula ->
                                                        Surface(
                                                            shape = RoundedCornerShape(7.dp),
                                                            color = if (palette.isDark) Color(0xFF0F172A).copy(alpha = 0.72f) else PureWhite,
                                                            border = BorderStroke(1.dp, formulaBorder),
                                                        ) {
                                                            Text(
                                                                text = stripMarkdownSigns(formula),
                                                                style = MaterialTheme.typography.bodyMedium.copy(
                                                                    fontWeight = FontWeight.Bold,
                                                                    fontSize = (readerFontSizeSp - 1f).coerceAtLeast(14.5f).sp,
                                                                ),
                                                                color = formulaInk,
                                                                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                                                            )
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        HorizontalDivider(
                                            thickness = 1.dp,
                                            color = palette.softBorder.copy(alpha = 0.7f),
                                        )

                                        RichStudyContentColumn(
                                            rawText = activeUnit.fullText,
                                            palette = palette,
                                            fontSizeSp = readerFontSizeSp,
                                            skipLeadingUnitTitle = true,
                                        )
                                    }
                                }
                            }
                            }
                        }
                    } else if (slug.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = cardBg,
                            border = BorderStroke(1.dp, cardBorder),
                        ) {
                            Text(
                                text = "Chapters for this textbook are not available offline yet.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = palette.textSecondary,
                                modifier = Modifier.fillMaxWidth().padding(16.dp),
                            )
                        }
                    }
                }
                }
                if (bundledBook != null && bundledBook.units.isNotEmpty()) {
                    val unitIdx = bundledBook.units.indexOfFirst { it.unitNumber == selectedUnitNumber }.coerceAtLeast(0)
                    val totalUnits = bundledBook.units.size
                    val nextUnit = bundledBook.units.getOrNull((unitIdx + 1) % totalUnits)
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = Color(0xD93B2A1A),
                        shadowElevation = 1.5.dp,
                        onClick = {
                            if (nextUnit != null) selectedUnitNumber = nextUnit.unitNumber
                        },
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .navigationBarsPadding()
                            .padding(start = 12.dp, bottom = 12.dp)
                            .heightIn(min = 44.dp),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = "Unit ${unitIdx + 1} / $totalUnits • ${activeUnit?.let { "Ch. ${it.unitNumber}" } ?: ""}",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = PureWhite,
                                ),
                            )
                            Text(
                                text = "|",
                                color = PureWhite.copy(alpha = 0.45f),
                                style = MaterialTheme.typography.labelMedium,
                            )
                            Text(
                                text = "Next unit ›",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PureWhite,
                                ),
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun formatTextbookBodyParagraphs(raw: String): List<String> {
    return stripMarkdownSigns(raw)
        .split(Regex("\n{2,}"))
        .map { it.trim() }
        .filter { it.isNotBlank() }
}

@Composable
private fun CourseBoxCard(
    course: Course,
    activeBlue: Color,
    cardBg: Color,
    cardBorder: Color,
    isClassicLight: Boolean,
    onOpen: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val ext = LocalExtendedStrings.current
    val appLanguage = LocalAppLanguage.current
    val chaptersCount = remember(course.lessons) {
        val units = course.lessons.map { it.unitTitle }.distinct().size
        maxOf(units, course.lessons.size).coerceAtLeast(1)
    }
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                1.5.dp,
                RoundedCornerShape(SmartCardCorner),
                ambientColor = Color.Black.copy(alpha = 0.08f),
            ),
        shape = RoundedCornerShape(SmartCardCorner),
        color = cardBg,
        border = BorderStroke(SmartBorderWidthBold, cardBorder),
        onClick = onOpen,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(11.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (isClassicLight) SoftCanvas else palette.glassMint)
                    .border(1.dp, cardBorder.copy(alpha = 0.65f), RoundedCornerShape(8.dp)),
            ) {
                SeparatedCourseCover(
                    grade = course.grade,
                    stream = course.stream,
                    subject = course.subject,
                    contentDescription = "${course.grade.label} ${course.subject} cover",
                    borderColor = Color.Transparent,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(186.dp),
                )
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = activeBlue,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(7.dp),
                ) {
                    Text(
                        text = "G${course.grade.number}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                        ),
                        color = PureWhite,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                    )
                }
                if (course.isFavorite) {
                    Surface(
                        shape = CircleShape,
                        color = Color.Black.copy(alpha = 0.62f),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(7.dp)
                            .size(26.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Bookmark,
                                contentDescription = "Bookmarked course",
                                tint = GoldAccent,
                                modifier = Modifier.size(14.dp),
                            )
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = course.subject,
                    style = MaterialTheme.typography.titleSmall.copy(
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
                        shape = RoundedCornerShape(5.dp),
                        color = if (isClassicLight) GlassMint else palette.glassMint,
                        border = BorderStroke(1.dp, cardBorder),
                    ) {
                        Text(
                            text = course.stream.shortLabel,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp,
                            ),
                            color = activeBlue,
                            maxLines = 1,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = GoldAccent,
                            modifier = Modifier.size(13.dp),
                        )
                        Text(
                            text = "${course.rating}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                            ),
                            color = palette.textPrimary,
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                        contentDescription = null,
                        tint = activeBlue,
                        modifier = Modifier.size(12.dp),
                    )
                    Text(
                        text = "$chaptersCount Ch • ${course.durationText}",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.5.sp),
                        color = palette.textSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    LinearProgressIndicator(
                        progress = { (course.progressPercent.coerceIn(0, 100)) / 100f },
                        modifier = Modifier
                            .weight(1f)
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = activeBlue,
                        trackColor = if (isClassicLight) Color(0xFFE3ECFA) else palette.glassMint,
                    )
                    Text(
                        text = "${course.progressPercent}%",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.5.sp,
                            fontWeight = FontWeight.Bold,
                        ),
                        color = palette.textPrimary,
                    )
                }

                Surface(
                    shape = RoundedCornerShape(SmartButtonCorner),
                    color = activeBlue,
                    border = BorderStroke(SmartBorderWidth, palette.textPrimary.copy(alpha = 0.35f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 44.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 8.dp, horizontal = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        Text(
                            text = ext.openCourseLabel,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 12.5.sp,
                            ),
                            color = PureWhite,
                            maxLines = 1,
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Rounded.ChevronRight,
                            contentDescription = "${ext.openCourseLabel} ${course.subject}",
                            tint = PureWhite,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TextbookBoxCard(
    book: TextbookItem,
    activeBlue: Color,
    cardBg: Color,
    cardBorder: Color,
    isClassicLight: Boolean,
    onOpen: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val resolvedStream = remember(book.subject, book.stream) {
        if (book.subject.contains("Geo", true) || book.subject.contains("Hist", true) || book.subject.contains("Econ", true)) {
            AcademicStream.SOCIAL_SCIENCE
        } else {
            book.stream
        }
    }
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                1.5.dp,
                RoundedCornerShape(SmartCardCorner),
                ambientColor = Color.Black.copy(alpha = 0.08f),
            ),
        shape = RoundedCornerShape(SmartCardCorner),
        color = cardBg,
        border = BorderStroke(SmartBorderWidthBold, cardBorder),
        onClick = onOpen,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(11.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (isClassicLight) SoftCanvas else palette.glassMint)
                    .border(1.dp, cardBorder.copy(alpha = 0.65f), RoundedCornerShape(8.dp)),
            ) {
                SeparatedCourseCover(
                    grade = book.grade,
                    stream = resolvedStream,
                    subject = book.subject,
                    contentDescription = book.title,
                    borderColor = Color.Transparent,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(186.dp),
                )
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = activeBlue,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(7.dp),
                ) {
                    Text(
                        text = "G${book.grade.number}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                        ),
                        color = PureWhite,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                    )
                }
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = GreenForestDeep.copy(alpha = 0.92f),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(7.dp),
                ) {
                    Text(
                        text = "BOOK",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                        ),
                        color = PureWhite,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = stripMarkdownSigns(book.title),
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 14.5.sp,
                        lineHeight = 19.sp,
                        fontWeight = FontWeight.ExtraBold,
                    ),
                    color = defaultStudyUnitTitleColor(palette),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Surface(
                        shape = RoundedCornerShape(5.dp),
                        color = defaultStudySubtitleColor(palette).copy(alpha = if (palette.isDark) 0.18f else 0.11f),
                        border = BorderStroke(1.dp, defaultStudySubtitleColor(palette).copy(alpha = 0.35f)),
                    ) {
                        Text(
                            text = book.subject,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                            ),
                            color = defaultStudySubtitleColor(palette),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        )
                    }
                    if (book.pageCount > 0) {
                        Text(
                            text = "${book.pageCount}p",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.SemiBold,
                            ),
                            color = palette.textSecondary,
                        )
                    }
                }

                Text(
                    text = book.editionLabel.ifBlank { "New Curriculum" },
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.5.sp),
                    color = palette.textSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                Spacer(modifier = Modifier.weight(1f))

                Surface(
                    shape = RoundedCornerShape(7.dp),
                    color = GreenForestDeep,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 38.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 8.dp, horizontal = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                            contentDescription = "Read ${book.title}",
                            tint = PureWhite,
                            modifier = Modifier.size(15.dp),
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = "Read Textbook",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                            ),
                            color = PureWhite,
                        )
                    }
                }
            }
        }
    }
}

