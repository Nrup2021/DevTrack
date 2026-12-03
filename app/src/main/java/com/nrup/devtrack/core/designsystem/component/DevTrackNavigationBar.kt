package com.nrup.devtrack.core.designsystem.component

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.nrup.devtrack.core.navigation.Screen

/**
 * Data model representing a bottom navigation item.
 *
 * @param screen The target navigation destination.
 * @param title Display label under the icon.
 * @param selectedIcon Icon used when selected.
 * @param unselectedIcon Icon used when unselected.
 */
data class DevTrackNavItem(
    val screen: Screen,
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

/**
 * Reusable Material 3 Bottom NavigationBar component for DevTrack.
 *
 * @param items List of navigation items to display.
 * @param currentRoute Currently selected screen route.
 * @param onItemSelected Callback when a navigation item is clicked.
 * @param modifier Composable modifier.
 */
@Composable
fun DevTrackNavigationBar(
    items: List<DevTrackNavItem>,
    currentRoute: String?,
    onItemSelected: (Screen) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(modifier = modifier) {
        items.forEach { item ->
            val isSelected = currentRoute == item.screen.route
            NavigationBarItem(
                selected = isSelected,
                onClick = { onItemSelected(item.screen) },
                icon = {
                    Icon(
                        imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = item.title
                    )
                },
                label = { Text(text = item.title) }
            )
        }
    }
}
