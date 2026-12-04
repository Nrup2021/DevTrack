# AI & Android Skills Learning Log

## Applied Skills Log
- **Reactive Flow Combination (`combine`)**:
  - Combined `GetProjectsUseCase()` Flow with `MutableStateFlow<String>` search query state to filter items instantly in ViewModels without re-querying Room database.
- **Reusable Compose Components**:
  - Standardized UI state representations with `EmptyStateComponent` and `ErrorBannerComponent`.

## Gemini Agent Mode Workflow Insights
- Combining `combine` operator with `stateIn` on ViewModels provides high-performance reactive search filtering directly in state streams.
