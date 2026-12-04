# Student Records (Android Kotlin)

A collaborative Android CRUD application built with **Kotlin**, **Jetpack Compose (Material 3)**, and **Room** (local SQLite database) for the **Team Code Collaboration with Git & GitHub in Android Studio** laboratory activity.

## Features
- **Create** new student records (name, course, year level 1–5) with input validation
- **Read & Search** student records sorted alphabetically by name with live search filtering
- **Update** existing student records
- **Delete** student records with a confirmation dialog
- **Offline Persistence** powered by Room (pre-seeded with 5 sample students on first launch)
- **Light & Dark Theme** support with a custom Material 3 team color scheme

## Tech Stack
- **Language:** Kotlin 2.3.20
- **UI:** Jetpack Compose (BOM `2026.06.00`) + Material 3
- **Local Database:** AndroidX Room `2.8.5` with KSP `2.3.13`
- **Architecture:** Shared `StudentViewModel` (`StateFlow` + Coroutines)
- **Min SDK:** API 24 (Android 7.0) | **Target/Compile SDK:** API 36

## Team Members & Roles

| Member | GitHub | Role | Feature (CRUD) | Branch | Files Owned |
| :--- | :--- | :--- | :--- | :--- | :--- |
| Member 1 | `@b-oca` (Kenneth Oca) | Team Leader / Repo Maintainer | Project setup, database, docs | `feature/setup-docs` | Gradle files, `MainActivity.kt`, `StudentViewModel.kt`, `data/*`, `README.md` |
| Member 2 | `@PamaKenneth09` | Developer | Create: add student screen | `feature/create` | `ui/AddStudentScreen.kt`, `util/Validation.kt` |
| Member 3 | `@kimjonard` | Developer | Read: student list + search | `feature/read` | `ui/StudentListScreen.kt` |
| Member 4 | `@Ianisraelxd` | Developer | Update: edit student screen | `feature/update` | `ui/EditStudentScreen.kt` |
| Member 5 | `@b-oca` *(covering)* | Developer / UI | Delete dialog + app theme | `feature/delete` | `ui/DeleteConfirmDialog.kt`, `ui/theme/*`, `res/values/strings.xml` |

## How to Clone and Run

1. **Clone the repository** in Android Studio:
   - Choose **Clone Repository** (or **File > New > Project from Version Control...**).
   - Paste: `https://github.com/b-oca/Laboratory-Activity-GitHub-in-Android-Studio-Kotlin-.git`
   - Click **Clone** and **Trust Project**.
2. **Sync Gradle**:
   - Wait for Gradle Sync to download dependencies and generate Room classes via KSP.
3. **Run the app**:
   - Select an Android Emulator (API 24+) or physical Android device with USB debugging enabled.
   - Click **Run** (`Shift+F10`).
4. **Inspect the local database (optional)**:
   - Open **View > Tool Windows > App Inspection > Database Inspector** and select the `students` table.

### Command-Line Build
```bash
./gradlew assembleDebug
```

## App Screenshot
> *Add an emulator screenshot here once all CRUD screens are merged into `main`.*
