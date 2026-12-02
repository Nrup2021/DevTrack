package com.nrup.devtrack

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Main [Application] class for DevTrack.
 * Annotated with [@HiltAndroidApp] to initiate Hilt's dependency injection code generation.
 */
@HiltAndroidApp
class DevTrackApplication : Application()
