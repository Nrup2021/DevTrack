# AI & Android Skills Learning Log

## Applied Skills Log
- **R8 Code Shrinking & ProGuard Rules**:
  - Configured custom keep rules (`proguard-rules.pro`) for Kotlinx Serialization annotations (`@Serializable`), Room entities/DAOs, Hilt workers/entrypoints, and Retrofit DTOs.
  - Enabled resource shrinking and minification for production release builds.
- **WorkManager Startup Initialization**:
  - Learned how to remove `androidx.work.WorkManagerInitializer` using `tools:node="remove"` when implementing `Configuration.Provider` with a custom Hilt worker factory.

## Gemini Agent Mode Workflow Insights
- Android Lint is an invaluable tool for catching initialization provider conflicts and security manifest configurations before release builds.
