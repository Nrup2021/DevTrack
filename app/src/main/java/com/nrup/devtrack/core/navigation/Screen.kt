package com.nrup.devtrack.core.navigation

/**
 * Type-safe navigation routes for DevTrack.
 *
 * Design Rationale:
 * Encapsulates all screen route strings in a sealed class to prevent hardcoded route typos throughout the application.
 */
sealed class Screen(val route: String) {
    data object Login : Screen("login")
    data object Register : Screen("register")
    data object ForgotPassword : Screen("forgot_password")
    data object ChangePassword : Screen("change_password")
    data object Dashboard : Screen("dashboard")
    data object Projects : Screen("projects")
    data object Tasks : Screen("tasks")
    data object Settings : Screen("settings")
    data object ProjectDetail : Screen("project_detail/{projectId}") {
        fun createRoute(projectId: String) = "project_detail/$projectId"
    }

    companion object {
        /**
         * List of screens accessible via the bottom navigation bar.
         *
         * Note: Uses a custom getter (`get() = ...`) to prevent Kotlin static initialization race conditions
         * where companion object properties are accessed before sealed subclass singletons are constructed.
         */
        val bottomNavScreens: List<Screen>
            get() = listOf(Dashboard, Projects, Tasks, Settings)
    }
}
