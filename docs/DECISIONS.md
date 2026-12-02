# Architectural Decision Records (ADR)

## ADR-001: Kotlinx Serialization over Gson
- **Context**: Choosing JSON parsing library for REST API integration.
- **Decision**: Selected Kotlinx Serialization.
- **Rationale**: Official Jetpack recommendation, compile-time code generation via KSP/Kotlin compiler plugin, native non-nullability support, zero reflection overhead.

## ADR-002: Hilt for Dependency Injection
- **Context**: Selecting DI framework.
- **Decision**: Hilt 2.59.2.
- **Rationale**: Built on top of Dagger, Android lifecycle scoping out-of-the-box, official Compose Navigation integration (`hiltViewModel()`).

## ADR-003: Pure Jetpack Compose UI
- **Context**: UI framework selection.
- **Decision**: 100% Jetpack Compose with Material Design 3.
- **Rationale**: Modern declarative UI, single Activity entry point, eliminated XML layout boilerplate.
