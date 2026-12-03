# AI & Android Skills Learning Log

## Applied Skills Log
- **`edge-to-edge`**:
  - Implemented Material 3 `enableEdgeToEdge()` in `MainActivity` with transparent status bar and navigation bar insets.
  - Used Compose `Scaffold` inner padding in `AppScaffold` to prevent content overlapping system bars.

- **`navigation-3` / Navigation Compose**:
  - Encapsulated routes in type-safe sealed class `Screen`.
  - Solved Kotlin static initialization race condition in sealed class companion objects by using custom getter `val bottomNavScreens get() = listOf(...)`.
  - Integrated `popUpTo`, `launchSingleTop`, and `restoreState` for bottom bar navigation to maintain clean backstack.

- **`agp-9-upgrade`**:
  - Learned AGP 9 built-in Kotlin feature: AGP 9 automatically configures Kotlin support for `com.android.application`, requiring removal of redundant `org.jetbrains.kotlin.android` plugin application.
  - Learned Hilt compatibility rule: Hilt version `2.59.2` or higher is required for compatibility with AGP 9 variant API.
  - Learned sourceSets flag: `android.disallowKotlinSourceSets=false` in `gradle.properties` resolves KSP source registration in AGP 9.

## Gemini Agent Mode Workflow Insights
- Combining `deploy` and `ui_state` with `adb_shell_input` allows end-to-end verification of screen transitions directly on the emulator.
- Logcat inspection (`read_logcat`) quickly pinpoints runtime exceptions during startup.
