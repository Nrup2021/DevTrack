# Architecture Overview

## Clean Architecture Layers
1. **Presentation (UI) Layer**:
   - Composable UI functions (Stateless)
   - ViewModels exposing `StateFlow<UiState>`
   - Hilt Navigation Compose integration
2. **Domain Layer**:
   - Entities / Domain Models (`Project`, `Task`, `User`)
   - Repository Interfaces (`ProjectRepository`, `TaskRepository`, `AuthRepository`)
   - Business Use Cases (`GetProjectsUseCase`, `CreateTaskUseCase`)
3. **Data Layer**:
   - DataSources (Room DAOs, Retrofit API Services)
   - Repository Implementations (Offline-first strategy)
   - Mappers (Entity <-> Domain <-> DTO)
