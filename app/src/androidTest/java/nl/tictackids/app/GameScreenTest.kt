package nl.tictackids.app

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import nl.tictackids.app.ui.screens.HomeScreen
import nl.tictackids.app.ui.theme.TicTacKidsTheme
import org.junit.Rule
import org.junit.Test

class GameScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun homeScreen_showsBothModeButtons() {
        composeRule.setContent {
            TicTacKidsTheme {
                HomeScreen(onModeSelected = {})
            }
        }
        composeRule.onNodeWithText("⭐  1 Player").assertIsDisplayed()
        composeRule.onNodeWithText("👥  2 Players").assertIsDisplayed()
    }

    @Test
    fun homeScreen_singlePlayerButton_callsCallback() {
        var selectedMode = ""
        composeRule.setContent {
            TicTacKidsTheme {
                HomeScreen(onModeSelected = { selectedMode = it })
            }
        }
        composeRule.onNodeWithText("⭐  1 Player").performClick()
        assert(selectedMode == "single")
    }

    @Test
    fun homeScreen_multiPlayerButton_callsCallback() {
        var selectedMode = ""
        composeRule.setContent {
            TicTacKidsTheme {
                HomeScreen(onModeSelected = { selectedMode = it })
            }
        }
        composeRule.onNodeWithText("👥  2 Players").performClick()
        assert(selectedMode == "multi")
    }
}
