package com.nrup.devtrack.feature.project

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.core.database.dao.ProjectDao
import com.nrup.devtrack.data.mapper.toDomain
import com.nrup.devtrack.domain.model.Project
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * ViewModel managing project detail observation including assigned tasks offline from Room.
 */
@HiltViewModel
class ProjectDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    projectDao: ProjectDao
) : ViewModel() {

    private val projectId: String = savedStateHandle.get<String>("projectId") ?: ""

    val projectState: StateFlow<Result<Project?>> = projectDao.getProjectWithTasks(projectId)
        .map { relation ->
            Result.Success(relation?.toDomain()) as Result<Project?>
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = Result.Loading
        )
}
