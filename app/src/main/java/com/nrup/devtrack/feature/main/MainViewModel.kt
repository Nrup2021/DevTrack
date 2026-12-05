package com.nrup.devtrack.feature.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nrup.devtrack.core.datastore.SessionDataStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Main ViewModel observing session token state for conditional navigation startup.
 */
@HiltViewModel
class MainViewModel @Inject constructor(
    sessionDataStore: SessionDataStore
) : ViewModel() {

    val isLoggedIn: StateFlow<Boolean?> = sessionDataStore.authToken
        .map { token -> !token.isNullOrBlank() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )
}
