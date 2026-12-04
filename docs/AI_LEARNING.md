# AI & Android Skills Learning Log

## Applied Skills Log
- **Jetpack DataStore Preferences**:
  - Implemented reactive `Flow` preference reading with `catch` and `IOException` error recovery.
  - Used `DataStore.edit` for atomic writes of session tokens and user emails.

- **MVVM & Unidirectional Data Flow (UDF)**:
  - `LoginViewModel` exposes immutable `StateFlow<LoginUiState>` to `LoginScreen` via `collectAsStateWithLifecycle()`.
  - ViewModel unit tests using StandardTestDispatcher and Turbine cleanly verify asynchronous loading and success/error state transitions.

- **Offline-First Repository Design**:
  - Offline-first pattern where UI observes Room database via reactive `Flow` for instantaneous rendering and offline caching.

## Gemini Agent Mode Workflow Insights
- Dispatchers.setMain(testDispatcher) in unit tests ensures coroutine viewModelScope launches execute synchronously in tests without main looper dependency.
