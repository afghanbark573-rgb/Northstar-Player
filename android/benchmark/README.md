# Internal playback benchmark harness

This directory contains the debug-only playback benchmark harness.

- Candidate catalogue: `android/app/src/debug/java/com/northstar/player/benchmark/PlaybackBenchmarkCatalog.kt`.
- Candidate-neutral runner: `PlaybackBenchmarkRunner.kt`.
- Media3 adapter: `Media3BenchmarkAdapter.kt`.
- Manual driver screen: `PlaybackBenchmarkActivity.kt`.
- The candidate list is Media3, LibVLC and mpv. Media3 is the current app baseline; LibVLC and mpv are not integrated.
- The ten case IDs are defined once in code and match `PLAYER_ENGINE_BENCHMARK.md`.
- Result rows preserve missing values as blank. A missing value is not zero, and a `not_tested` row is never a pass.

## Running the debug-only Media3 driver

1. Install/run a **debug build only**. The benchmark screen is registered only in `src/debug/AndroidManifest.xml`; it is not an exported activity.
2. Launch the separate **Playback benchmark (debug)** app icon. It is a second launcher entry supplied only by the debug manifest; it does not add a menu item or screen to the production app.
3. Choose a local video through the system document picker. The driver attempts to persist the read grant; if the provider does not support persistable grants, the URI can still be used for the current Activity session.
4. Select the matching V01, V02 or V03 corpus case. The driver does not inspect or verify the file's codec/container; the case assignment is a manual assertion.
5. Set a seek target that is within the file duration, then run. Each pass plays for five seconds, seeks, samples process PSS, and releases the player.
6. Export the collected rows as CSV using the system document picker.

The Activity is exposed as a second launcher icon only in debug builds. It is not registered in the main manifest and is absent from release builds. No new runtime permission is added; file access is mediated by the system picker.

## Measurement boundaries

- First-frame time is measured from the adapter's start marker to Media3's rendered-first-frame callback.
- First-audio time is nullable and is based on Media3 audio-position advancement, with a one-second grace window after first frame.
- Playback duration is wall-clock time; the adapter also checks that media position advanced and playback remained active (or reached end-of-file).
- Seek response is measured to Media3's seek discontinuity callback and includes the reported landed timeline position. It is **not** time-to-first-decoded-frame after seeking.
- Memory is process PSS at the end of the pass. Battery delta is not measured.
- The basic suite does not yet test track switching, subtitle rendering, rotation, long-run thermal behavior or continuous stall rate.

Fake-adapter unit tests validate orchestration and cleanup only. They are not playback compatibility evidence. CI compilation does not establish decoder compatibility on a physical device. Run controlled V01–V03 tests on the Xiaomi 14 before drawing conclusions.

## Candidate status and safety

- Media3 is the only concrete adapter at present.
- LibVLC remains blocked pending a pinned artifact audit covering actual AAR contents, ABI footprint, dependency tree, notices and LGPL obligations.
- mpv remains conditional pending a justified need and a separate native integration/licensing assessment.
- No candidate engine has been selected.
- Keep all benchmark classes and the Activity debug-only. Do not add benchmark UI, candidate libraries, or benchmark-only permissions to production/release.
- No APK distribution is authorized by this harness work.
