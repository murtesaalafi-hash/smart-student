package com.example

import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import com.example.data.SharedPreferencesCourseStorage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.RuleChain
import org.junit.rules.TestWatcher
import org.junit.runner.Description
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class MainActivityDebugWalkthroughTest {

    private val composeRule = createAndroidComposeRule<MainActivity>()

    @get:Rule
    val ruleChain: RuleChain = RuleChain.outerRule(
        object : TestWatcher() {
            override fun starting(description: Description) {
                val context = ApplicationProvider.getApplicationContext<android.content.Context>()
                SeedTestFixtureLoader.populateStorage(SharedPreferencesCourseStorage(context))
            }
        },
    ).around(composeRule)

    private val verticalLazyListMatcher: SemanticsMatcher =
        hasScrollToNodeAction() and SemanticsMatcher.keyIsDefined(SemanticsProperties.VerticalScrollAxisRange)

    private fun clickNodeInLazyList(tag: String) {
        val listNodes = composeRule.onAllNodes(verticalLazyListMatcher)
        if (composeRule.onAllNodesWithTag(tag).fetchSemanticsNodes().isEmpty() &&
            listNodes.fetchSemanticsNodes().isNotEmpty()
        ) {
            listNodes.onFirst().performScrollToNode(hasTestTag(tag))
            composeRule.waitForIdle()
        }
        if (composeRule.onAllNodesWithTag(tag).fetchSemanticsNodes().isNotEmpty() &&
            listNodes.fetchSemanticsNodes().isNotEmpty()
        ) {
            val listBounds = listNodes.onFirst().fetchSemanticsNode().boundsInRoot
            val hasBottomNavOverlay = listBounds.height > 260f && listBounds.bottom >= 400f
            val bottomSafeLimit = if (hasBottomNavOverlay) {
                listBounds.bottom - (listBounds.height * 0.28f)
            } else {
                listBounds.bottom - 6f
            }
            val topSafeLimit = listBounds.top + 4f
            val maxStep = (listBounds.height * 0.75f).coerceAtLeast(24f)
            val minStep = (listBounds.height * 0.20f).coerceAtMost(maxStep).coerceAtLeast(12f)
            var previousTop = Float.NaN
            var steps = 0
            while (steps < 25) {
                val nodes = composeRule.onAllNodesWithTag(tag).fetchSemanticsNodes()
                if (nodes.isEmpty()) break
                val nodeBounds = nodes.first().boundsInRoot
                if (nodeBounds.bottom <= bottomSafeLimit && nodeBounds.top >= topSafeLimit) break
                if (!previousTop.isNaN() && kotlin.math.abs(nodeBounds.top - previousTop) < 1f) break
                previousTop = nodeBounds.top
                val deltaY = if (nodeBounds.bottom > bottomSafeLimit) {
                    (nodeBounds.bottom - (listBounds.top + listBounds.height * 0.50f))
                        .coerceIn(minStep, maxStep)
                } else {
                    -(topSafeLimit - nodeBounds.top + listBounds.height * 0.20f)
                        .coerceIn(minStep, maxStep)
                }
                listNodes.onFirst().performSemanticsAction(SemanticsActions.ScrollBy) { action ->
                    action.invoke(0f, deltaY)
                }
                composeRule.waitForIdle()
                steps++
            }
        }
        if (composeRule.onAllNodesWithTag(tag).fetchSemanticsNodes().isEmpty() &&
            listNodes.fetchSemanticsNodes().isNotEmpty()
        ) {
            listNodes.onFirst().performScrollToNode(hasTestTag(tag))
            composeRule.waitForIdle()
        }
        composeRule.onNodeWithTag(tag).performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun catalogDataHasUniqueIdsAndValidIndices() {
        val courses = SeedTestFixtureLoader.fullCourses
        val courseIds = courses.map { it.id }
        assertEquals("Duplicate course IDs found", courseIds.size, courseIds.distinct().size)

        courses.forEach { course ->
            val lessonIds = course.lessons.map { it.id }
            assertEquals("Duplicate lesson IDs in ${course.id}", lessonIds.size, lessonIds.distinct().size)
            val noteIds = course.notes.map { it.id }
            assertEquals("Duplicate note IDs in ${course.id}", noteIds.size, noteIds.distinct().size)
            val fcIds = course.flashcards.map { it.id }
            assertEquals("Duplicate flashcard IDs in ${course.id}", fcIds.size, fcIds.distinct().size)
        }

        val exams = SeedTestFixtureLoader.fullExams
        val examIds = exams.map { it.id }
        assertEquals("Duplicate exam IDs found", examIds.size, examIds.distinct().size)

        exams.forEach { exam ->
            val qIds = exam.questions.map { it.id }
            val duplicates = qIds.groupingBy { it }.eachCount().filterValues { it > 1 }.keys
            assertTrue("Duplicate question IDs in exam ${exam.id}: $duplicates", duplicates.isEmpty())
            exam.questions.forEach { q ->
                assertTrue(
                    "Invalid options size in ${exam.id}/${q.id}",
                    q.options.size >= 2 && q.correctOptionIndex in q.options.indices,
                )
            }
        }
    }

    @Test
    fun mainActivityFullFlowAndAllTabsRenderWithoutCrash() {
        composeRule.waitForIdle()
        composeRule.waitUntil(timeoutMillis = 15_000) {
            composeRule.onAllNodesWithTag("hydrating_progress").fetchSemanticsNodes().isEmpty()
        }
        composeRule.waitForIdle()

        // Step 1: App launches directly onto HomeScreen (no Welcome page) with dynamic guest Sign In CTA
        assertTrue(composeRule.onAllNodesWithTag("welcome_language_continue_button").fetchSemanticsNodes().isEmpty())
        composeRule.onNodeWithTag("home_sign_in_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("auth_back_button").performClick()
        composeRule.waitForIdle()

        // Verify Bottom Navigation has strictly 4 tabs (Home, Courses, Exam, Profile — no AI or Results in bottom nav)
        assertEquals(
            listOf(
                com.example.model.MainTab.HOME,
                com.example.model.MainTab.COURSES,
                com.example.model.MainTab.EXAM,
                com.example.model.MainTab.AI,
                com.example.model.MainTab.RESULTS,
                com.example.model.MainTab.PROFILE,
            ),
            com.example.model.MainTab.entries.toList(),
        )
        assertTrue(composeRule.onAllNodesWithTag("bottom_nav_ai").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("bottom_nav_results").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("bottom_nav_home").fetchSemanticsNodes().isNotEmpty())
        assertTrue(composeRule.onAllNodesWithTag("bottom_nav_courses").fetchSemanticsNodes().isNotEmpty())
        assertTrue(composeRule.onAllNodesWithTag("bottom_nav_exam").fetchSemanticsNodes().isNotEmpty())
        assertTrue(composeRule.onAllNodesWithTag("bottom_nav_profile").fetchSemanticsNodes().isNotEmpty())
        // Verify Academic Overview, Quick Access, Learning Progress graph, and Daily Goal are removed from HomeScreen
        assertTrue(composeRule.onAllNodesWithText("Academic Overview").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithText("Your Learning Progress").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithText("Daily Learning Goal").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("quick_access_my_courses").fetchSemanticsNodes().isEmpty())

        // Step 2: Home Tab -> Ask AI button -> Basirah AI rapid messages + offline + new chat
        composeRule.onNodeWithTag("home_ask_ai_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("ai_chat_input").performTextInput("Hello!")
        composeRule.onNodeWithTag("ai_send_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("ai_chat_input").performTextInput("What is 25 x 16?")
        composeRule.onNodeWithTag("ai_send_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("ai_offline_toggle").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("ai_new_chat_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("ai_back_button").performClick()
        composeRule.waitForIdle()

        // Step 3: Courses flow -> verify grade filter hidden -> tapping course while signed out prompts AuthScreen
        composeRule.onNodeWithTag("bottom_nav_courses").performClick()
        composeRule.waitForIdle()
        assertTrue(composeRule.onAllNodesWithTag("courses_grade_filter_12").fetchSemanticsNodes().isEmpty())
        clickNodeInLazyList("featured_math_course_card")
        composeRule.onNodeWithTag("auth_back_button").performClick()
        composeRule.waitForIdle()

        // Step 4: Exam flow -> verify separated section tabs and 1995-2017 year bar above exams -> overview modal -> practice mode -> tapping start while signed out prompts AuthScreen
        composeRule.onNodeWithTag("bottom_nav_exam").performClick()
        composeRule.waitForIdle()
        assertTrue(composeRule.onAllNodesWithTag("exam_grade_12").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_hero_start_button").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("grade12_model_entrance_banner").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_semester_semester_1").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_type_model").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_type_entrance").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_section_tabs").fetchSemanticsNodes().isNotEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_section_tab_entrance").fetchSemanticsNodes().isNotEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_year_bar").fetchSemanticsNodes().isNotEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_year_all").fetchSemanticsNodes().isNotEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_subject_all").fetchSemanticsNodes().isEmpty())
        composeRule.onAllNodes(verticalLazyListMatcher).onFirst().performScrollToNode(hasTestTag("exam_category_entrance"))
        composeRule.waitForIdle()
        assertTrue(composeRule.onAllNodesWithTag("exam_category_entrance").fetchSemanticsNodes().isNotEmpty())
        clickNodeInLazyList("exam_start_exam_g12_ent_phys")
        composeRule.onNodeWithTag("exam_mode_practice").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("exam_overview_start_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("auth_back_button").performClick()
        composeRule.waitForIdle()

        // Step 5: Results Sub-page via Home -> Analytics -> Study Planner -> Results -> Back
        composeRule.onNodeWithTag("bottom_nav_home").performClick()
        composeRule.waitForIdle()
        clickNodeInLazyList("quick_access_my_results")
        listOf("analytics", "study_planner", "results").forEach { sec ->
            composeRule.onNodeWithTag("results_tab_$sec").performClick()
            composeRule.waitForIdle()
        }
        composeRule.onNodeWithTag("results_back_button").performClick()
        composeRule.waitForIdle()

        // Step 6: Profile Tab -> verify inline theme/lang/admin/achievements controls are gone and cycle via SettingsDialog
        composeRule.onNodeWithTag("bottom_nav_profile").performClick()
        composeRule.waitForIdle()
        assertTrue(composeRule.onAllNodesWithTag("profile_mode_dark").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("profile_lang_ar").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("profile_unlock_admin_button").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("profile_achievements_card").fetchSemanticsNodes().isEmpty())
        composeRule.onNodeWithTag("header_settings_button").performClick()
        composeRule.waitForIdle()
        assertTrue(composeRule.onAllNodesWithTag("settings_open_achievements_button").fetchSemanticsNodes().isNotEmpty())
        listOf("dark", "green", "red", "light").forEach { mode ->
            composeRule.onNodeWithTag("settings_mode_$mode").performClick()
            composeRule.waitForIdle()
        }
        composeRule.onNodeWithTag("settings_lang_ar").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("settings_lang_en").performClick()
        composeRule.waitForIdle()
    }
}
