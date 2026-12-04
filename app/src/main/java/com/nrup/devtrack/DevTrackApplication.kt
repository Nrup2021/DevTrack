package com.nrup.devtrack

import android.app.Application
import androidx.work.Configuration
import androidx.hilt.work.HiltWorkerFactory
import com.nrup.devtrack.core.work.SyncScheduler
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

/**
 * Main [Application] class for DevTrack.
 *
 * Implements [Configuration.Provider] to supply Hilt's custom [HiltWorkerFactory] to WorkManager,
 * enabling constructor dependency injection into `@HiltWorker` classes like [SyncWorker].
 */
@HiltAndroidApp
class DevTrackApplication : Application(), Configuration.Provider {

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    @Inject
    lateinit var syncScheduler: SyncScheduler

    override fun onCreate() {
        super.onCreate()
        // Schedule periodic background synchronization on app launch
        syncScheduler.schedulePeriodicSync()
    }

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()
}
