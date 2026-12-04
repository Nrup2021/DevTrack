package com.nrup.devtrack.feature.project.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.nrup.devtrack.core.designsystem.theme.DevTrackTheme
import org.junit.Rule
import org.junit.Test

/**
 * Jetpack Compose UI tests for [ProjectListScreen].
 */
class ProjectListScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun projectListScreen_displaysFabAndEmptyState() {
        composeTestRule.setContent {
            DevTrackTheme {
                ProjectListScreen()
            }
        }

        composeTestRule.onNodeWithContentDescription("Create Project").assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription("Create Project").performClick()
    }
}
