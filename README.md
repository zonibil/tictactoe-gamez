# Tic-Tac-Toe Gamez

An Android Tic-Tac-Toe game written in Kotlin with Jetpack Compose and Material 3.
It supports Android 7.0 (API 24) and later.

## Features

- Play locally with two players or against a simple computer opponent. You play
  X and the computer plays O; X always starts.
- See whose turn it is and whether a round ends in a win or a draw.
- Track X wins, O wins, and draws. Reset the board for another round without
  clearing scores, or reset scores without changing the current board.
- Switching modes starts a fresh board and keeps the scores. The current game
  and scores are restored across activity recreation, such as screen rotation.

## Build and run

1. Install Android Studio with the Android SDK Platform 35 and a JDK 17.
2. Open this repository as a project and let Gradle sync. Internet access to
   Google Maven, Maven Central, and the Gradle distribution service is required
   on the first build.
3. Run the `app` configuration on an emulator or device running API 24 or later.

Alternatively, with `ANDROID_HOME` set to your Android SDK directory, run:

```sh
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
```

The debug APK is written to `app/build/outputs/apk/debug/`.

## Download on an Android phone

1. Sign in to GitHub in your phone's browser and open the
   [Actions page](https://github.com/zonibil/tictactoe-gamez/actions).
2. Select a successful **Build Android APK** run for the branch you want.
   The workflow runs on pushes and pull requests; after it is on the default
   branch, it can also be started from the Actions page with **Run workflow**.
3. Under **Artifacts**, download **tic-tac-toe-debug-apk**. GitHub provides
   this as a ZIP file and artifacts expire, so use a recent successful run.
4. Open your phone's Files app, extract the ZIP, and tap the APK to install it.
   If prompted, allow your Files app to install unknown apps. The debug APK is
   for testing, not a Play Store release.
