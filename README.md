# Vampire Hunter — Android Arcade Game

**A native Android game built in Kotlin, featuring sensor-based controls, a local leaderboard and map integration.**

The player controls a hunter on a five-lane road, avoids vampires, collects coins and tracks distance. The project was developed as a mobile development course assignment.

## Gameplay

- Move left and right to avoid incoming obstacles.
- Collect coins and increase the score as the game progresses.
- Choose slow or fast button-based gameplay, or use the device's motion sensors.
- Review the top 10 scores and view the recorded location on Google Maps when available.

## Technical highlights

| Area | Implementation |
| --- | --- |
| Game logic | Grid-based movement, randomly generated items, collision detection and score tracking |
| Input | Button controls and device motion sensing |
| Persistence | SharedPreferences and Gson for local high-score storage |
| Location | Google Play Services location APIs and Google Maps |
| Android UI | Kotlin, XML layouts, activities, fragments, RecyclerView and Material Components |

## Explore the code

- [GameManager.kt](app/src/main/java/com/example/hw1/logic/GameManager.kt) — game state, movement and collision logic.
- [GameActivity.kt](app/src/main/java/com/example/hw1/GameActivity.kt) — gameplay screen.
- [MoveDetector.kt](app/src/main/java/com/example/hw1/utilities/MoveDetector.kt) — sensor input.
- [HighScoreDataManager.kt](app/src/main/java/com/example/hw1/utilities/HighScoreDataManager.kt) — local storage and top-10 ranking.
- [MapFragment.kt](app/src/main/java/com/example/hw1/ui/MapFragment.kt) — map display.

## Running locally

1. Clone the repository and open it in Android Studio.
2. Sync Gradle and install Android SDK 36 if needed (minimum device API 26).
3. Select an emulator or Android device and run the `app` configuration.
4. For the full experience, use a device with motion sensors and a valid, appropriately restricted Google Maps configuration. Location features require permission.

The game is a course project; map and sensor functionality depends on the device and service configuration.
