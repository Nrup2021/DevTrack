package com.nrup.devtrack.core.common.dispatcher

import kotlinx.coroutines.CoroutineDispatcher

/**
 * Interface abstraction for Coroutine Dispatchers.
 *
 * Why this interface exists:
 * Hardcoding `Dispatchers.IO` or `Dispatchers.Main` directly inside ViewModels or Repositories
 * makes unit testing impossible because unit tests run on a single thread without Android main looper.
 * By injecting [DispatcherProvider], unit tests can swap real dispatchers with `StandardTestDispatcher`
 * or `UnconfinedTestDispatcher`.
 */
interface DispatcherProvider {
    val main: CoroutineDispatcher
    val io: CoroutineDispatcher
    val default: CoroutineDispatcher
    val unconfined: CoroutineDispatcher
}
