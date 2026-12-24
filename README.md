# Student Database

Persist a name and registration number using a parameterized SQLite statement.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/android-sqlite-store-app/releases/tag/debug-1) &middot; [Architecture](#end-to-end-architecture) &middot; [Tech stack](#tech-stack) &middot; [Build and install](#build-and-install)

## End-to-End Architecture

Bound parameters keep input values separate from SQL syntax. The database is stored in the app sandbox.

```mermaid
flowchart LR
    subgraph UI["Presentation Layer"]
        F["Name & Registration Form"]
        Out["Status Confirmation"]
    end
    subgraph Data["Persistence Layer"]
        MA["MainActivity Input Handler"]
        SQL["Parameterized SQLite INSERT"]
        DB["SAMPLE_DB / STUDENT Table"]
    end
    F --> MA --> SQL --> DB --> Out
```

## Tech Stack

| Layer | Technology |
|---|---|
| **Language** | Java 21 |
| **UI Framework** | XML + AppCompat |
| **Core APIs & Libraries** | SQLiteDatabase, Parameterized INSERT Statements, Optional Firebase Analytics |
| **Build System** | Gradle Kotlin DSL + JDK 21 |

## Annotated UI Walkthrough

Each numbered red circle highlights the interactive component and its role in the end-to-end flow.
| Annotated Screen | Result State |
|---|---|
| ![Database annotated](docs/Database-annotated.png) | ![Database result](docs/Database-result.png) |

| Step | Component | Behavior |
|---|---|---|
| **1** | Name Input | Accepts the person name for parameterized SQLite insertion. |
| **2** | Registration ID | Accepts the identifier bound safely as a SQL parameter. |
| **3** | Submit Record | Executes a parameterized INSERT into SAMPLE_DB without SQL injection risk. |


## Build and Install

Use **JDK 21**, Android Studio, and an Android SDK with the target platform installed. Gradle downloads dependencies automatically on the first build, and no API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| `app` | `com.yesh.database` | 24 | 36.1 | [Java](app/src/main/java) |

```sh
git clone https://github.com/YeshwanthRajSelvaraj/android-sqlite-store-app.git
cd android-sqlite-store-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows, use `gradlew.bat` instead of `./gradlew`. Connect a physical device or boot an emulator before running `adb`.

## End-to-End Verification

Save Iris and 404, then inspect STUDENT with Database Inspector. Repeat with an apostrophe in the name. The confirmation alone does not verify persistence after restart.

### Verification Checklist

- Record the Android API level, granted runtime permissions, test inputs, expected outcome, and observed behavior.
- Restart the activity or process to confirm state persistence where applicable.
- Distinguish denied permissions or unavailable emulator sensors from application logic errors.

Firebase Analytics is optional and remains disabled unless you supply a local `app/google-services.json`.

Debug builds are provided for local testing and verification.

---

If you find this project useful, please consider giving it a ⭐ star!
