# Changelog

## [Milestone 2] - Application Architecture & Design System
- Built Material Design 3 theme system (`Color.kt`, `Type.kt`, `Shape.kt`, `Theme.kt`).
- Created reusable UI components (`DevTrackTopAppBar`, `DevTrackNavigationBar`).
- Created Coroutine Dispatcher abstraction (`DispatcherProvider`, `DefaultDispatcherProvider`) for 100% testable async operations.
- Added `NetworkResult` sealed interface for network response mapping.
- Implemented type-safe Navigation Compose routes (`Screen.kt`, `DevTrackNavHost.kt`).
- Bound `DispatcherProvider` in Hilt `AppModule`.
- Created Feature screen placeholders (`LoginScreen`, `DashboardScreen`, `ProjectListScreen`, `TaskListScreen`, `SettingsScreen`).
- Implemented responsive `AppScaffold` with dynamic TopAppBar and Material 3 Bottom Navigation bar.
- Added comprehensive unit tests for `DispatcherProvider`.

## [Milestone 1] - Initial Foundation
- Performed Android Studio Rabbit 2 environment audit.
- Configured Gradle Version Catalog (`libs.versions.toml`) with Kotlin 2.1.10, AGP 9.5.3, Compose BOM 2025.02.00, Hilt 2.59.2, Room 2.6.1, Retrofit 2.11.0, WorkManager 2.10.0.
- Converted legacy `AppCompatActivity` + XML layout to pure Jetpack Compose (`ComponentActivity`, `DevTrackTheme`).
- Added `@HiltAndroidApp` in `DevTrackApplication.kt`.
- Initialized Git repository and set up core project documentation.
