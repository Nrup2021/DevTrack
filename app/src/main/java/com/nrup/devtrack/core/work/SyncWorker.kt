package com.nrup.devtrack.core.work

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.repository.ProjectRepository
import com.nrup.devtrack.domain.repository.TaskRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

/**
 * WorkManager CoroutineWorker for synchronizing offline-first local database modifications
 * with remote REST API servers.
 */
@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val projectRepository: ProjectRepository,
    private val taskRepository: TaskRepository
) : CoroutineWorker(appContext, workerParams) {

    companion object {
        const val WORK_NAME = "DevTrackPeriodicSync"
    }

    override suspend fun doWork(): Result {
        return try {
            val projectSyncResult = projectRepository.syncProjects()
            val taskSyncResult = taskRepository.syncTasks()

            if (projectSyncResult is com.nrup.devtrack.core.common.Result.Success &&
                taskSyncResult is com.nrup.devtrack.core.common.Result.Success) {
                Result.success()
            } else {
                Result.retry()
            }
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
