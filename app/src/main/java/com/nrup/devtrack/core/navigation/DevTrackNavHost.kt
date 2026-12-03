package com.nrup.devtrack.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.nrup.devtrack.feature.auth.ui.LoginScreen
import com.nrup.devtrack.feature.dashboard.ui.DashboardScreen
import com.nrup.devtrack.feature.project.ui.ProjectListScreen
import com.nrup.devtrack.feature.settings.ui.SettingsScreen
import com.nrup.devtrack.feature.task.ui.TaskListScreen

/**
 * DevTrack Main Compose NavHost routing component.
 *
 * @param navController Controller managing navigation stack.
 * @param startDestination Initial screen destination route.
 * @param modifier Composable modifier.
 */
@Composable
fun DevTrackNavHost(
    navController: NavHostController,
    startDestination: String = Screen.Dashboard.route,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Dashboard.route) {
            DashboardScreen()
        }
        composable(Screen.Projects.route) {
            ProjectListScreen()
        }
        composable(Screen.Tasks.route) {
            TaskListScreen()
        }
        composable(Screen.Settings.route) {
            SettingsScreen()
        }
    }
}
