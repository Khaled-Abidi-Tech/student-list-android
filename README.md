# Student List

A Kotlin Android student-list app using shuffled placeholder names. It demonstrates list actions, navigation, and temporary state restoration.

## Features

- Shuffled queue of 20 sample student names
- Add one name at a time with the floating action button
- Remove a displayed entry with a tap
- Open a detail screen with a long press
- Reset and reshuffle from the options menu
- Preserve the current lists during activity recreation
- Android Views interface with View Binding and Navigation

## Screenshots

![Student list](docs/screenshots/student-list.png)

![Student detail](docs/screenshots/student-details.png)

## Technology

- Kotlin
- Android Views and View Binding
- AndroidX Navigation
- Material Components
- ConstraintLayout
- Gradle Kotlin DSL

## Run

Open the project in Android Studio, sync Gradle, and run the `app` configuration.

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

On Windows, use `gradlew.bat` instead.

The app targets Android 8.0 and later (`minSdk 26`) and keeps its sample data in memory rather than a database.

## Manual verification checklist

- Add several fictional names, remove an entry and open details with a long press.
- Rotate the emulator and verify that the current list is retained.
- Reset the sample queue and verify that actions still work.

## Présentation française

Application Android native de gestion d’une liste fictive : ajout, suppression, navigation vers une fiche et restauration de l’état après recréation de l’activité.

## Portfolio professionnel / Developer portfolio

[Case studies · Études de cas](https://khaled-abidi-tech.github.io/#projects)
