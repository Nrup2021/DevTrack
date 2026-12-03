package com.nrup.devtrack.feature.main

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.nrup.devtrack.core.designsystem.component.DevTrackNavItem
import com.nrup.devtrack.core.designsystem.component.DevTrackNavigationBar
import com.nrup.devtrack.core.designsystem.component.DevTrackTopAppBar
import com.nrup.devtrack.core.navigation.DevTrackNavHost
import com.nrup.devtrack.core.navigation.Screen

/**
 * Navigation items list for bottom navigation bar.
 */
val devTrackNavItems = listOf(
    DevTrackNavItem(
        screen = Screen.Dashboard,
        title = "Dashboard",
        selectedIcon = Icons.Filled.Dashboard,
        unselectedIcon = Icons.Outlined.Dashboard
    ),
    DevTrackNavItem(
        screen = Screen.Projects,
        title = "Projects",
        selectedIcon = Icons.Filled.Folder,
        unselectedIcon = Icons.Outlined.Folder
    ),
    DevTrackNavItem(
        screen = Screen.Tasks,
        title = "Tasks",
        selectedIcon = Icons.Filled.Checklist,
        unselectedIcon = Icons.Outlined.Checklist
    ),
    DevTrackNavItem(
        screen = Screen.Settings,
        title = "Settings",
        selectedIcon = Icons.Filled.Settings,
        unselectedIcon = Icons.Outlined.Settings
    )
)

/**
 * Root Application Scaffold containing TopAppBar, Bottom NavigationBar, and Navigation Host.
 *
 * @param navController NavHostController managing screen backstack.
 */
@Composable
fun AppScaffold(
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Show bottom bar only on main navigation routes
    val showBottomBar = Screen.bottomNavScreens.any { it.route == currentRoute }

    // Screen title dynamically resolved from current route
    val title = when (currentRoute) {
        Screen.Dashboard.route -> "Dashboard"
        Screen.Projects.route -> "Projects"
        Screen.Tasks.route -> "Tasks"
        Screen.Settings.route -> "Settings"
        Screen.Login.route -> "DevTrack Sign In"
        else -> "DevTrack"
    }

    Scaffold(
        topBar = {
            DevTrackTopAppBar(
                title = title,
                canNavigateBack = !showBottomBar && currentRoute != Screen.Login.route,
                onNavigateBack = { navController.navigateUp() }
            )
        },
        bottomBar = {
            if (showBottomBar) {
                DevTrackNavigationBar(
                    items = devTrackNavItems,
                    currentRoute = currentRoute,
                    onItemSelected = { targetScreen ->
                        navController.navigate(targetScreen.route) {
                            // Pop up to the start destination of the graph to avoid building up a large stack of destinations
                            popUpTo(Screen.Dashboard.route) {
                                saveState = true
                            }
                            // Avoid multiple copies of the same destination when reselecting the same item
                            launchSingleTop = true
                            // Restore state when reselecting a previously selected item
                            restoreState = true
                        }
                    }
                )
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        DevTrackNavHost(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
