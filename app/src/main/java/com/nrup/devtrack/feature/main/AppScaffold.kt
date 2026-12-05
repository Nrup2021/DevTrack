package com.nrup.devtrack.feature.main

import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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
 * Root Application Scaffold containing conditional startup routing based on session authentication.
 */
@Composable
fun AppScaffold(
    viewModel: MainViewModel = hiltViewModel(),
    navController: NavHostController = rememberNavController()
) {
    val isLoggedIn by viewModel.isLoggedIn.collectAsStateWithLifecycle()

    if (isLoggedIn == null) {
        // Show loading while checking session persistence
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    val startDestination = if (isLoggedIn == true) Screen.Dashboard.route else Screen.Login.route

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
            if (currentRoute != Screen.Login.route) {
                DevTrackTopAppBar(
                    title = title,
                    canNavigateBack = !showBottomBar,
                    onNavigateBack = { navController.navigateUp() }
                )
            }
        },
        bottomBar = {
            if (showBottomBar) {
                DevTrackNavigationBar(
                    items = devTrackNavItems,
                    currentRoute = currentRoute,
                    onItemSelected = { targetScreen ->
                        if (targetScreen == Screen.Dashboard) {
                            navController.navigate(Screen.Dashboard.route) {
                                popUpTo(Screen.Dashboard.route) { inclusive = false }
                                launchSingleTop = true
                            }
                        } else {
                            navController.navigate(targetScreen.route) {
                                popUpTo(Screen.Dashboard.route) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        DevTrackNavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
