# AI & Android Skills Learning Log

## Applied Skills Log
- **Jetpack Compose Lists & StateFlow**:
  - Implemented reactive `LazyColumn` rendering of offline-first `Project` items.
  - Used `SharingStarted.WhileSubscribed(5000)` in `stateIn` to maintain upstream Flow subscriptions efficiently during configuration changes.
  - Built Material 3 `AlertDialog` for in-app project creation.

- **Jetpack DataStore & MVVM**:
  - Persistent preferences with reactive Flow observation and UDF viewmodels.

## Gemini Agent Mode Workflow Insights
- When testing `stateIn` flows with Turbine, accounting for the initial `initialValue` emission prevents index mismatch assertions.
