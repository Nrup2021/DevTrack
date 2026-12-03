# AI & Android Skills Learning Log

## Applied Skills Log
- **Clean Architecture Domain Layer**:
  - Implemented 100% pure Kotlin Domain models (`User`, `Project`, `Task`) completely decoupled from Android framework dependencies and database annotations.
  - Defined Domain Repository Abstraction interfaces adhering to the Dependency Inversion Principle (DIP).
  - Used Use Cases (`AuthenticateUserUseCase`, `CreateTaskUseCase`) to enforce business rules and input validation before delegating to repositories.
  - Used `MockK` and `Turbine` to verify Use Case validation logic and reactive `Flow` emissions in isolation without Android dependencies.

- **Room Database Architecture**:
  - Upgraded Room to `2.8.5` to ensure full KSP code generation compatibility with Kotlin 2.1 symbol resolution.
  - Implemented `@ForeignKey(onDelete = ForeignKey.CASCADE)` on `TaskEntity` so deleting a parent project cleanly deletes all associated tasks in SQLite.

- **`edge-to-edge`**:
  - Implemented Material 3 `enableEdgeToEdge()` in `MainActivity` with transparent status bar and navigation bar insets.

- **`agp-9-upgrade`**:
  - Configured AGP 9 built-in Kotlin and Hilt `2.59.2+` integration.

## Gemini Agent Mode Workflow Insights
- MockK `coEvery` and `coVerify` combined with Turbine `awaitItem()` provide fast, deterministic unit test verification for suspend functions and Kotlin `Flow`s.
