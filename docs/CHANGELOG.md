# Changelog

## [Milestone 1] - Initial Foundation
- Performed Android Studio Rabbit 2 environment audit.
- Configured Gradle Version Catalog (`libs.versions.toml`) with Kotlin 2.1.10, AGP 9.5.3, Compose BOM 2025.02.00, Hilt 2.59.2, Room 2.6.1, Retrofit 2.11.0, WorkManager 2.10.0.
- Converted legacy `AppCompatActivity` + XML layout to pure Jetpack Compose (`ComponentActivity`, `DevTrackTheme`).
- Added `@HiltAndroidApp` in `DevTrackApplication.kt`.
- Initialized Git repository and set up core project documentation.
