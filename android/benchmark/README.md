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
