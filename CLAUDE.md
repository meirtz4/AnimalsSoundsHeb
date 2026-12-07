# AnimalsSoundsHeb

Small Android app (Java): tap an animal picture to hear its sound. English and Hebrew, landscape.

## Working agreement
- Commit and push after every change.
- Keep this file up to date, so a new session can start from it.
- Do not add features that the app did not already have.

## Plan and status
1. Modernize the code and fix bugs: done on branch `modernize`.
2. Install on the owner's phone (Galaxy S25 Ultra, Android 17): free debug build installed; launch, page layout and names checked, no crashes.
3. Release to Google Play: not started.

## Where we stopped (2026-12-07)
**To check on the phone:** overlapping sounds were restored after the last install, so reinstall first.

**Next: replace the owl picture.** `res/drawable-nodpi/owl.jpg` appears to show an eagle (probably a short-toed snake eagle).
- Owner's requirement: the new picture must be free for anyone to use for anything. Use CC0 or public domain only, from Wikimedia Commons, and record the source page and licence in the repo.
- Not changed yet. A Commons API search filtered to CC0/public domain returns candidates (for example `File:Tawny owl in rain.jpg`, `File:Eagle Owl Portrait.jpg`, listed as CC0, not yet viewed). Check by eye that it is clearly an owl, in landscape, then reinstall and confirm with the owner.
- The scripts need UTF-8 output on this PC (`python -X utf8`).

**Still for the owner to test on the phone:** every sound, swiping both ways, menu (Settings, About, Rank Us), double back to exit, sound stopping on app switch.

**Asked the owner, no answer yet (step 3):** is there a Play Console developer account (personal or organization), and is the app already listed?

`master` still holds the 2016 version.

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
- Unknown whether the app was ever published; check Play Console. versionCode is 103 (2016 version was 102).
- Open: picture and sound licences (some pictures came from Wikipedia, no attribution in the app), store listing assets, privacy policy, adaptive launcher icon.
