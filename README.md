# Student Database

A Java form stores names and registration numbers in SQLite.

[Download debug builds](https://github.com/YeshwanthRajSelvaraj/android-student-database/releases/latest) · Minimum Android API 24

## Build from source

Use JDK 21 and Android Studio with the Android SDK. Set ANDROID_HOME or open the project in Android Studio to configure the SDK. Install the platform requested by Gradle. The first build downloads dependencies.

\`\`\`sh
git clone https://github.com/YeshwanthRajSelvaraj/android-student-database.git
cd android-student-database
./gradlew assembleDebug testDebugUnitTest
\`\`\`

On Windows use \`gradlew.bat\` in place of \`./gradlew\`. Unit test tasks may report NO-SOURCE in modules without tests.

## Install and check

Connect one test device or start an emulator. With platform-tools on PATH, run

\`\`\`sh
adb install -r app/build/outputs/apk/debug/app-debug.apk
\`\`\`

Submit a sample name and registration number. Check the insertion dialog and inspect the STUDENT table with Android Studio Database Inspector.

## Project layout

- [app](app/src/main) contains the manifest, code and resources for \`com.yesh.database\`.

Release APKs are debug builds for testing. Local builds use your own debug key. Switching signatures may require uninstalling the previous build, which clears local data.
Firebase Analytics is optional and disabled by default. To enable it, supply your own app/google-services.json locally.
