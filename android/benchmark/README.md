# Internal playback benchmark harness

This directory contains the first, debug-only benchmark harness layer.

- The candidate catalogue is in `android/app/src/debug/java/com/northstar/player/benchmark/PlaybackBenchmarkCatalog.kt`.
- Unit tests validate the test catalogue, candidate coverage, "not tested" semantics, measurement validation and CSV escaping.
- The initial candidate list is Media3, LibVLC and mpv. Media3 is the current app baseline; LibVLC and mpv are not integrated.
- The ten case IDs are defined once in code and match `PLAYER_ENGINE_BENCHMARK.md`.
- Result rows preserve missing values as blank. A missing value is not zero, and a `not_tested` row is never a pass.

## Important current limitation

This now includes a candidate-neutral runner contract and controlled basic-case orchestration (open, prepare, play, seek, metrics, close), plus fake-adapter unit tests. It still has **no concrete engine adapter**: it does not yet open real test media through Media3, LibVLC or mpv, and therefore produces no playback compatibility evidence. The next step is a debug-only Media3 adapter using the same interface, followed by a LibVLC adapter only after its exact artifact, ABI footprint and licensing/notice audit. Do not interpret the fake-adapter tests as playback compatibility evidence.

Keep this package debug-only. Do not add benchmark UI, candidate libraries, or benchmark-only permissions to the production/release app without a separate review.


## Media3 adapter — debug-only

- Concrete adapter: `android/app/src/debug/java/com/northstar/player/benchmark/Media3BenchmarkAdapter.kt`.
- Requires a visible `PlayerView` owned by the benchmark Activity and must be called from the main thread.
- Accepts only local `content://` and `file://` URIs; it does not fetch remote media.
- Uses Media3 analytics callbacks for first rendered video frame and first audio-position advancement. Audio startup is nullable (for silent/no-audio media) and uses a 1-second grace window after first frame.
- Measures wall-clock playback interval, verifies that media position advanced and the player is active at the end, records seek discontinuity response/landed timeline position, and samples process PSS memory.
- Battery delta is not currently measured. Seek response currently measures Media3's seek discontinuity callback, not the time to first decoded frame after seeking. The basic runner does not yet validate track switching, subtitle rendering, rotation, long-run thermal behavior or continuous stall rate.
- Runner and adapter are not yet connected to a benchmark screen or invoked against real media. The next step is a debug-only screen/driver and controlled device runs; no real playback compatibility result is available yet.
- Unit tests use fake adapters. Passing fake-adapter tests validates orchestration and cleanup only, not ExoPlayer decoder compatibility.

The adapter and runner are excluded from release source sets. The production dependency graph and manifest remain unchanged.
