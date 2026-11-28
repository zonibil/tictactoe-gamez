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
