# Open Opos App

Simple Android App for implementation of the FSRS algorithm to manage studying Oposiciones.

## Features

- Create Subject with the following information
  - Title
  - Difficulty
  - State
  - Weight
- FSRS should be able to optimace the review of the themes
- The user should be able to input the feedback
- FSRS should recalcule based on the feedback

## Tech stack

| Area         | Choice                                      |
|--------------|---------------------------------------------|
| Language     | Java                                        |
| UI           | XML layouts, Material Components            |
| Architecture | MVVM (Activity, ViewModel, Repository, DAO) |
| Storage      | Room (local SQLite)                         |
| Logging      | Timber                                      |
| Build        | Gradle (Kotlin DSL, version catalog)        |

## Requirements

- JDK 17 or newer
- Android SDK with a recent platform and build tools (install with `sdkmanager`)
- `minSdk` 26 (Android 8.0)
- IntelliJ IDEA with the Android plugin, or Android Studio

## Getting started

1. Clone the repository.
2. Point Gradle at your SDK by creating `local.properties` in the project root (this file is not committed):

   ```
   sdk.dir=/home/YOUR_USER/Android/Sdk
   ```

3. Build and install on a connected device or emulator:

   ```bash
   ./gradlew installDebug
   ```

## Project structure

```
openoposfsrs
├── converter/    Converters for the dao
├── activity/     Screens (Activities)
├── viewModel/    UI state exposed as LiveData
├── domain/       rules and FSRS implementation, plain Java
├── repository/   Single entry point to data, handles threading
├── dao/          Room queries
├── entity/       Room entities
└── utils/        Time formatting helpers, constants and ViewModelFactory
```

How the layers connect:

```
Activity -> ViewModel -> Repository -> DAO -> Room database
                 |
                 +-> domain (opos engine)
```