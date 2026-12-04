# AI & Android Skills Learning Log

## Applied Skills Log
- **Offline-First Repository Design**:
  - Implemented offline-first pattern where UI observes Room database via reactive `Flow` for instantaneous rendering and offline caching.
  - Mutations write locally first with `isSynced = false`, attempting remote REST API synchronization with fallback handling.
  - Hilt `@Binds` in `RepositoryModule` cleanly connects concrete repository implementations to domain repository interfaces.

- **Retrofit & Kotlinx Serialization Networking**:
  - `safeApiCall` coroutine utility wrapping network requests with exception safety (`HttpException`, `IOException`).

- **Clean Architecture Domain Layer & Room Database**:
  - Pure Kotlin domain models, repository interfaces, and use cases.
  - Room SQLite persistence with foreign key cascade deletions and reactive `Flow` queries.

## Gemini Agent Mode Workflow Insights
- MockK relaxed mocks (`mockk(relaxed = true)`) and Turbine `test { ... }` simplify offline-first reactive repository unit testing.
