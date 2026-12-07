# AnimalsSoundsHeb

Small Android app (Java): tap an animal picture to hear its sound. English and Hebrew, landscape.

## Working agreement
- Commit and push after every change.
- Do not run commands that delete files (the owner rejects them). Work in a new folder instead of clearing one.
- Keep this file up to date, so a new session can start from it.
- Do not add features that the app did not already have.

## Plan and status
1. Modernize the code and fix bugs: done on branch `modernize`.
2. Install on the owner's phone (Galaxy S25 Ultra, Android 17): done with the free debug build.
3. Release to Google Play: not started.

## Where we stopped (2026-12-07, end of day)
- The latest build is installed on the phone: new CC0 owl picture, overlapping sounds restored.
- The owner has not explicitly reported test results. Ask about: owl, overlapping sounds, every sound, swiping both ways, menu (Settings, About, Rank Us), double back to exit, sound stopping on app switch.
- New media must be CC0 or public domain, and be listed in `IMAGE_SOURCES.md`.

**Next: step 3, store release.**
1. The owner has a Play Console account, but says it needs to be updated first. Find out what it asks for, whether it is personal or organization, and whether the app is already listed.
2. Check current Play requirements (testing period, families policy for a children's app) rather than relying on memory.
3. Signing key, sources and licences of the other pictures and all sounds, store listing assets, privacy policy, adaptive icon.
4. Decide on merging `modernize` into `master`.

## Code
`app/src/main/java/com/fatboydevelopers/animalssounds/`
- `EntryScreen`: the only activity. Endless `ViewPager2`, 7-page cycle with the menu as the 4th page. Double back exits.
- `ImagesFragment`: 6 random animals per page; follows the names setting live.
- `MenuFragment`, `SettingsDialog`, `StoreButton` (opens this app's own store page).
- `Animal`: enum of animals with picture, name and sound.
- `SoundPlayer`: different animals play together (the owner wants this kept); re-tapping a sounding animal does nothing. Players are released when done or when the app stops.
- `Preferences`: file and key names match the 2016 version; keep them.

Adding an animal: picture in `res/drawable-nodpi`, sound in `res/raw`, name in `values`, `values-iw` and `values-he`, entry in `Animal`.
`eagle` has a picture and name but no sound, so it is not in the enum.

## Build
Tools are in `C:\Users\meirt\android-dev` (JDK 21, Android SDK, Gradle), not on PATH. `local.properties` points to the SDK.

```bash
export JAVA_HOME="C:/Users/meirt/android-dev/jdk-21.0.13.1+2"
./gradlew assembleFreeDebug lintFreeDebug
C:/Users/meirt/android-dev/sdk/platform-tools/adb.exe install -r app/build/outputs/apk/free/debug/app-free-debug.apk
```

- AGP 9.5.3, Gradle 9.9.3, compileSdk 37, targetSdk 36, minSdk 23.
- Flavors `free` and `premium`: different application IDs (`...animalssounds.free` / `.premium`).
- No automated tests.
- `EntryScreen` re-aligns the pager when its width changes; without that, insets left it between two pages on the S25.

## Release notes for step 3
- Signing reads `keystore.properties` in the repo root (`storeFile`, `storePassword`, `keyAlias`, `keyPassword`). Neither it nor any keystore is committed. Without it, release builds are unsigned.
- The old signing passwords are in git history. The old keystore is not in this checkout.
- Unknown whether the app was ever published; check Play Console (the owner has an account). versionCode is 103 (2016 version was 102).
- Open: picture and sound licences (some pictures came from Wikipedia, no attribution in the app), store listing assets, privacy policy, adaptive launcher icon.
