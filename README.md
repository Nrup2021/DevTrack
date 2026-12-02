# DevTrack — Offline-First Project & Task Management Android App

DevTrack is a modern Android application built using Kotlin, Jetpack Compose, Material Design 3, Hilt, Room, Retrofit, WorkManager, and Clean Architecture.

## Key Features
- **Authentication**: Session management, local token storage with DataStore Preferences.
- **Project Management**: Create, edit, delete, track project progress.
- **Task Management**: Priority, status, due dates, project association, search & filter.
- **Dashboard**: High-level progress indicators and stats summary.
- **Offline & Sync**: Room local database + Retrofit remote sync + WorkManager background worker.
- **Settings**: Light/Dark theme configuration, user preferences.

## Technology Stack
- **Language**: Kotlin 2.1.10
- **UI Framework**: Jetpack Compose (Compose BOM 2025.02.00) + Material 3
- **Architecture**: Clean Architecture + MVVM + Repository Pattern
- **DI**: Hilt 2.59.2 + KSP
- **Local DB**: Room 2.6.1 + KSP
- **Networking**: Retrofit 2.11.0 + OkHttp 4.12.0 + Kotlinx Serialization
- **Background**: WorkManager 2.10.0
