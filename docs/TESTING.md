# DevTrack Testing Strategy

## Test Layers
1. **Unit Tests (`app/src/test`)**:
   - Use Case business logic tests
   - ViewModel StateFlow emissions tests using `Turbine` & `TestDispatcher`
   - Repository offline sync logic tests with `MockK`
2. **Room Database Tests (`app/src/androidTest`)**:
   - In-memory database DAO queries and transaction tests
3. **Compose UI Tests (`app/src/androidTest`)**:
   - Composable rendering, state state hoisting, user interactions
