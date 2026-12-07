# Northstar Player — Playback Engine Benchmark Protocol

**Status:** Prepared for internal engineering use; no engine selected.
**Date:** 7 December 2026
**Native branch:** `phase-0/release-signing`
**Product authority:** `NORTHSTAR_PRODUCT_SPEC.md`
**Implementation authority:** `NORTHSTAR_IMPLEMENTATION_PLAN.md`

## 1. Purpose and decision boundary

Select the playback engine for Northstar's one coordinated product release using repeatable evidence, not assumptions or a single successful sample.

Candidates:
- AndroidX Media3 ExoPlayer (current dependency/candidate).
- LibVLC.
- mpv.

This protocol does not select a winner, change dependencies, or authorize an APK release. The current implementation is only a baseline: `MainActivity.kt` creates an ExoPlayer directly, attaches a stock `PlayerView`, starts playback, pauses in `onStop()`, and releases it when the Activity is destroyed. There is no playback service/session or integrated resume/history flow yet.

## 2. Test environment

Run each candidate against the same files and equivalent settings. Record:
- Device model, Android version/build, available storage, battery level, thermal state and whether the device is charging.
- App/build SHA, engine/library version, decoder configuration and relevant permissions.
- File identity (format, container, video/audio codec, resolution, frame rate, bitrate, audio channels, subtitle type, file size and duration).
- Whether the path is local MediaStore, SAF/document-provider, or external USB/SD.
- Test date and any device temperature/battery observations available.

The Xiaomi 14 is the required user-device acceptance target. Emulator/CI results are useful for reproducible regression tests but cannot substitute for Xiaomi 14 measurements.

## 3. Representative media corpus

Use a fixed, user-approved set of real files. Do not invent compatibility claims from file extensions alone.

| ID | Sample to include | Required observations |
|---|---|---|
| V01 | MP4, H.264 video, AAC audio | Open, startup, seek, audio/video sync |
| V02 | MKV, H.264 video, AAC audio | Container compatibility, seek stability |
| V03 | MKV, HEVC video, common audio track | Decoder availability, playback stability |
| V04 | MKV with multiple audio tracks | Track discovery and switching |
| V05 | MKV with embedded SRT or ASS/SSA subtitles | Subtitle discovery, rendering, timing |
| V06 | MKV with bitmap subtitles (PGS/VobSub), if present in the user's library | Actual support; do not infer from text subtitle results |
| V07 | Video with external SRT subtitle | Picker/access, loading, timing, track selection |
| V08 | Long-duration high-bitrate file | Sustained playback, memory, heat, battery |
| V09 | Portrait video and rotated metadata sample | Orientation and aspect-ratio correctness |
| V10 | A file opened from a user-granted SAF tree | URI access, persisted grant and reopen behavior |

If a sample type is not present in the user's real collection, mark it **not tested** rather than fabricating a result. Keep exact test files unchanged across candidates.

## 4. Test procedure

For every sample and engine:

1. Open from the library and from a persisted SAF location where applicable.
2. Record time from tap to first visible frame and audible output.
3. Play for at least five minutes; for the long-playback sample, run a longer controlled session and record its duration.
4. Seek to early, middle and late positions; check actual landing point and audio/video synchronization.
5. Pause, resume, background/foreground, rotate, and return to the player.
6. Enumerate audio/subtitle tracks and switch between available tracks.
7. Load the matching external subtitle where applicable; check timing and rendering.
8. Reopen the same file after leaving the player and after an Activity recreation.
9. Record crashes, stalls, decoder errors, black frames, missing audio, subtitle problems and recovery behavior.
10. Repeat any inconsistent result at least twice before classifying it.

Do not test all engines sequentially under different thermal/battery conditions and compare those numbers as if they were equivalent. Alternate candidate order or allow the device to return to a comparable thermal state.

## 5. Measurements and evidence

Record raw observations, not just pass/fail:
- Open success and time-to-first-frame.
- Seek response and landing accuracy.
- Audio/video sync and playback smoothness.
- Subtitle format, discovery, rendering, timing and track-switch outcome.
- Long-playback stability and any playback errors.
- Peak/steady memory where measurable.
- Battery percentage change and thermal observations under comparable conditions.
- APK/app size and dependency footprint.
- Integration effort, custom-UI control surface, service/session support, maintenance activity, compatibility constraints and licensing obligations.

A feature not exercised is **not tested**. A format that plays on one Android device does not establish universal device support.

## 6. Decision rules

Apply hard gates before weighted preference:
1. No unresolved data-loss, security, or app-stability issue.
2. All user-required formats and playback behaviors represented in the approved corpus must be supported to an acceptable level, or the limitation must be explicitly documented and accepted.
3. Must support the approved custom player UI and service-backed playback lifecycle (Headphone Mode, PiP, notification/media session, queue and resume).
4. Must be maintainable, legally distributable, and compatible with the project's minSdk/targetSdk constraints.

After hard gates, compare compatibility, reliability, startup/seeking, subtitles/tracks, memory/battery/heat, package size, integration complexity, maintenance and licensing. Document trade-offs and the reason for selection. Do not choose based on one codec, one benchmark score, or library popularity alone.

## 7. Architecture constraints after selection

- Keep playback ownership outside Activity/view lifetime.
- UI communicates through a playback controller/repository boundary; the service/session owns active playback.
- Preserve playback across Activity recreation and supported navigation.
- Implement the approved session-only Headphone Mode; it resets off on a new app launch.
- Dedicated PiP remains available regardless of automatic Home-button PiP setting.
- Queue order is captured from the active folder, Files Only list, or search result context.
- Resume/history are persisted through Room; private playback must never enter public history.
- Custom Northstar controls must not expose the engine's generic stock UI as the final player.
- Keep an engine adapter boundary where practical so engine-specific APIs do not spread through screens.

## 8. Current baseline and next action

The live source at the 7 December 2026 checkpoint has Media3 ExoPlayer 1.11.1 and Media3 UI 1.11.1 dependencies. `MainActivity.kt` directly creates and owns the ExoPlayer and stock `PlayerView`; the Activity pauses playback in `onStop()` and releases it on destruction. No playback service/session, custom control layer, or progress integration is present in that Activity.

Next internal work should be a bounded candidate-feasibility/benchmark implementation plan, then the repeatable comparison. Do not begin a Media3-only service implementation or declare Media3 final until the benchmark gate is addressed. Do not distribute an intermediate APK. The final engine and service must be integrated with the remaining approved product areas for the single coordinated release.

## 9. Release and continuity safeguards

- Preserve application ID `com.northstar.player` and the permanent signing certificate.
- Never commit keystore bytes, passwords, tokens, or private media.
- No automatic cloud upload.
- Keep the AMOLED black-and-white design and exactly three Library modes.
- CI/emulator success does not prove Xiaomi 14 acceptance.
- Do not deliver or publish a partial feature release.
