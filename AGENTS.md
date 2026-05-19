# Examen Android Project

## Project Structure
- Android app with Jetpack Compose UI
- Main activity: `app/src/main/java/com/example/examen/MainActivity.kt`
- UI theming: `app/src/main/java/com/example/examen/ui/theme/`

## Development Commands
- **Build**: `./gradlew build`
- **Run tests**: `./gradlew test` (unit) or `./gradlew connectedAndroidTest` (instrumented)
- **Assemble debug**: `./gradlew assembleDebug`
- **Clean**: `./gradlew clean`

## Key Notes
- Gradle wrapper is used (`./gradlew`)
- Requires Java 11 (see `compileOptions` in build.gradle.kts)
- Uses Gradle version catalogs (libs.versions.toml)
- Min SDK: 24, Target SDK: 36
- Compose BOM managed dependencies