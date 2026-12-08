# Northstar Player — Playback Engine Feasibility Review

**Review date:** 8 December 2026  
**Native branch reviewed:** `phase-0/release-signing`  
**Native source HEAD:** `c9e3fc5746480d06b17546a6c9573748bf03a259`  
**Decision status:** No engine selected. This is a documented feasibility screen, not playback compatibility evidence or legal advice.

## 1. Executive result

All three candidates remain technically possible, but their integration costs differ substantially.

- **Media3 ExoPlayer:** lowest integration risk because it is already the app's dependency and current baseline. Android's official documentation provides a `MediaSessionService` architecture for background playback and controller-driven UI. Its codec support depends partly on Android platform decoders, so format support must be measured on the Xiaomi 14 and against the fixed media corpus.
- **LibVLC:** the strongest practical alternative for broad local-file compatibility. VideoLAN publishes an Android `.aar` and documents LibVLC as an embeddable engine. The engine is described as LGPLv2, while the VLC for Android application is GPLv2-or-later. Exact artifact contents, bundled dependencies, notices and distribution obligations must be audited before adoption.
- **mpv/libmpv:** technically capable and actively maintained in the Android port, with hardware/software decoding, styled subtitles and a rich rendering stack. However, the mpv-android project explicitly says it is not an importable AAR. Reuse requires integrating its Kotlin/JNI/surface patterns and building native libraries. The exact libmpv/FFmpeg build configuration and license obligations need a separate audit.

**Recommended next move:** keep Media3 as the baseline, preserve LibVLC as the primary challenger, and keep mpv as a conditional challenger only if its subtitle/rendering capabilities are important enough to justify native build and maintenance work. Do not add either candidate dependency yet. Do not start a Media3-only production service before the comparison gate.

## 2. Candidate comparison

| Dimension | Media3 ExoPlayer | LibVLC | mpv/libmpv |
|---|---|---|---|
| Current app integration | Already included; current baseline | Not integrated | Not integrated |
| Android integration route | AndroidX Gradle artifacts | Official VideoLAN Android AAR | Native libmpv + JNI/Kotlin/surface integration |
| Background/session architecture | Official MediaSessionService path | Must design and validate app service/session bridge | Must design and validate app service/session bridge |
| Format strategy | Platform decoders plus Media3 extractors/renderers; device-dependent codec availability | Broad format/codec support advertised by VideoLAN; verify actual corpus | Broad FFmpeg/libmpv-based stack; verify actual corpus |
| Subtitle/rendering signal | Needs exact corpus validation, especially embedded/bitmap and ASS/SSA | Needs exact corpus validation | Android port documents libass styled subtitle support and secondary subtitles |
| Native build burden | Lowest | Low-to-medium if using official AAR; higher if custom build | Highest; native build is required |
| ABI/package footprint | Existing dependency footprint; measure final APK | Measure AAR native libraries and APK delta | Measure native libraries for shipped ABIs and APK delta |
| Licensing review | AndroidX / dependency notices still required | LGPL engine and full transitive dependency audit | Wrapper MIT does not settle bundled native library licensing; exact build flags and notices required |
| Main risk | Device decoder gaps and subtitle/container edge cases | Packaging size, legal notices and engine-specific service/control integration | Native toolchain, JNI lifecycle, ABI/package size, and licensing complexity |

## 3. Evidence and interpretation

### 3.1 Media3 ExoPlayer

- The app currently pins Media3 ExoPlayer/UI 1.11.1.
- Android's supported-formats documentation describes progressive container support and explains that codec/sample-format support is tied to the decoders available on the device, with optional extensions for additional formats. Therefore, a codec label such as HEVC is not a universal guarantee.
- Android documents `MediaSessionService` as the supported pattern for keeping a media session/player alive separately from the Activity, exposing it through a `MediaController`, and providing notification and playback-resumption integration.
- This is the smallest architectural step from the current source. It still requires custom Northstar UI, service ownership, queue, resume/history integration, lifecycle handling and real-file tests.

Official references:
- https://developer.android.com/media/media3/exoplayer
- https://developer.android.com/media/media3/exoplayer/supported-formats
- https://developer.android.com/media/media3/session/background-playback
- https://developer.android.com/jetpack/androidx/releases/media3

### 3.2 LibVLC

