package id.my.osa.wisataku.presentation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import id.my.osa.wisataku.MainActivity
import org.junit.Rule
import org.junit.Test

class E2ETest {

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun listScreen_displaysDestinations() {
        composeRule.waitForIdle()
        composeRule.onAllNodesWithText("Pantai Kuta").onFirst().assertIsDisplayed()
    }

    @Test
    fun clickDestination_navigatesToDetail() {
        composeRule.waitForIdle()
        composeRule.onAllNodesWithText("Pantai Kuta").onFirst().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Deskripsi").assertIsDisplayed()
    }

    @Test
    fun detailScreen_showsCorrectInfo() {
        composeRule.waitForIdle()
        composeRule.onAllNodesWithText("Pantai Kuta").onFirst().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Bali").assertIsDisplayed()
        composeRule.onNodeWithText("Pantai").assertIsDisplayed()
    }

    @Test
    fun detailScreen_backButtonWorks() {
        composeRule.waitForIdle()
        composeRule.onAllNodesWithText("Pantai Kuta").onFirst().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithContentDescription("Back").performClick()
        composeRule.waitForIdle()
        composeRule.onAllNodesWithText("Pantai Kuta").onFirst().assertIsDisplayed()
    }

    @Test
    fun searchFiltersResults() {
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Cari destinasi wisata...").performTextInput("Bromo")
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Gunung Bromo").assertIsDisplayed()
    }

    @Test
    fun searchEmptyShowsAll() {
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Cari destinasi wisata...").performTextInput("Bromo")
        composeRule.waitForIdle()
        composeRule.onNodeWithContentDescription("Clear search").performClick()
        composeRule.waitForIdle()
        composeRule.onAllNodesWithText("Pantai Kuta").onFirst().assertIsDisplayed()
    }

    @Test
    fun favoriteTab_showsEmptyState() {
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Favorit").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Belum ada destinasi favorit").assertIsDisplayed()
    }

    @Test
    fun addAndRemoveFavorite() {
        composeRule.waitForIdle()
        composeRule.onAllNodesWithContentDescription("Add to favorite").onFirst().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Favorit").performClick()
        composeRule.waitForIdle()
        composeRule.onAllNodesWithText("Pantai Kuta").onFirst().assertIsDisplayed()
        composeRule.onAllNodesWithContentDescription("Remove from favorite").onFirst().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Belum ada destinasi favorit").assertIsDisplayed()
    }

    @Test
    fun aboutScreen_showsProfileInfo() {
        composeRule.waitForIdle()
        composeRule.onNodeWithContentDescription("about_page").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("OKI SULTON 'ALIMI").assertIsDisplayed()
        composeRule.onNodeWithText("os.alimie@gmail.com").assertIsDisplayed()
    }
}
