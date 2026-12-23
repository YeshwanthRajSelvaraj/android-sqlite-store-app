# Student Database

Persist a name and registration number using a parameterized SQLite statement.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/student-database-android-app/releases/tag/debug-1) &middot; [Build instructions](#build-and-install) &middot; [End-to-end verification](#end-to-end-verification)

## End-to-End Architecture

Bound parameters keep input values separate from SQL syntax. The database is stored in the app sandbox.

```mermaid
flowchart TD
    A["Name and registration fields"] -->|User Input / Trigger| B["MainActivity submit listener"]
    B -->|Validation & Processing| C["SQLite SAMPLE_DB / STUDENT"]
    C -->|Persistence / System Output| D["Save confirmation"]
    classDef input fill:#dbeafe,stroke:#2563eb,color:#172554
    classDef core fill:#f1f5f9,stroke:#475569,color:#0f172a
    classDef result fill:#ccfbf1,stroke:#0f766e,color:#134e4a
    class A input
    class B,C core
    class D result
```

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


## Build and install

Use JDK 21, Android Studio and an Android SDK. Install the SDK platform listed below, accept its licenses and set ANDROID_HOME. Gradle downloads dependencies on the first build. No API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| app | `com.yesh.database` | 24 | 36.1 | [Java](app/src/main/java) |

```sh
git clone https://github.com/YeshwanthRajSelvaraj/student-database-android-app.git
cd student-database-android-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows use `gradlew.bat` instead of `./gradlew`. Connect one test device or boot an emulator before running adb. Locally generated debug keys can differ from the release key. Uninstalling a mismatched build removes its local data.

## End-to-End Verification

Save Iris and 404, then inspect STUDENT with Database Inspector. Repeat with an apostrophe in the name. The confirmation alone does not verify persistence after restart.

### Verification Checklist

Record the Android API level, granted permissions, test inputs, expected result, and observed result. Repeat after restarting the activity to confirm state persistence. Distinguish a denied permission or unavailable sensor from a logic error. Gradle reports `NO-SOURCE` when a module has no unit tests.

Firebase Analytics is optional. It stays disabled unless you provide your own local `app/google-services.json`.

Debug builds are provided for local testing and verification.
