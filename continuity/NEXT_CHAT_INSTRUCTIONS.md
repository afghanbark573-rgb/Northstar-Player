# Next-chat instructions — Northstar Player

1. Read the latest **CURRENT CHECKPOINT UPDATE — 24 NOVEMBER 2026** section at the end of [MASTER_CONTINUATION_PACK.md](MASTER_CONTINUATION_PACK.md), then read the historical decisions above it.
2. Inspect the live native branch `phase-0/release-signing`, current HEAD, recent commits, `PROJECT_STATUS.md`, source tree and workflow. The pack is a handover, not proof that GitHub has not changed.
3. First poll CI run [#56 / 45411300973](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45411300973) for exact commit `07b96f31a4cbab9cfcad1e0ccfa4f81232142960`. At the last checkpoint it was still running Android instrumentation. Do not claim the SAF integration test passed until the final debug job and both instrumentation tests are confirmed.
4. If run #56 fails, inspect its diagnostics artifact, test report, XML/textproto and logcat before making another code change. Identify the exact cause; do not speculate or change production SAF code without evidence.
5. If run #56 passes, update native `PROJECT_STATUS.md` and this continuity archive with exact results. Then resume Library Browser folder metadata aggregation/sorting and regression tests: source separation, nested descendants, empty folders, unknown dates, equal tie-breaks, root mode, path normalization and video sorting.
6. Keep physical USB/SD provider behavior, Android picker/persisted-grant lifecycle, Xiaomi 14 acceptance and signed install-over-existing upgrade test as separate outstanding gates until actually tested.
7. Preserve all eight approved product areas, AMOLED black-and-white design, exactly three library modes, package/signing identity, local-first privacy and one coordinated public release. Never distribute intermediate APKs.
8. Do not mix the `main` web prototype branch with native development. Before coding, state Main Quest, bundled Side Quests, affected files, risks, acceptance criteria and regression tests.
9. At each major milestone and before a new chat, update native `PROJECT_STATUS.md` plus this branch's master pack and changelog. Keep verified CI evidence separate from device acceptance.


## Latest restart instruction — 24 November 2026, after run #56 diagnosis
1. Inspect the live native branch `phase-0/release-signing` and confirm the latest HEAD. Source correction: `3ae4586c6c0753b48001bde8ca2a61fb3c6bba0b`.
2. Poll the CI run triggered by that commit. Verify the tested SHA, job conclusions, and that both Room migration and SAF DocumentsProvider instrumentation tests actually ran and passed.
3. Run #56 (`45411300973`) is conclusively failed: the app process crashed before tests started because the debug test DocumentsProvider lacked `android:permission="android.permission.MANAGE_DOCUMENTS"`. This was fixed in the source commit above. Do not misstate run #56 as a production SAF failure.
4. If the new run fails, inspect diagnostics and exact exception before changing code. If it passes, update native status and continuity files with evidence, then resume Library Browser folder metadata aggregation/sorting and regression tests.
5. Do not begin Library Browser work before the SAF instrumentation gate is resolved. Keep physical USB/SD provider behavior, actual picker/persisted-grant lifecycle, Xiaomi 14 acceptance and signed install-over-existing upgrade testing as separate outstanding gates.
6. Preserve all eight approved product areas as one coordinated public release; no intermediate APK distribution. Preserve package/signing identity, AMOLED black-and-white direction, three library modes and local-first privacy.
7. After each successful engineering milestone, update native `PROJECT_STATUS.md` plus this continuity master pack, changelog and restart instructions before starting the next milestone. Record failed attempts with exact evidence too.


### Current in-progress CI — run #57
- Poll [run #57 / 45441499513](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45441499513), which tests exact source commit `3ae4586c6c0753b48001bde8ca2a61fb3c6bba0b`.
- Last known state: debug and release jobs in progress; instrumentation pending. Do not infer a pass from the manifest change or from a successful release build alone.


## Latest restart instruction — 24 November 2026, after run #57 diagnosis
1. Inspect live native branch `phase-0/release-signing` and confirm current HEAD. The latest source correction is `35bd3cd64ff9ecf7d5269e591dd69c54d5aa4ee4`.
2. Poll the CI run triggered by that commit. Confirm exact tested SHA, all job conclusions, and both instrumentation test counts/results.
3. Run #57 (`45441499513`) failed after both tests executed: Room migration passed 1/1; SAF provider integration failed 1/1 with `SecurityException: Document nested-parent is not a descendant of test-root`. The in-memory debug test provider lacked `isChildDocument`; the fix implements ancestor-chain checks. Do not mislabel this as a production SAF defect.
4. Unit tests/debug build and signed release build/signature verification passed in run #57. Still do not distribute intermediate APKs.
5. If the new CI run fails, inspect report/XML/textproto/logcat and exact exception before changing source. If both instrumentation tests pass, update native status and continuity docs, then resume Library Browser metadata aggregation/sorting and its regression suite.
6. Do not begin Library Browser work before SAF instrumentation passes. Physical USB/SD provider behavior, actual picker/persisted-grant lifecycle, Xiaomi 14 acceptance and signed install-over-existing upgrade remain separate unverified gates.
7. Preserve all eight approved product areas as one coordinated public release; preserve package/signing identity, AMOLED black-and-white direction, exactly three library modes and local-first privacy.
8. After each successful engineering milestone, update native `PROJECT_STATUS.md` plus continuity master pack, changelog and restart instructions before starting the next milestone. Record failures with exact evidence.


## Current CI — run #58
- Poll [45444674837](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45444674837), exact source commit `35bd3cd64ff9ecf7d5269e591dd69c54d5aa4ee4`.
- At last check, unit/debug build and signed release build were still running; instrumentation had not started. Verify the SAF integration test and Room migration test results before proceeding.
- Run #57 diagnosis and source correction are in the latest checkpoint section above.


## Current restart checkpoint — 24 November 2026 (chat-independent)
1. Treat GitHub as the durable project memory; old chats are not required. Read [README](README.md), then the final dated checkpoint in [MASTER_CONTINUATION_PACK.md](MASTER_CONTINUATION_PACK.md) and this file.
2. Inspect live native branch `phase-0/release-signing`, continuity branch `continuity/master-pack`, current HEADs, product spec, implementation plan and `PROJECT_STATUS.md`. Do not assume the archive proves current GitHub state.
3. Poll [CI run #58 / 45444674837](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45444674837), exact source SHA `35bd3cd64ff9ecf7d5269e591dd69c54d5aa4ee4`. Unit tests/debug APK build passed; signed release build and signature verification passed; Room migration and SAF DocumentsProvider instrumentation was still running at last poll. Verify exact final job conclusions and test counts.
4. If run #58 fails, inspect report/XML/textproto/logcat diagnostics before source edits. If it passes, update native status and all continuity files with exact evidence, then begin Library Browser folder metadata aggregation/sorting and its defined regression suite.
5. Do not begin Library Browser milestone before SAF instrumentation passes. Physical USB/SD behavior, actual picker/persisted-grant lifecycle, Xiaomi 14 acceptance and signed install-over-existing upgrade remain separate device gates.
6. Preserve eight approved product areas as one coordinated release; AMOLED black-and-white direction; exactly three library modes; local-first privacy; package/signing identity; no intermediate APK distribution.
7. Before coding, state Main Quest, bundled Side Quests, affected files, risks, acceptance criteria and regression tests. After each successful milestone update native `PROJECT_STATUS.md` and continuity master pack/changelog/README/next-chat instructions. Record failures with evidence.
8. Never store secrets or keystore bytes in tracked files. Never claim device testing that the user has not performed.

Standard restart phrase: **“Let's continue the Northstar Player project from the last checkpoint.”**

 
## Latest restart instruction — 25 November 2026, after CI run #58
1. Read the latest checkpoint at the end of `MASTER_CONTINUATION_PACK.md`; historical run #58 pending statements above are superseded.
2. Inspect live native and continuity branch heads before coding. Native status was updated after the verified CI result.
3. Run #58 / [45444674837](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45444674837) tested exact source `35bd3cd64ff9ecf7d5269e591dd69c54d5aa4ee4` and completed success. Instrumentation diagnostics show 2/2 passed, 0 failures/errors/skips: Room migration and nested SAF DocumentsProvider integration. Signed release build and signature verification passed.
4. The emulator SAF/Room CI gate is closed. Do not confuse this with physical USB/SD, actual picker/persisted-grant lifecycle, Xiaomi 14 acceptance or signed install-over-existing device verification; all remain outstanding.
5. Next planned internal milestone: Library Browser folder metadata aggregation/sorting. Re-inspect current code and plan first; define Main Quest, bundled Side Quests, files, risks, acceptance criteria and tests before edits. Preserve three modes, hierarchy/empty folders, source separation, unknown-date behavior and deterministic tie-breaks.
6. No intermediate APK distribution. Eight product areas remain one coordinated public release. Preserve package ID/signing identity and local-first privacy.
7. After every milestone update native `PROJECT_STATUS.md` and all four continuity records before proceeding.


## Latest restart instruction — 25 November 2026, after Library Browser CI run #60
1. Confirm native HEAD is `9b84ea24a1f11671aca54c10a339dc161307473d` or inspect whatever newer commit is now current.
2. CI [run #60 / 45479496288](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45479496288) passed on exact source SHA above. Unit tests/debug build, emulator instrumentation (2/2; Room migration and nested SAF integration), signed release build and signature verification all passed. Read the latest dated checkpoint in `MASTER_CONTINUATION_PACK.md` for artifact IDs/digests.
3. Library Browser metadata aggregation and deterministic sorting is complete for that tested commit. It preserves three modes, normalized folder paths, source separation, unknown-date ordering and deterministic tie-breaks.
4. Re-inspect live product spec, implementation plan, `PROJECT_STATUS.md`, source and branch heads before choosing the next internal task. Candidate broader Library/Storage work includes background/incremental MediaStore scanning, permission-scope/reselection behavior, SAF persisted-grant lifecycle/revocation, and folder hierarchy integration; establish what is already implemented before selecting.
5. Before coding, state Main Quest, bundled Side Quests, exact files, risks, acceptance criteria and regression tests. No casual Room schema changes.
6. Keep real USB/SD provider behavior, actual picker/persisted-grant lifecycle, Xiaomi 14 acceptance and signed install-over-existing upgrade as outstanding device gates until physically verified.
7. Preserve local-first privacy, package ID `com.northstar.player`, permanent signing identity, all eight approved product areas as one coordinated public release, and no intermediate APK distribution.
8. After each successful milestone, update native `PROJECT_STATUS.md` and all four continuity records before moving on. Never put signing secrets or keystore bytes in tracked docs.


## Latest restart instruction — 25 November 2026, after Folder NEW-state CI run #68
1. Confirm native HEAD is `d00f920399d699981532985c5e07a9c4b23035fe` or inspect any newer commit.
2. CI [run #68 / 45483698896](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45483698896) passed on exact source SHA above. Unit tests/debug build, emulator instrumentation (2/2), signed release build and signature verification passed. Diagnostics artifact ID `14964397667`; release artifact ID `14963031377`.
3. Folder NEW-state lifecycle is implemented using existing discovery/acknowledgement columns, with shared MediaStore/SAF discovery logic, folder-open acknowledgement and regression coverage. No schema migration was added.
4. Read the latest dated checkpoint in the master pack. Re-inspect live product spec, implementation plan, `PROJECT_STATUS.md`, and source before selecting the next internal task. Pull-to-refresh and the Private Library long-pull shortcut are distinct approved behaviors; authentication must remain mandatory. Also check remaining scanning, permission and SAF grant lifecycle gaps.
5. Before coding, declare Main Quest, bundled Side Quests, exact files, risks, acceptance criteria and regression tests. No casual Room schema changes.
6. Physical USB/SD, real picker/persisted-grant lifecycle, Xiaomi 14 acceptance and signed install-over-existing remain unverified device gates. No intermediate APK distribution; all eight product areas remain one coordinated public release.
7. After each successful milestone, update native `PROJECT_STATUS.md` and all four continuity records before proceeding. Never include signing secrets or keystore bytes.


## Latest restart instruction — 26 November 2026, after pull-to-refresh CI run #74

1. Confirm native branch `phase-0/release-signing` and inspect live HEAD; tested source commit is `7925d39b466897c23b74d76c9a8f08112185ec68`.
2. CI [run #74 / 45494565813](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45494565813) completed success on retry attempt 2. Unit tests/debug build, emulator instrumentation (2/2), signed release build and signature verification passed.
3. Pull-to-refresh target selection has four passing JVM tests. Instrumentation diagnostics artifact `15089184886` confirms Room migration and nested SAF provider integration, 2 passed / 0 failed / 0 errors / 0 skipped. Debug artifact `15089374232`; Room schema artifact `15090132138`; signed release artifact `14967587841` (release job passed in original attempt and was retained during retry).
4. Read the latest dated checkpoint in `MASTER_CONTINUATION_PACK.md` and native `PROJECT_STATUS.md`. Inspect the current product spec, implementation plan, source and live branch heads before choosing the next internal task.
5. Pull-to-refresh milestone is CI-verified. Do not confuse CI with Xiaomi 14/physical-device acceptance. Outstanding device gates: physical USB/SD providers, actual picker/persisted-grant lifecycle, Xiaomi 14 acceptance, signed install-over-existing upgrade, and manual pull gesture behavior.
6. Ordinary pull-to-refresh is separate from the Private Library pull-past-threshold-and-hold shortcut. Private Library must always require authentication; do not implement or describe any authentication bypass.
7. Before next coding milestone, declare Main Quest, bundled Side Quests, exact files, risks, acceptance criteria and regression tests. No casual Room schema changes.
8. Preserve local-first privacy, package ID `com.northstar.player`, permanent signing identity, AMOLED black-and-white direction, exactly three library modes, all eight approved product areas as one coordinated public release, and no intermediate APK distribution.
9. After each successful milestone, update native `PROJECT_STATUS.md` and all four continuity records before proceeding. Never include signing secrets or keystore bytes.



## Latest restart instruction — 26 November 2026, after MediaStore reconciliation CI run #45764030633

1. Confirm native HEAD and inspect the live branch; this checkpoint tests exact source SHA `87183de1d23ebede848d6c59eae9106358e9093e`.
2. Workflow [#45764030633](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45764030633) completed success. JVM unit tests/debug build, emulator instrumentation (4/4; 0 failures/errors/skips), signed release build and `apksigner` verification passed.
3. Instrumentation XML confirms: `mediaStoreSnapshotPublicationHidesMissingRowsWithoutDeletingTheirMetadata`; `abandonedMediaStoreStageCanBeDiscardedWithoutChangingVisibleSnapshot`; `migrationFromV1PreservesLibraryAndCreatesIsolatedStagingTable`; `createsAndListsDirectoryInsideNestedDocumentProviderFolder`. Diagnostics artifact ID `15092115234`, ZIP SHA-256 `f032950c5600d4ebe966aa9e6f3418ad8b20de1f8e5b696fe3c3a4c748ed05d1`.
4. Release artifact ID `15091590357`, ZIP SHA-256 `f5589bc6578fb8aae8c39699b15d674e9520a1387090e51a1d3cf615ea0aafff`; extracted APK SHA-256 `b35e9a7cf6fa1d3e18c890e5086d6c76bb9b05ec334d63954a2c92135a558c56`. Debug artifact ID `15092045614`; Room schema artifact ID `15092055600`.
5. The milestone implements permission-aware full/partial/denied reconciliation, atomic staging/publication, preservation of historical metadata on missing/denied media, stale MediaStore folder deactivation with identity retention, and permission checks on callback/app foreground. No Room schema migration; SAF remains isolated.
6. Re-read current product spec, implementation plan, native status and live source before choosing the next task. Explicitly map background/incremental scan work, SAF grant/revocation lifecycle and hierarchy integration to actual code; do not assume gaps.
7. Keep USB/SD provider behavior, real picker/persisted-grant lifecycle, Xiaomi 14 acceptance, signed install-over-existing and manual pull gesture as unverified device gates until physically tested. CI is not device acceptance.
8. Preserve local-first privacy, package ID/signing identity, AMOLED black-and-white direction, exactly three library modes, all eight approved product areas as one coordinated public release, and no intermediate APK distribution. Before coding, state Main Quest, bundled Side Quests, files, risks, acceptance criteria and tests. No casual Room schema changes.




## Latest restart instruction — 26 November 2026, after SAF grant reconciliation CI run #97
1. Confirm native branch HEAD is `e37544cd19294774846e19dbd72657cb4307d7d4` or inspect any newer commit. Check live continuity branch HEAD as well.
2. CI [run #97 / 45775813217](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45775813217) completed success on exact source SHA `e37544cd19294774846e19dbd72657cb4307d7d4`. Both jobs passed: JVM unit tests/debug build, emulator instrumentation, signed release build and `apksigner` verification.
3. Diagnostics artifact `15096549503` confirms 4 instrumentation tests passed / 0 failures / 0 errors / 0 skipped. The four SAF reconciliation policy JVM tests also passed in `:app:testDebugUnitTest`.
4. Release artifact `15096530730`; ZIP SHA-256 `7efceb79324d0d250afc019f1dcd1f4d932d6ff49a8b7414b3dd9dd33328fe01`; extracted APK SHA-256 `3c714faaadfa1ffd73aa9b004dba6569b6ba64f1cdd5ddf8a2cd260c0232bfb2`. Debug artifact `15096619296`; Room schema artifact `15097206733`. No Room schema migration was introduced.
5. SAF grant lifecycle reconciliation is CI-verified: unreachable/revoked grants mark sources unavailable while preserving historical metadata; newly reachable grants trigger a rescan; continuously available grants are not recursively rescanned by periodic/foreground reconciliation.
6. Physical USB/SD provider behavior, actual picker/persisted-grant lifecycle, Xiaomi 14 acceptance, signed install-over-existing and manual pull/Private Library long-pull behavior remain unverified device gates. Do not claim device acceptance. No APK distributed.
7. Before selecting the next task, inspect the live product spec, integrated implementation plan, native source/status, and both branch heads. Declare Main Quest, bundled Side Quests, files, risks, acceptance criteria and regression tests before coding.
8. Preserve package ID `com.northstar.player`, permanent signing identity, local-first privacy, AMOLED black-and-white direction, exactly three library modes, all eight product areas as one coordinated public release, and no intermediate APK distribution. No casual Room schema changes.


---

## HISTORICAL RESTART CHECKPOINT — 26 NOVEMBER 2026 — INCREMENTAL MEDIASTORE CI PENDING AT THE TIME (SUPERSEDED BY VERIFIED RESTART INSTRUCTION BELOW)

1. Read the latest checkpoint in `MASTER_CONTINUATION_PACK.md`.
2. Inspect live native branch `phase-0/release-signing`; current source commit at checkpoint is `49a73222f29b28fba8924210aef5a8b10fe17fdf`.
3. Poll CI [run #45782253016](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45782253016), which tests that exact SHA. At checkpoint time: unit tests/debug build passed; signed release build and `apksigner` verification passed; emulator database migration instrumentation remained in progress. Release artifact ID `15098767237`, ZIP SHA-256 `cf039350a15537da866882e36ec0ecb4c8e9fcc26456b328b78c07b0b404ad49`.
4. If CI fails, inspect logs and instrumentation diagnostics before edits. If it succeeds, inspect instrumentation XML/HTML, download and inspect Room schema v3, and check in exact schema v2 and v3 snapshots. Then update native `PROJECT_STATUS.md` and all continuity records with verified evidence.
5. Incremental scanning uses MediaStore version/generation checkpoints and atomic staged delta publication. Full scans are fallback for older API, partial permissions, version/checkpoint changes, generation rollback, and forced reconciliation. Manual refresh and the 12-hour periodic worker force full snapshots.
6. Important: incremental generation queries do not generically track deletions. Complete manual and 12-hour periodic full snapshots detect deletions; do not claim immediate deletion detection.
7. Keep SAF isolated. Preserve package ID/signing identity, local-first privacy, AMOLED black-and-white design, exactly three library modes, eight-area coordinated public release, and no intermediate APK distribution.
8. Physical USB/SD, real picker/persisted-grant lifecycle, Xiaomi 14 acceptance, signed install-over-existing, and manual pull gesture remain unverified device gates. No device acceptance claims.
9. Do not start the next milestone until this CI/schema verification and documentation update are complete. Never include signing secrets or keystore bytes.
## Latest restart instruction — 26 November 2026 — incremental MediaStore CI passed

1. Read the latest verified checkpoint in `MASTER_CONTINUATION_PACK.md` and native `PROJECT_STATUS.md`.
2. CI run [45782253016](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45782253016) passed on exact source SHA `49a73222f29b28fba8924210aef5a8b10fe17fdf`. Both debug and signed-release jobs passed. Emulator instrumentation XML: 5 tests, 0 failures, 0 errors, 0 skipped.
3. Next task: check in exact generated Room schema snapshots v2 and v3 under `android/app/schemas/com.northstar.player.core.database.NorthstarDatabase/`. Version 2 artifact ID `15097206733`; version 3 artifact ID `15099991005`. Both were downloaded and parsed; v3 adds nullable MediaStore version/generation checkpoint fields. Neither schema file is currently in the native repository. Do not reconstruct v2.
4. After schema check-in, verify live branch heads and update native status plus all four continuity records. Do not begin another engineering milestone before this housekeeping is complete.
5. Incremental generation scans do not generically detect deletions; full manual and 12-hour periodic scans reconcile deletions.
6. No APK was distributed. Physical USB/SD, actual picker/persisted-grant lifecycle, Xiaomi 14 acceptance, signed install-over-existing and manual pull gesture remain unverified device gates. Preserve all project guardrails and do not claim device acceptance.


## VERIFIED CHECKPOINT — 27 NOVEMBER 2026 — ROOM SCHEMA V2/V3 CHECK-IN COMPLETE

- Native branch: `phase-0/release-signing`.
- Generated Room schema snapshots are now committed under `android/app/schemas/com.northstar.player.core.database.NorthstarDatabase/`:
  - `2.json` — database version 2, identity hash `48608d98b3b10817ec5775638633296d`; source artifact ID `15097206733`, ZIP SHA-256 `890eaf76897b3ea5e926b684bfe5999db2ceca6c15165d2aa8f9d279873e5f97`; schema commit `4b61bf709e318eb45c30403aa2704c2b46fb1f6e`.
  - `3.json` — database version 3, identity hash `9a446e872052b86ac50b30160a496191`; source artifact ID `15099991005`, ZIP SHA-256 `f0e05b986fde24e0efab95f0cafe1518e4edd4cdb1bf639b6c6e368176bd03fb`; schema commit `19a4287a831599471be33b6e1b4f2573e76621c6`.
- Both committed JSON files were fetched back from GitHub and parsed. Each reports the expected database version, identity hash and nine entities. Version 2 `scan_states` has the original five fields; version 3 adds nullable `mediaStoreVersion` (TEXT) and `mediaStoreGeneration` (INTEGER). No historical v2 schema was regenerated from v3.
- The schema files were copied from their exact CI artifact JSON payloads; JSON formatting is compacted, but schema content/identity is retained. Artifact ZIP digests above identify the original CI evidence.
- CI remains the prior exact-source verification: Actions run [45782253016](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45782253016), source SHA `49a73222f29b28fba8924210aef5a8b10fe17fdf`; debug and signed-release jobs passed, with 5 emulator instrumentation tests passing (0 failures/errors/skips). The schema-only commits do not change application code and have not yet been independently rebuilt.
- Native branch head after schema check-in: `19a4287a831599471be33b6e1b4f2573e76621c6` before the status-document commit(s). Verify the live head again after documentation updates.
- Incremental MediaStore deltas upsert new/changed rows; generic deletions are reconciled by complete manual refresh and the 12-hour forced full scan. Do not imply immediate deletion detection.
- No APK was distributed. Physical USB/SD provider behavior, actual picker/persisted-grant lifecycle, Xiaomi 14 acceptance, signed install-over-existing, and manual pull/Private Library long-pull behavior remain unverified device gates.
- No new engineering milestone has been started. Next: inspect the current product spec, integrated implementation plan and native source/branch heads, then declare the next Main Quest, bundled Side Quests, files, risks, acceptance criteria and regression tests before coding.

### Preserved product and release guardrails
Package/application ID `com.northstar.player`; preserve permanent signing identity; local-first with no automatic cloud upload; AMOLED black-and-white design; exactly three Library modes; all eight approved product areas ship together in one coordinated public release; no intermediate APK distribution; never commit signing secrets or keystore bytes.


## Restart instruction — 27 November 2026
1. Confirm both live branch heads before editing.
2. Schema v2/v3 check-in is complete. Fetch and parse `android/app/schemas/com.northstar.player.core.database.NorthstarDatabase/2.json` and `3.json`; do not recreate them.
3. Prior incremental MediaStore milestone is CI-verified on source SHA `49a73222f29b28fba8924210aef5a8b10fe17fdf`, run [45782253016](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45782253016), 5/5 instrumentation tests, debug and signed release jobs passed.
4. The schema commits are documentation/database-contract files only; they have not been independently rebuilt. Do not claim a new app-code CI run for them.
5. Inspect current product spec, implementation plan, actual source and live branch heads before choosing the next engineering milestone. Explicitly declare Main Quest, bundled Side Quests, files, risks, acceptance criteria and regression tests before coding.
6. Preserve incremental deletion limitation: manual full refresh and 12-hour forced full scan reconcile deletions.
7. Keep physical-device gates open until physically tested; no APK distribution. Preserve all package, signing, privacy, design, three-mode library and coordinated-release guardrails.


## IN-PROGRESS MILESTONE — 27 NOVEMBER 2026 — ASYNCHRONOUS LIBRARY THUMBNAILS

### Scope declared before implementation
- **Main Quest:** replace text-only video placeholders with real, asynchronously loaded video thumbnails in both List and Grid layouts.
- **Bundled Side Quests:** use the same loader for MediaStore and SAF content URIs; bound decode concurrency and memory use; cancel obsolete view-load requests during re-render and Activity destruction; keep thumbnail failure non-fatal with a neutral placeholder.
- **Files:** `android/app/src/main/java/com/northstar/player/data/library/VideoThumbnailLoader.kt`; `android/app/src/main/java/com/northstar/player/MainActivity.kt`.
- **Risks:** provider thumbnail support varies; SAF URIs can become unavailable; decoding must never run on the main thread; fast search/render changes must not leave stale images attached to the wrong row.
- **Acceptance criteria:** Android 10+ uses `ContentResolver.loadThumbnail`; Android 8/9 uses a MediaMetadataRetriever fallback; decode work is off-main-thread and limited to two concurrent operations; an 8 MB LRU cache bounds retained previews; both layouts display previews when providers can supply them; missing/unavailable thumbnails leave a safe placeholder; old requests are cancelled and cannot update a stale view.
- **Regression gates:** existing unit tests, debug build, emulator Room/SAF instrumentation, signed release build and `apksigner` verification. No Room schema change.

### Source and CI state
- Helper implementation commit: `0e25e7d1a24a439b9fe1423e5078fa9fd3d17837`.
- UI integration commit: `3cc1eee0290b6f7e486badefbfa5cbadb9c6ff43`.
- GitHub Actions run [45952500122](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45952500122) was triggered for exact source HEAD `3cc1eee0290b6f7e486badefbfa5cbadb9c6ff43`; at this checkpoint both debug and release jobs are still in progress. Do not claim build/test/signature success until the run completes and reports are inspected.
- No APK has been distributed. Physical-device acceptance remains outstanding.


## Thumbnail loader hardening — 27 November 2026

- Corrective source commit: `e7fa4077d9213b6e6fc8288a1529030cb8c7c251`. Android 10+ provider thumbnail calls now propagate coroutine cancellation to Android `CancellationSignal`; Android 8.1+ legacy extraction requests aspect-ratio-preserving scaled frames within 480×270, and Android 8.0 scales the extracted frame before caching.
- Existing limits remain: two concurrent decode operations and an 8 MB LRU cache; work stays off the main thread; both MediaStore and SAF URIs are supported; failed thumbnails remain non-fatal.
- Authoritative corrected-source CI: [run #116 / 45953446757](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45953446757), exact source SHA `e7fa4077d9213b6e6fc8288a1529030cb8c7c251`. At this update, debug unit-test/build and signed release build steps are still running. Await overall completion and inspect instrumentation diagnostics before marking CI verified.
- Earlier run #115 / 45952500122 is for pre-hardening source `3cc1eee0290b6f7e486badefbfa5cbadb9c6ff43`; release job succeeded and debug unit/build step passed, but migration instrumentation remains in progress. It does not certify the corrected source.
- No APK distribution. Device acceptance, including Xiaomi 14, actual MediaStore/SAF provider thumbnails, scrolling/memory performance, remains outstanding. Preserve one coordinated public release and all existing package, signing, privacy, three-mode Library and design guardrails.


### CI update — corrected thumbnail source, 27 November 2026

- Run #116 / `45953446757`, exact source `e7fa4077d9213b6e6fc8288a1529030cb8c7c251`: debug unit tests and debug APK compilation passed; emulator migration instrumentation remains in progress.
- Release keystore restoration passed, but `:app:assembleRelease` stopped at Maven dependency resolution after Maven Central returned HTTP 429 for `kotlinx-coroutines-android:1.10.2`. Signature verification and artifact upload were skipped. This is a transient external repository rate limit, not evidence of a source compile failure.
- GitHub would not rerun the failed release job while this workflow run was still active. Retry it after the run completes; do not claim CI green until the retry and instrumentation both pass.


### Corrected-source debug verification — 7 December 2026

- Run #116 / 45953446757 attempt 1 on exact source `e7fa4077d9213b6e6fc8288a1529030cb8c7c251`: debug unit tests/build passed and Room migration instrumentation passed **5/5, zero failed, zero skipped**. Diagnostics artifact ID `15177274942`.
- Initial release attempt hit Maven Central HTTP 429 while resolving `kotlinx-coroutines-android:1.10.2`, before APK packaging/signature verification. GitHub accepted a retry of only the failed release job; attempt 2 job ID `146748736294` is running. Await signed release build/signature verification and overall run success before closing CI.
- No APK distribution. Xiaomi 14, physical MediaStore/SAF behavior, and scrolling/memory performance remain device acceptance gates.


## Current restart gate — 7 December 2026

1. Start from native branch `phase-0/release-signing`, exact thumbnail source `e7fa4077d9213b6e6fc8288a1529030cb8c7c251`; inspect live branch heads and the product spec/implementation plan before coding.
2. Corrected-source CI run [#116 / 45953446757](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/45953446757) is completed successfully (attempt 2). Debug build/unit tests passed; Room migration instrumentation 5/5; release build, apksigner verification and artifact upload passed. Diagnostics artifact ID `15177274942`; signed release artifact ID `16076050554`.
3. Thumbnail milestone is CI-verified, not device-accepted. No APK has been distributed. Do not treat CI artifact as a user install package or send it to the user without an explicit release decision.
4. Remaining device gates: Xiaomi 14 thumbnail correctness/performance, physical MediaStore/SAF provider behavior, USB/SD, real picker/persisted-grant lifecycle, signed install-over-existing and manual Private Library long-pull. Preserve all product/release guardrails.
5. Before any new coding, declare the next Main Quest, bundled Side Quests, exact files, risks, acceptance criteria and regression tests. Do not start another milestone by assumption.


## Next engineering task — Player engine evaluation

- Read `PLAYER_ENGINE_BENCHMARK.md` on the native branch before touching playback code.
- Milestone 3 is next in the approved sequence: benchmark Media3, LibVLC and mpv, then select an engine; add a playback service/session, queue/context model, custom controls, gestures, tracks/subtitles, resume and history.
- Current source is still Activity-owned Media3 + stock PlayerView; Activity pauses in `onStop()` and releases on destruction. No final engine has been selected and no playback service/session is present.
- Do not begin a Media3-only service implementation or claim engine selection before the benchmark gate. No interim APK distribution; preserve one coordinated release and all identity/signing/privacy/design guardrails.


## PLAYBACK BENCHMARK HARNESS — 7 DECEMBER 2026

- Added debug-only candidate catalogue and measurement/CSV model: `android/app/src/debug/java/com/northstar/player/benchmark/PlaybackBenchmarkCatalog.kt`.
- Added unit tests: `android/app/src/test/java/com/northstar/player/benchmark/PlaybackBenchmarkCatalogTest.kt`. Tests cover the three candidate IDs, ten stable case IDs, required coverage, explicit not-tested semantics, validation and CSV escaping.
- Added `android/benchmark/README.md` and blank results ledger `android/benchmark/results-template.csv`.
- Candidates remain Media3, LibVLC and mpv. Media3 is only identified as the current app baseline; LibVLC/mpv are not integrated and no engine is selected.
- This is the catalog/results-ledger foundation, **not yet an automated playback runner**. It does not open sample files or measure first-frame/seek timing. Do not treat its unit tests as playback compatibility evidence.
- The latest source commit is `225672b877a7dea73999240c9f94676524691786`. CI run [47872981444](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/47872981444) is still in progress at the last check; debug unit/build and signed release build have not yet been confirmed. Several push-triggered runs are concurrently processing the successive commits. Do not call this harness CI-verified until the final-head run completes successfully.
- No production player code, dependencies, manifest permissions, package identity or signing configuration were changed. No APK was distributed.


## Latest restart instruction — 8 December 2026, after playback benchmark scaffold CI

1. Inspect live native branch `phase-0/release-signing` and continuity branch heads before making changes. Latest benchmark scaffold source SHA: `c9e3fc5746480d06b17546a6c9573748bf03a259`.
2. CI [run #47873461768](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/47873461768) passed on the exact source SHA. Debug unit tests/build passed; Room migration instrumentation 5/5 passed; signed release build and apksigner verification passed. Signer cert SHA-256 remains `4981c9419f200ec3f21b5b9ce2a23d7f98f054dfbf6d284b20899431ac60c8f5`; release artifact ID `16085495153` (CI-only; no distribution).
3. Read `PLAYER_ENGINE_BENCHMARK.md`, `PLAYER_ENGINE_FEASIBILITY.md`, `android/benchmark/README.md` and native `PROJECT_STATUS.md`. Benchmark scaffold is a debug-only catalogue/results ledger, not an automated runner.
4. No playback engine is selected. Media3 remains current baseline, LibVLC primary challenger, mpv conditional challenger. Do not add dependencies or implement production service code until the comparison and licensing gates are addressed.
5. Next task: design candidate-neutral benchmark runner/adapter contract and define how test-only adapters open identical local MediaStore/SAF URIs and report timing/errors. Then audit a pinned official LibVLC AAR, native ABI footprint, final APK size delta, and all dependency license/notice obligations before adding it.
6. Keep mpv out of integration until a demonstrated Media3/LibVLC gap or required styled-subtitle feature justifies JNI/native build complexity. Its Android port is not an importable AAR.
7. Xiaomi 14 playback corpus testing remains unverified. Physical USB/SD provider behavior, actual picker/persisted-grant lifecycle, signed install-over-existing and manual pull gesture remain separate device gates.
8. Preserve package ID/signing identity, local-first privacy, AMOLED black-and-white design, exactly three library modes, eight product areas as one coordinated release, and no intermediate APK distribution. Never claim device acceptance from CI.


## Latest restart instructions — 11 December 2026, Media3 benchmark adapter

1. Inspect live branch heads first. Latest native HEAD recorded: `cfa9a64ea5f062b8d6f9edafb324a8330dbe5d5a`.
2. Poll exact-head CI run [48754501617](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/48754501617). Also review URI-hardening run [48754481119](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/48754481119). Run [48753907979](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/48753907979) already showed debug unit/build and signed release/signature steps passed, but Room migration instrumentation was still pending at the checkpoint.
3. Read `PLAYER_ENGINE_BENCHMARK.md`, `PLAYER_ENGINE_FEASIBILITY.md`, `android/benchmark/README.md`, `PlaybackBenchmarkRunner.kt`, `Media3BenchmarkAdapter.kt`, `PlaybackBenchmarkRunnerTest.kt` and native `PROJECT_STATUS.md`.
4. The runner is debug-only and engine-neutral. Media3 adapter requires a visible `PlayerView`, main-thread calls, and local content/file URIs. Audio-start may be null; battery is not measured; seek timing is discontinuity response, not first post-seek frame. No real-media result exists.
5. Next task: after exact-head CI, create a minimal debug-only driver/screen or instrumentation fixture to select local corpus media and invoke the Media3 adapter. Add real playback measurements for V01–V03 first, with identical URI access and explicit NOT_TESTED for unavailable corpus files. Do not treat fake-adapter unit tests as decoder evidence.
6. Keep LibVLC as primary challenger but do not add dependency until exact AAR version, ABI contents, APK size delta, transitive components and license/notice obligations are audited. mpv stays conditional; no engine selection yet.
7. Preserve local-first privacy, package ID/signing identity, no intermediate APK distribution, exactly three Library modes, eight coordinated product areas and all outstanding USB/SD, SAF, install-over-existing and pull-gesture device gates.


### Commit-reference clarification — 11 December 2026
The 11 December status documentation update itself is native commit `88a8805c151b558a88d1d83e6c5485a058eab3c5`. It changes `PROJECT_STATUS.md` only; the latest Android source/documentation head remains `cfa9a64ea5f062b8d6f9edafb324a8330dbe5d5a`, validated by exact-head CI run [48754501617](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/48754501617), which was still running at this checkpoint.


## Latest restart instructions — 11 December 2026, debug Media3 driver CI passed

1. Inspect live native and continuity branch heads first. Native source/documentation HEAD is `e7d8184e87b558233ea96d3bc52a317cacd20827`; native `PROJECT_STATUS.md` was updated afterward in commit `cc89aa5456bf6579ac780042ea29a8364826612a`.
2. Exact-head CI [48755892926](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/48755892926) completed success on `e7d8184e87b558233ea96d3bc52a317cacd20827`: unit tests/debug APK passed; API 35 instrumentation 5/5 passed, 0 failures/skips; signed release build and apksigner verification passed. Certificate SHA-256 remains `4981c9419f200ec3f21b5b9ce2a23d7f98f054dfbf6d284b20899431ac60c8f5`.
3. Driver: `android/app/src/debug/java/com/northstar/player/benchmark/PlaybackBenchmarkActivity.kt`; debug launcher only; instructions in `android/benchmark/README.md`. It selects local video, manually assigns V01–V03, runs five seconds, seeks, samples PSS, and exports CSV. No codec/container verification is performed.
4. Do not claim actual playback compatibility: no real media has been run and no Xiaomi 14 acceptance exists. CI artifacts (diagnostics 16507582802, Room schema 16507329646, debug APK 16507229561, signed release APK 16507056535) are CI-only; do not distribute APKs.
5. Next gate: controlled Xiaomi 14 V01–V03 tests using the fixed corpus and the debug driver. Capture CSV plus device observations; mark unavailable files/metrics NOT TESTED. Validate local content URI and persisted/temporary grant behavior. Seek measurement is discontinuity callback latency, not first decoded frame; audio may be null; battery is not measured.
6. If real tests expose bugs or invalid metrics, fix the debug harness and rerun exact-head CI before V04–V10. Do not add LibVLC until pinned AAR/ABI/dependency/license audit is complete; mpv remains conditional; no engine selected.
7. Keep physical USB/SD, persisted SAF lifecycle, signed install-over-existing and Private Library long-pull separate. Preserve package/signing identity, local-first privacy, AMOLED monochrome design, three Library modes, eight-area coordinated release and no intermediate APK distribution.


## Follow-up CI gate — 11 December 2026, first-frame clock correction

1. Native source commit `ba14b2c67472eca4bac78d41f4ceeae50c0d4343` fixes first-frame latency to use monotonic elapsed time at callback arrival.
2. Poll workflow [48758479887](https://github.com/afghanbark573-rgb/Northstar-Player/actions/runs/48758479887) for exact commit `ba14b2c67472eca4bac78d41f4ceeae50c0d4343`. At checkpoint, debug unit/build was still running; release build failed before packaging due Maven Central HTTP 429 resolving coroutines.
3. Once the workflow completes, inspect debug tests/build and Room instrumentation. Retry only the failed release job if the failure remains the transient Maven 429. Confirm apksigner certificate SHA-256 remains `4981c9419f200ec3f21b5b9ce2a23d7f98f054dfbf6d284b20899431ac60c8f5`.
4. Do not mark the clock correction verified until all gates pass. No actual media or Xiaomi 14 test is claimed.
5. After CI passes, update native status and this archive, then proceed to the real V01–V03 device test gate. Do not distribute intermediate APKs.
