# Starwake

A top-down space shooter that runs in any web browser. The whole game is one file, `index.html`. There's nothing to install: download it and double-click it.

App #1 of **THE 50 Apps**.

## How to play

| Action | Keyboard | Mouse / touch |
|--------|----------|---------------|
| Fly    | Arrow keys or WASD | Drag on the playfield |
| Fire   | Hold Space or J | Fires while you drag |
| Auto-fire on/off | F | Pause menu |
| Sound on/off | M | Pause menu |
| Pause  | Esc or P | Pause button |

- **Waves:** enemies come in waves, and each wave is harder than the last.
- **Chapters:** 20 waves make a chapter. A mini-boss shows up every 5th wave, and a chapter boss on wave 20.
- **Eras:** beating a chapter boss unlocks the next chapter, and the whole game changes to a new visual era. There are 5 eras: Vector, Pixel, Poly, Neon and Prism.
- **Power-ups:** extra guns (spread), double and triple shot, rapid fire, shield, speed, and extra life.
- **High scores:** saved in your browser.

## Android app

The `apk/` folder holds the Android version, and so does every version on the **Releases** page (right-hand side of the repo page).

**To install it on your phone:**
1. On the phone, open this repo in the browser. Go to **Releases** and tap **Starwake-vN.apk** to download it, or copy the file from the `apk/` folder to the phone.
2. Open the downloaded file. If Android asks, allow your browser or file manager to **install unknown apps**.
3. Tap **Install**, then **Open**. If Google Play Protect warns about an unknown developer, tap **More details → Install anyway**. It warns because the app isn't from the Play Store.

The app runs fully offline: the game and its fonts are inside it. It's locked to portrait and full-screen. **Back** pauses the game, and pressing **Back** twice exits. A newer APK installs over the old one and keeps your high scores.

**How it's built:** `android/` is a small Android app that shows `index.html` full-screen. When a version tag such as `v10` is pushed, GitHub Actions builds the APK automatically (see `.github/workflows/android.yml`) and attaches it to that version's release. The signing key is private and never uploaded; `android/signing/README.md` explains how it reaches the build.

## Version history

Each version is a separate commit and has a tag (`v1`, `v2`, …). To see or download an older version on GitHub, click the branch menu, open the **Tags** tab, and choose one.

| Version | What changed |
|---------|--------------|
| v1 | First playable game: enemy waves, player shooting, multi-shot, shield and speed power-ups, lives, score, high-score board, pause menu, parallax starfield, muzzle flashes, keyboard and pointer controls |
| v2 | Graphics remade to look modern and futuristic |
| v3 | Chapters: each chapter gives the whole game a new UI/UX era (5 eras) |
| v4 | Colours reworked so enemy shots and bombs stand out clearly from the background stars |
| v5 | More generous rewards: gun boosts, double shot and triple shot drop more often |
| v6 | Chapters grow to 20 waves (100 waves in all), with a 3–5 second pause after each wave to collect rewards |
| v7 | Every chapter has its own boss designs |
| v8 | Locked chapters show a preview of their era on the title screen |
| v9 | Android app project added (its build settings didn't work yet, so there is no APK for this tag) |
| v10 | **Android app:** installable APK, offline, full-screen portrait. Same game as v8 |
