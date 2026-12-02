# DevTrack — AI Agent Guidelines & Architecture Rules

## Architectural Principles
- **Clean Architecture & MVVM**: Strictly separate Domain (business logic), Data (Room/Retrofit repositories), and Feature (Compose UI + ViewModel).
- **Jetpack Compose Only**: Pure Compose UI hierarchy. No XML View layouts or ViewBinding.
- **Offline-First**: Local database (Room) is the single source of truth for UI state. Remote data (Retrofit) syncs via repository layer.
- **Dependency Injection**: Hilt managed lifecycle scopes (`@Singleton`, `@ViewModelScoped`).
- **Unidirectional Data Flow**: ViewModels expose immutable `StateFlow<UiState>` to composables via `collectAsStateWithLifecycle()`.

## Build & Validation Standard
- Always verify changes with `./gradlew assembleDebug` and `./gradlew test`.
- Do not commit code with broken builds or failing unit tests.
