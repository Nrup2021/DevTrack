# AI & Android Skills Learning Log

## Applied Skills Log
- **Jetpack Compose Lists & StateFlow**:
  - Implemented reactive `LazyColumn` rendering of offline-first `Task` items with priority color coding (`PriorityLow`, `PriorityMedium`, `PriorityHigh`, `PriorityUrgent`).
  - Used `SharingStarted.WhileSubscribed(5000)` in `stateIn` for task view model observation.
  - Built Material 3 `AlertDialog` for in-app task creation.

- **Jetpack DataStore & MVVM**:
  - Persistent preferences with reactive Flow observation and UDF viewmodels.

## Gemini Agent Mode Workflow Insights
- Structuring task lists with priority color chips enhances UX and visually distinguishes critical items in developer tracking tools.
