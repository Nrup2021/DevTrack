# AI & Android Skills Learning Log

## Applied Skills Log
- **Room Database Architecture**:
  - Upgraded Room to `2.8.5` to ensure full KSP code generation compatibility with Kotlin 2.1 symbol resolution.
  - Implemented `@ForeignKey(onDelete = ForeignKey.CASCADE)` on `TaskEntity` so deleting a parent project cleanly deletes all associated tasks in SQLite.
  - Used `@Transaction` on `@Relation` queries (`ProjectWithTasks`) to guarantee atomic database reads.
  - Used `Flow<T>` return types on DAO `@Query` functions for real-time reactive UI database observation.

- **`edge-to-edge`**:
  - Implemented Material 3 `enableEdgeToEdge()` in `MainActivity` with transparent status bar and navigation bar insets.
  - Used Compose `Scaffold` inner padding in `AppScaffold` to prevent content overlapping system bars.

- **`navigation-3` / Navigation Compose**:
  - Encapsulated routes in type-safe sealed class `Screen`.
  - Solved Kotlin static initialization race condition in sealed class companion objects by using custom getter `val bottomNavScreens get() = listOf(...)`.

- **`agp-9-upgrade`**:
  - Learned AGP 9 built-in Kotlin feature and Hilt version compatibility (`2.59.2+`).

## Gemini Agent Mode Workflow Insights
- Running `:app:connectedAndroidTest` via `gradle_build` executes in-memory Room DAO tests against the real Android SQLite engine on the emulator.
