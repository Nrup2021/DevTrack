package com.nrup.devtrack.core.common

/**
 * Explicit sync statuses for offline-first data synchronization.
 */
enum class SyncStatus {
    SYNCED,
    PENDING,
    SYNCING,
    FAILED
}
