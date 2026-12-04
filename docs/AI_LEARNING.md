# AI & Android Skills Learning Log

## Applied Skills Log
- **Jetpack Compose UI Testing**:
  - Implemented Compose UI tests using `createComposeRule()` to verify composable rendering, semantics nodes (`onNodeWithText`, `onNodeWithContentDescription`), and user interactions (`performTextInput`, `performClick`) without emulator overhead.

- **Reactive Flow Combination (`combine`)**:
  - Combined `GetProjectsUseCase()` Flow with `MutableStateFlow<String>` search query state to filter items instantly in ViewModels.

## Gemini Agent Mode Workflow Insights
- `createComposeRule()` provides lightning-fast verification of UI component hierarchies and accessibility semantics.
