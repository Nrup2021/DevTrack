# AI & Android Skills Learning Log

## Applied Skills Log
- **Retrofit & Kotlinx Serialization Networking**:
  - Implemented `@Serializable` DTO models with `@SerialName` mappings.
  - Used Square's official `retrofit2.converter.kotlinx.serialization.asConverterFactory` with `application/json` content type.
  - Configured `HttpLoggingInterceptor` for debugging HTTP request/response payloads in Logcat.
  - Implemented `AuthInterceptor` for automatic Bearer token injection.
  - Created `safeApiCall` coroutine utility wrapping network calls with exception safety (`HttpException`, `IOException`) and mapping errors to domain `Result`.

- **Clean Architecture Domain Layer & Room Database**:
  - Pure Kotlin domain models, repository interfaces, and use cases.
  - Room SQLite persistence with foreign key cascade deletions and reactive `Flow` queries.

## Gemini Agent Mode Workflow Insights
- UnconfinedTestDispatcher in `SafeApiCallTest` enables synchronous coroutine execution during unit testing of suspend functions.
