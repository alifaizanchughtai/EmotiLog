# EmotiLog

EmotiLog is a simple Android emotion tracking app that lets users log how they feel, review their history, and see a daily breakdown of their emotions. It is built as a classic Android Views app with Java, Room, RecyclerView, and bottom navigation.

## What it does

- Log emotions with a single tap from a 3x3 grid of emotion buttons.
- Save each entry locally with an emoji, emotion name, and timestamp.
- View all logged emotions in a scrollable history list.
- See a daily summary that groups emotions and shows their counts.
- Delete today's logs when you want to start fresh.
- Navigate between Home, Logs, and Summary using bottom navigation.

## Features

- 9 supported emotions: Happy, Sad, Angry, Excited, Calm, Grateful, Stressed, Tired, and Confident.
- Local persistence with Room and SQLite.
- RecyclerView-based lists for logs and summaries.
- Background-thread database operations to keep the UI responsive.
- Confirmation dialog before deleting today's logs.
- Timestamped entries for tracking emotion history over time.

## Tech Stack

- Android SDK
- Java 11
- Room 2.6.1
- RecyclerView
- AppCompat
- Material Components
- Navigation UI
- AndroidX CardView
- MPAndroidChart dependency included in the project

Note: the project includes Compose dependencies from the template, but the app screens are implemented with traditional XML layouts and Java activities.

## Architecture

The app follows a straightforward layered structure:

- Presentation layer: `MainActivity`, `LogActivity`, `SummaryActivity`, and the RecyclerView adapters.
- Data layer: `EmotionLog`, `EmotionSummary`, and `AppDatabase`.
- Data access layer: `EmotionLogDao`.

Core patterns used in the project:

- Singleton for the Room database instance.
- DAO pattern for database access.
- Adapter/ViewHolder pattern for list rendering.

## Project Structure

```text
code/
  app/
    src/main/
      java/com/example/a26100059_emotilog/
      res/
      AndroidManifest.xml
  build.gradle.kts
  settings.gradle.kts
  gradle/libs.versions.toml
```

## Main Screens

### Home

The main screen displays the emotion grid and a delete button. Tapping an emotion stores a new log entry in the local database.

### Logs

The logs screen shows every saved emotion entry in a vertical list, sorted newest first.

### Summary

The summary screen aggregates today's logs by emotion and shows the count for each one.

## Getting Started

### Prerequisites

- Android Studio
- JDK 11 or compatible
- Android SDK 36 installed through Android Studio

### Run in Android Studio

1. Open the `code` folder as the project root.
2. Let Gradle sync finish.
3. Select an emulator or connected Android device.
4. Click Run to install and launch the app.

### Run from the command line

From the `code` directory:

```bash
./gradlew assembleDebug
```

On Windows PowerShell:

```powershell
.\gradlew.bat assembleDebug
```

## How It Works

1. A user taps an emotion button on the Home screen.
2. `MainActivity` creates an `EmotionLog` object with the emotion name, emoji, and current timestamp.
3. The log is inserted into the Room database on a background thread.
4. `LogActivity` reads all stored logs and displays them in a RecyclerView.
5. `SummaryActivity` filters today's logs, groups them by emotion, and shows the totals.

## Database

The app stores emotion entries in a local Room database table named `emotion_logs` with these fields:

- `id`
- `emotionName`
- `emoji`
- `timestamp`

## Future Improvements

- Add editing or pinning for individual logs.
- Add date-range filtering for history and summary views.
- Replace background threads with a more modern asynchronous approach such as coroutines or executors.
- Add charts or richer analytics for longer-term emotion trends.

## License

No license has been specified yet. Add one before publishing the repository publicly.