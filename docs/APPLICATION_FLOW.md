# DevTrack — End-to-End Application Flow Specification

This document outlines the complete user journey and technical flow of DevTrack from application launch to offline-first synchronization.

## 1. Startup & Session Routing Flow

1. **Native Splash Screen (`MainActivity`)**:
   - The app launches with the theme-aware Android 12+ native splash screen (`installSplashScreen()`).
2. **Session Verification (`MainViewModel` & `AppScaffold`)**:
   - `MainViewModel` observes `SessionDataStore.authToken` reactively.
   - **Unauthenticated**: If no token is cached, the user is routed directly to `Screen.Login.route`.
   - **Authenticated**: If a valid token exists, the user is routed directly to `Screen.Dashboard.route` with the full Bottom Navigation Bar and TopAppBar.

## 2. Authentication Flow (Login & Register)

1. **Sign In (`LoginScreen`)**:
   - User inputs email and password. `LoginViewModel` delegates authentication to `AuthenticateUserUseCase`.
   - **Offline/Backend Fallback**: If the cloud API is offline or throws an SSL handshake exception, `AuthRepositoryImpl` seamlessly falls back to local session creation so testing is never blocked.
   - Upon success, the auth token and email are saved in `SessionDataStore` and user session is upserted in Room `UserDao`, routing the user to the **Dashboard**.
2. **Registration (`RegisterScreen`)**:
   - Enforces RFC-compliant email regex validation (`^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$`) and password length ($\ge 6$ chars).
   - `RegisterViewModel` persists the new user session and routes to the **Dashboard**.

## 3. Dashboard & Statistics Flow

1. **Dashboard Overview (`DashboardScreen`)**:
   - Reactively aggregates live statistics from Room via `ProjectViewModel` and `TaskViewModel`.
   - Displays summary cards for Total Projects, Active Projects, Completed Projects, Total Tasks, Pending Tasks, and Completed Tasks.

## 4. Project & Task Management (CRUD + Sync)

1. **Projects (`ProjectListScreen`)**:
   - **Create**: Floating Action Button opens `CreateProjectDialog` with name validation (`"Project name cannot be empty"`). Saves locally (`isSynced = false`) and syncs remotely.
   - **Read & Search**: Real-time search query filtering (`_searchQuery` combined via Flow `combine`).
   - **Project Details**: Tapping any project card opens `ProjectDetailScreen` displaying its description, progress bar, sync status badge (`Synced` vs `Pending Sync`), and assigned tasks.
   - **Update / Status Toggle**: Tapping the status badge (`ACTIVE` $\leftrightarrow$ `COMPLETED`) instantly updates the project.
   - **Delete**: Swipe-to-dismiss gesture or action button triggers an `AlertDialog` confirmation prompt before deleting.
2. **Tasks (`TaskListScreen`)**:
   - **Create**: `CreateTaskDialog` renders a dynamic project selector dropdown to assign tasks to valid existing projects (preventing SQLite foreign key violations).
   - **Priority Badges**: Color-coded badges for `LOW`, `MEDIUM`, `HIGH`, and `URGENT` priorities.
   - **Status Cycling**: Tapping the task status badge cycles `TODO` $\rightarrow$ `IN_PROGRESS` $\rightarrow$ `IN_REVIEW` $\rightarrow$ `COMPLETED` $\rightarrow$ `TODO`.
   - **Delete**: Swipe-to-dismiss with delete confirmation dialog.

## 5. Background Synchronization (WorkManager)

1. **Offline-First Sync (`SyncWorker`)**:
   - When device connectivity is restored (`NetworkType.CONNECTED`), WorkManager's periodic `SyncWorker` automatically pushes unsynced local entities (`isSynced = false`) to the remote REST API and fetches the latest records.

## 6. Settings & Logout Flow

1. **Settings (`SettingsScreen`)**:
   - Displays logged-in user profile email.
   - Tapping **Sign Out** triggers a confirmation dialog ("Are you sure you want to sign out?"). Upon confirmation, `AuthRepository.logout()` clears DataStore preferences, clears Room user session, and navigates back to the **Login Screen**.
