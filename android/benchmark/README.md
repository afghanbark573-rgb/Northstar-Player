# Internal playback benchmark harness

This directory contains the first, debug-only benchmark harness layer.

- The candidate catalogue is in `android/app/src/debug/java/com/northstar/player/benchmark/PlaybackBenchmarkCatalog.kt`.
- Unit tests validate the test catalogue, candidate coverage, "not tested" semantics, measurement validation and CSV escaping.
- The initial candidate list is Media3, LibVLC and mpv. Media3 is the current app baseline; LibVLC and mpv are not integrated.
- The ten case IDs are defined once in code and match `PLAYER_ENGINE_BENCHMARK.md`.
- Result rows preserve missing values as blank. A missing value is not zero, and a `not_tested` row is never a pass.

## Important current limitation

This is the catalog and result-ledger foundation, **not yet an automated playback runner**. It does not yet open test media, instrument first-frame/seek timings, or execute LibVLC/mpv. Those adapters must be added only after dependency/licensing/ABI feasibility has been reviewed and the candidate-neutral test interface is agreed. Do not interpret these tests as playback compatibility evidence.

Keep this package debug-only. Do not add benchmark UI, candidate libraries, or benchmark-only permissions to the production/release app without a separate review.
