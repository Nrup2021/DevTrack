# Changelog

## [Milestone 14] - CI/CD, Product Flavors & v1.0.0 Release
- Implemented GitHub Actions CI workflow (`.github/workflows/android.yml`) for automated builds and unit test execution on push/PR.
- Configured product flavor dimensions (`environment`) with `dev`, `staging`, and `prod` flavors, custom application ID suffixes, and flavor-specific app names.
- Created official release notes (`docs/RELEASE_NOTES.md`) for **v1.0.0**.

## [Milestone 13] - Quality & Optimization Audit (R8 & Security)
- Configured R8 code shrinking and resource shrinking (`isMinifyEnabled = true`, `isShrinkResources = true`) in release build variant.
- Created ProGuard keep rules (`proguard-rules.pro`) for Kotlinx Serialization, Room entities/DAOs, Hilt workers/entrypoints, and Retrofit DTOs.
- Added internet permission (`android.permission.INTERNET`) and removed default WorkManager `InitializationProvider` from `AndroidManifest.xml` for custom Hilt worker factory initialization.

## [Milestone 12] - Comprehensive Test Suite & Compose UI Testing
- Implemented Jetpack Compose UI tests (`LoginScreenTest`, `ProjectListScreenTest`) using `createComposeRule()` and semantics assertions to verify composable rendering and click/input interactions.

## [Milestone 11] - Advanced Compose & Reactive UI Filtering
- Implemented reusable state components (`EmptyStateComponent`, `ErrorBannerComponent`).
- Added real-time search query state (`_searchQuery`) and `combine` flow operators in `ProjectViewModel` for instant project name/description filtering.
- Implemented Material 3 search bar/outlined text field in `ProjectListScreen`.

## [Milestone 10] - WorkManager Background Synchronization
- Implemented `SyncWorker` (CoroutineWorker) annotated with `@HiltWorker` for background synchronization of unsynced local Room entities with remote REST API data sources.
- Implemented `SyncScheduler` to enqueue periodic background sync work with strict network constraints (`NetworkType.CONNECTED`) and battery criteria.
- Configured `DevTrackApplication` to implement `Configuration.Provider` and inject Hilt's `HiltWorkerFactory` into WorkManager.

## [Milestone 9] - Task Management Feature & UI
- Created `GetTasksUseCase` observing all tasks across projects reactively.
- Created `TaskViewModel` observing `GetTasksUseCase` and exposing `StateFlow<TaskListUiState>`.
- Implemented polished Material 3 `TaskListScreen` with task cards, color-coded priority chips (`LOW`, `MEDIUM`, `HIGH`, `URGENT`), status badges, empty states, and Floating Action Button.
- Added `CreateTaskDialog` for offline-first task creation.
- Added `TaskViewModelTest` unit tests using MockK and Turbine (22 total unit tests passing).

## [Milestone 8] - Project Management Feature & UI
- Created `ProjectViewModel` observing `GetProjectsUseCase` reactively and exposing `StateFlow<ProjectListUiState>`.
- Implemented polished Material 3 `ProjectListScreen` with project cards, status chips, linear progress indicators, empty states, and Floating Action Button.
- Added `CreateProjectDialog` for offline-first project creation.
- Wired `ProjectListScreen` into `DevTrackNavHost`.
- Added `ProjectViewModelTest` unit tests using MockK and Turbine (21 total unit tests passing).

## [Milestone 7] - Authentication Feature & Session Persistence
- Implemented `SessionDataStore` using Jetpack DataStore Preferences for persistent user session tokens and email across application restarts.
- Created Hilt `DataStoreModule` providing application-scoped `SessionDataStore`.
- Updated `AuthRepositoryImpl` to persist tokens upon login and clear session on logout.
- Created `LoginViewModel` exposing reactive `StateFlow<LoginUiState>` (`Idle`, `Loading`, `Success`, `Error`) and invoking `AuthenticateUserUseCase`.
- Created interactive `LoginScreen` composable with Material 3 outlined text fields, password masking, loading indicator, and error messages.
- Added `LoginViewModelTest` unit tests using MockK and Turbine (20 total unit tests passing).

## [Milestone 6] - Repository & Offline-First Sync Architecture
- Implemented concrete repository classes (`AuthRepositoryImpl`, `ProjectRepositoryImpl`, `TaskRepositoryImpl`) adhering to the **Offline-First** architecture pattern.
- Implemented reactive `Flow` observation of local Room database as single source of truth for UI state, with remote data source fetching and background sync fallback.
- Created Hilt `RepositoryModule` binding repository implementations to domain interfaces.
- Added `ProjectRepositoryImplTest` unit tests using MockK and Turbine (18 total unit tests passing).

## [Milestone 5] - Networking Layer & REST API Integration
- Created Network DTOs (`UserDto`, `ProjectDto`, `TaskDto`, `LoginRequestDto`, `AuthResponseDto`) annotated with `@Serializable`.
- Implemented Retrofit API Service interfaces (`AuthApiService`, `ProjectApiService`, `TaskApiService`).
- Implemented OkHttp `AuthInterceptor` for automatic Bearer token injection.
- Created `safeApiCall` coroutine utility wrapping Retrofit requests with exception handling (`HttpException`, `IOException`) and mapping errors to domain `Result`.
- Created Remote Data Sources (`AuthRemoteDataSource`, `ProjectRemoteDataSource`, `TaskRemoteDataSource`).
- Created DTO-to-Entity/Domain mappers (`DtoMappers.kt`).
- Configured Hilt `NetworkModule` providing `Json`, `OkHttpClient`, `Retrofit`, and API service instances.
- Added `SafeApiCallTest` unit tests verifying success, HttpException, and IOException network handling (16 total unit tests passing).

## [Milestone 4] - Domain Layer Architecture & Business Logic
- Created pure Kotlin Domain models (`User`, `Project`, `Task`) decoupled from Room entities and Retrofit DTOs.
- Defined Domain Repository Abstraction interfaces (`AuthRepository`, `ProjectRepository`, `TaskRepository`).
- Implemented extension mapper functions (`EntityMappers.kt`) converting database entities to domain models.
- Created business Use Cases (`AuthenticateUserUseCase`, `GetProjectsUseCase`, `CreateProjectUseCase`, `GetTasksForProjectUseCase`, `CreateTaskUseCase`, `UpdateTaskStatusUseCase`) with strict input validation.
- Created Use Case unit tests using `MockK` and `Turbine` verifying input validation and repository delegation (13 total unit tests passing).

## [Milestone 3] - Room Database & Local Persistence
- Created Room Entities (`UserEntity`, `ProjectEntity`, `TaskEntity`) with SQLite table schemas, foreign key CASCADE relations, and indexes.
- Created `ProjectWithTasks` 1-to-many relation model using `@Embedded` and `@Relation`.
- Implemented Room `@TypeConverters` (`Converters.kt`) for `TaskPriority`, `TaskStatus`, and `ProjectStatus` enums.
- Implemented DAOs (`UserDao`, `ProjectDao`, `TaskDao`) with reactive `Flow` queries and suspend mutation functions.
- Updated `DevTrackDatabase` to version 1 with Room versioning strategy.
- Created Hilt `DatabaseModule` providing `@Singleton` database and DAO instances.
- Added 6 in-memory Room instrumentation DAO tests (`UserDaoTest`, `ProjectDaoTest`, `TaskDaoTest`) verifying reactive `Flow` queries and CASCADE parent-child deletion on real SQLite engine.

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
