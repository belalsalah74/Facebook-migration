# Android companion — early MVP

This is the start of the Android companion, not a finished Facebook automation agent.

## Current implementation
- Native Android project under `android/`.
- Imports a Facebook ZIP through Android's document picker.
- Reads JSON files whose archive paths contain following, page, group, saved, like, or reaction terms.
- Extracts candidate names and URLs into a local queue.
- Opens the next candidate URL using the Android resolver.
- Exports the queue as JSON.
- Includes an Accessibility Service declaration as a passive scaffold. It does not click Facebook controls or run unattended.

## Build
The GitHub Actions workflow `.github/workflows/android.yml` builds a debug APK and uploads it as an Actions artifact.

## Important limitations
- The importer is heuristic. Facebook archive formats vary, and this first pass can miss items or create duplicates. Validate against a real archive before relying on its counts.
- The app currently does not perform Follow, Like, Join, Save, or reaction actions. It only imports candidate records and opens available links.
- Accessibility automation must remain user-directed and visible. It must not bypass CAPTCHA, login verification, rate limits, or other platform safeguards.
- Data is stored locally in app preferences. Uninstalling the app clears this data; export a backup first.