- VideoLAN's official Android repository says LibVLC is an Android library embedding VLC and that an Android `.aar` can be downloaded from Maven Central or built from source.
- The same repository advertises wide format/codec/protocol support and lists ABI build options including ARM, ARM64, x86 and x86_64.
- VideoLAN distinguishes the VLC for Android application's GPLv2-or-later license from the LibVLC engine's LGPLv2 license. Do not infer that the complete dependency graph is cleared merely because the engine is LGPL: inspect the exact AAR release, included native components, transitive notices and obligations for the way Northstar links and distributes it.
- An AAR makes initial integration more straightforward than mpv, but it does not eliminate the need for a custom Northstar controller/service architecture or device testing.

Official references:
- https://github.com/videolan/vlc-android
- https://search.maven.org/artifact/org.videolan.android/libvlc-all
- https://code.videolan.org/videolan/libvlc-android-samples

### 3.3 mpv/libmpv

- The mpv-android project documents hardware/software decoding, libass styled subtitles, secondary subtitles, background playback and PiP.
- Its README explicitly says mpv-android is **not** an AAR or importable library. It points integrators to `MPVLib`, `BaseMPVView` and native JNI code as implementation references.
- Its build documentation says the native parts are separate from Gradle and are required; the documented build process supports Linux and macOS, not Windows/WSL. Its scripts build and package native components for multiple Android ABIs.
- The Android wrapper repository carries an MIT license, but that alone does not establish the license of the libmpv/FFmpeg/native binaries distributed with a chosen build. A project issue discussion explains that build options can change LGPL/GPL implications and recommends legal review before product use. Treat exact build configuration, component licenses and source-offer/notice obligations as a hard gate.
- The Android port is active, but integrating its native build and lifecycle into Northstar would create the largest maintenance burden of these three candidates.

References:
- https://github.com/mpv-android/mpv-android
- https://github.com/mpv-android/mpv-android/tree/master/buildscripts
- https://github.com/mpv-android/mpv-android/issues/189
- https://github.com/mpv-android/mpv-android/releases

## 4. Constraints for the Northstar decision

1. Test the same approved local files, URIs and playback actions across all candidates.
2. Keep the Xiaomi 14 as the required real-device target. CI/emulator results are not a substitute.
3. Evaluate V01–V10 from `PLAYER_ENGINE_BENCHMARK.md`, including MKV, HEVC, multiple audio tracks, embedded/external subtitles, long playback, orientation and persisted SAF URI.
4. Record actual first-frame/audio start, seek response/accuracy, sync, subtitle discovery/rendering, crashes/stalls, memory, battery, thermal state and APK size.
5. Use equivalent device/thermal conditions and repeat inconsistent cases.
6. Validate service/session lifecycle, notification/media controls, queue, resume and Activity recreation with the same product-level acceptance tests.
7. Do not adopt a candidate until exact artifact version, ABI coverage, minSdk/targetSdk compatibility, dependency footprint and license/notice obligations are documented.
8. Preserve local-first privacy, package ID/signing identity, custom Northstar UI and the one-coordinated-release policy.

## 5. Decision gates still open

- [ ] Obtain the exact V01–V10 files from the user's real library or mark unavailable samples NOT TESTED.
- [ ] Confirm the actual Xiaomi 14 Android build and ABI from device information.
- [ ] Run Media3 baseline playback tests.
- [ ] Build a LibVLC proof-of-integration in a non-production benchmark variant; measure APK/native size and URI/subtitle/track behavior.
- [ ] Only if justified, prepare an mpv/libmpv feasibility spike that builds a pinned, auditable native configuration and proves surface lifecycle/SAF URI handling.
- [ ] Complete dependency/license/notice review for whichever candidate is selected.
- [ ] Record weighted comparison and explicit acceptance of any unsupported format limitations.

## 6. Current engineering recommendation (not final selection)

Keep Media3 as the current baseline because it minimizes integration risk and already exists in the app. LibVLC is the most valuable next comparison candidate because VideoLAN provides an Android AAR and targets broad local-media compatibility. mpv remains a valid specialist candidate, but should not be integrated unless the corpus exposes a meaningful capability gap or its subtitle/rendering advantages justify a native build pipeline and licensing audit.

No engine has passed the playback corpus yet. No candidate dependency, manifest entry, production playback code or APK distribution was added by this review.
