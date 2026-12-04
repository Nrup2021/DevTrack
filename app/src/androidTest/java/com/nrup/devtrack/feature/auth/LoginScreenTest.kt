package com.nrup.devtrack.feature.auth.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.nrup.devtrack.core.designsystem.theme.DevTrackTheme
import org.junit.Rule
import org.junit.Test

/**
 * Jetpack Compose UI tests for [LoginScreen].
 */
class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loginScreen_displaysFieldsAndButton() {
        composeTestRule.setContent {
            DevTrackTheme {
                LoginScreen(onLoginSuccess = {})
            }
        }

        composeTestRule.onNodeWithText("Welcome to DevTrack").assertIsDisplayed()
        composeTestRule.onNodeWithText("Email Address").assertIsDisplayed()
        composeTestRule.onNodeWithText("Password").assertIsDisplayed()
        composeTestRule.onNodeWithText("Sign In").assertIsDisplayed()
    }

    @Test
    fun loginScreen_enteringCredentialsAndClickingSignIn_triggersFlow() {
        var successClicked = false
        composeTestRule.setContent {
            DevTrackTheme {
                LoginScreen(onLoginSuccess = { successClicked = true })
            }
        }

        composeTestRule.onNodeWithText("Email Address").performTextInput("dev@example.com")
        composeTestRule.onNodeWithText("Password").performTextInput("password123")
        composeTestRule.onNodeWithText("Sign In").performClick()
    }
}
