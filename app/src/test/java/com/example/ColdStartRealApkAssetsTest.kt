package com.example

import android.content.Context
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import com.example.ai.InMemoryAiIndexStore
import com.example.data.InMemoryCourseStorage
import com.example.data.LocalAssetSeedLoader
import com.example.data.TextbookBookData
import com.example.data.TextbookBookRepository
import com.example.data.TextbookUnitData
import com.example.model.AcademicStream
import com.example.model.GradeLevel
import com.example.model.TextbookItem
import com.example.ui.SmartStudentViewModel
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
import java.io.File

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ColdStartRealApkAssetsTest {

    private val composeRule = createAndroidComposeRule<MainActivity>()

    @get:Rule
    val ruleChain: RuleChain = RuleChain.outerRule(
        object : TestWatcher() {
            override fun starting(description: Description) {
                val context = ApplicationProvider.getApplicationContext<Context>()
                context.getSharedPreferences("smart_student_local_store", Context.MODE_PRIVATE).edit().clear().commit()
                context.getSharedPreferences("smart_student_course_store", Context.MODE_PRIVATE).edit().clear().commit()
                File(context.filesDir, "smart_student_store").deleteRecursively()
                context.deleteDatabase("smart_student_ai_index.db")
            }
        },
    ).around(composeRule)

    @Test
    fun realColdStartLoadsAllBundledAssetsAndRendersWithoutError() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        LocalAssetSeedLoader.init(context)

        val courses = LocalAssetSeedLoader.loadCourses(context)
        val exams = LocalAssetSeedLoader.loadExams(context)
        val textbooks = LocalAssetSeedLoader.loadTextbooks(context)
        val books = LocalAssetSeedLoader.loadTextbookBooks(context)
        val gk = LocalAssetSeedLoader.loadGeneralKnowledge(context)
        val eng = LocalAssetSeedLoader.loadEnglishLessons(context)
        val meta = LocalAssetSeedLoader.loadCatalogMeta(context)

        assertEquals(50, courses.size)
        assertEquals(288, exams.size)
        assertEquals(44, textbooks.size)
        assertEquals(44, books.size)
        assertEquals(349, books.sumOf { it.units.size })
        assertTrue(books.all { it.totalWords > 1_500 })
        assertTrue(books.count { it.totalWords > 10_000 } >= 15)
        assertTrue(gk.isNotEmpty())
        assertTrue(eng.isNotEmpty())
        assertTrue(meta.achievements.isNotEmpty())

        composeRule.waitForIdle()
        composeRule.waitUntil(timeoutMillis = 25_000) {
            composeRule.onAllNodesWithTag("hydrating_progress").fetchSemanticsNodes().isEmpty()
        }
        composeRule.waitForIdle()

        assertTrue(composeRule.onAllNodesWithTag("home_ask_ai_button").fetchSemanticsNodes().isNotEmpty())
        composeRule.onNodeWithTag("bottom_nav_courses").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("bottom_nav_exam").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("bottom_nav_profile").performClick()
        composeRule.waitForIdle()
    }

    @Test
    fun upgradeFromV31CacheRefreshesTextbooksAndCoursesToV32Assets() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        LocalAssetSeedLoader.init(context)

        val legacyTb = TextbookItem(
            id = "tb_chemistry_g11",
            title = "Chemistry Grade 11 (Old)",
            subject = "Chemistry",
            grade = GradeLevel.GRADE_11,
            stream = AcademicStream.NATURAL_SCIENCE,
            assetBookSlug = "chemistry_g11",
            updatedAtMillis = 1700000000000L,
        )
        val legacyBook = TextbookBookData(
            slug = "chemistry_g11",
            title = "Chemistry Grade 11 (Old)",
            subject = "Chemistry",
            grade = "Grade 11",
            totalPages = 10,
            totalWords = 50,
            units = listOf(TextbookUnitData(1, 1, 10, 50, "Old synthetic text", emptyList(), emptyList())),
        )
        val storage = InMemoryCourseStorage(
            seedCourses = emptyList(),
            seedTextbooks = listOf(legacyTb),
            seedExams = emptyList(),
            seedTextbookBooks = listOf(legacyBook),
        )
        val vm = SmartStudentViewModel(deferInitialHydration = true)
        vm.attachAiInfrastructure(
            courseStorage = storage,
            indexStore = InMemoryAiIndexStore(),
            initialOfflineMode = true,
        )

        val upgradedState = vm.uiState.value
        assertEquals(50, upgradedState.courses.size)
        assertEquals(44, upgradedState.textbooks.size)
        val upgradedChem = upgradedState.textbooks.first { it.id == "tb_chemistry_g11" }
        assertTrue(upgradedChem.updatedAtMillis > 1700000000000L)
        val upgradedBook = TextbookBookRepository.getBook("chemistry_g11")
        assertTrue((upgradedBook?.totalWords ?: 0) > 10_000)
        assertEquals(6, upgradedBook?.units?.size)
    }
}
