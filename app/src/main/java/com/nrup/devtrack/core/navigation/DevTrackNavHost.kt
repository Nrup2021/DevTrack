package com.nrup.devtrack.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.nrup.devtrack.feature.auth.ui.ForgotPasswordScreen
import com.nrup.devtrack.feature.auth.ui.LoginScreen
import com.nrup.devtrack.feature.auth.ui.RegisterScreen
import com.nrup.devtrack.feature.dashboard.ui.DashboardScreen
import com.nrup.devtrack.feature.project.ui.ProjectDetailScreen
import com.nrup.devtrack.feature.project.ui.ProjectListScreen
import com.nrup.devtrack.feature.settings.ui.ChangePasswordScreen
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
                },
                onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                onNavigateToForgotPassword = { navController.navigate(Screen.ForgotPassword.route) }
            )
        }
        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.popBackStack() }
            )
        }
        composable(Screen.ForgotPassword.route) {
            ForgotPasswordScreen(
                onNavigateToLogin = { navController.popBackStack() }
            )
        }
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onNavigateToProjects = { navController.navigate(Screen.Projects.route) },
                onNavigateToTasks = { navController.navigate(Screen.Tasks.route) }
            )
        }
        composable(Screen.Projects.route) {
            ProjectListScreen(
                onProjectClick = { projectId ->
                    navController.navigate(Screen.ProjectDetail.createRoute(projectId))
                }
            )
        }
        composable(
            route = Screen.ProjectDetail.route,
            arguments = listOf(navArgument("projectId") { type = NavType.StringType })
        ) { backStackEntry ->
            val projectId = backStackEntry.arguments?.getString("projectId") ?: return@composable
            ProjectDetailScreen(
                projectId = projectId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Tasks.route) {
            TaskListScreen()
        }
        composable(Screen.Settings.route) {
            SettingsScreen(
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onNavigateToChangePassword = {
                    navController.navigate(Screen.ChangePassword.route)
                }
            )
        }
        composable(Screen.ChangePassword.route) {
            ChangePasswordScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
