package com.nrup.devtrack.feature.dashboard.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nrup.devtrack.feature.project.ProjectListUiState
import com.nrup.devtrack.feature.project.ProjectViewModel
import com.nrup.devtrack.feature.task.TaskListUiState
import com.nrup.devtrack.feature.task.TaskViewModel

/**
 * Fully functional Dashboard Screen displaying project and task statistics summary with clickable navigation cards.
 *
 * @param onNavigateToProjects Callback to navigate to projects list.
 * @param onNavigateToTasks Callback to navigate to tasks list.
 */
@Composable
fun DashboardScreen(
    onNavigateToProjects: () -> Unit = {},
    onNavigateToTasks: () -> Unit = {},
    projectViewModel: ProjectViewModel = hiltViewModel(),
    taskViewModel: TaskViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val projectState by projectViewModel.uiState.collectAsStateWithLifecycle()
    val taskState by taskViewModel.uiState.collectAsStateWithLifecycle()

    val projects = (projectState as? ProjectListUiState.Success)?.projects ?: emptyList()
    val tasks = (taskState as? TaskListUiState.Success)?.tasks ?: emptyList()

    val totalProjects = projects.size
    val activeProjects = projects.count { it.status.name == "ACTIVE" }
    val completedProjects = projects.count { it.status.name == "COMPLETED" }

    val totalTasks = tasks.size
    val pendingTasks = tasks.count { !it.isCompleted }
    val completedTasks = tasks.count { it.isCompleted }

    if (projectState is ProjectListUiState.Loading || taskState is TaskListUiState.Loading) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Overview Summary",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            item {
                StatCard(
                    title = "Total Projects",
                    value = totalProjects.toString(),
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    onClick = onNavigateToProjects
                )
            }
            item {
                StatCard(
                    title = "Active Projects",
                    value = activeProjects.toString(),
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    onClick = onNavigateToProjects
                )
            }
            item {
                StatCard(
                    title = "Completed Projects",
                    value = completedProjects.toString(),
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    onClick = onNavigateToProjects
                )
            }
            item {
                StatCard(
                    title = "Total Tasks",
                    value = totalTasks.toString(),
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    onClick = onNavigateToTasks
                )
            }
            item {
                StatCard(
                    title = "Pending Tasks",
                    value = pendingTasks.toString(),
                    containerColor = MaterialTheme.colorScheme.errorContainer,
                    onClick = onNavigateToTasks
                )
            }
            item {
                StatCard(
                    title = "Completed Tasks",
                    value = completedTasks.toString(),
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    onClick = onNavigateToTasks
                )
            }
        }
    }
}

@Composable
fun StatCard(
    title: String,
    value: String,
    containerColor: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = containerColor.copy(alpha = 0.5f)
        ),
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
