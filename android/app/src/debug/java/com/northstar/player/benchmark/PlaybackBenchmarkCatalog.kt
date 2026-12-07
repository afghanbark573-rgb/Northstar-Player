package com.northstar.player.benchmark

/**
 * Debug-only, data-driven protocol for comparing playback engines.
 *
 * This catalog deliberately does not choose an engine or add candidate dependencies. The Media3 flag identifies the existing app baseline, not a completed automated benchmark adapter.
 * Keep benchmark fixtures and result capture separate from production playback code.
 */
enum class BenchmarkEngine(
    val id: String,
    val displayName: String,
    val currentAppBaseline: Boolean
) {
    MEDIA3("media3", "AndroidX Media3 ExoPlayer", true),
    LIBVLC("libvlc", "LibVLC", false),
    MPV("mpv", "mpv", false)
}

enum class BenchmarkOutcome(val csvValue: String) {
    NOT_TESTED("not_tested"),
    PASS("pass"),
    FAIL("fail"),
    BLOCKED("blocked"),
    NOT_APPLICABLE("not_applicable")
}

data class BenchmarkCase(
    val id: String,
    val title: String,
    val required: Boolean,
    val observations: List<String>
)

object PlaybackBenchmarkCatalog {
    val engines = BenchmarkEngine.entries.toList()

    val cases = listOf(
        BenchmarkCase("V01", "MP4 H.264 + AAC", true, listOf("open", "first frame", "audio", "seek", "sync")),
        BenchmarkCase("V02", "MKV H.264 + AAC", true, listOf("container open", "first frame", "audio", "seek")),
        BenchmarkCase("V03", "MKV HEVC + common audio", true, listOf("decoder availability", "stability", "seek")),
        BenchmarkCase("V04", "Multiple audio tracks", true, listOf("track discovery", "track switching", "audio continuity")),
        BenchmarkCase("V05", "Embedded text subtitles (SRT/ASS/SSA)", true, listOf("discovery", "rendering", "timing", "track switching")),
        BenchmarkCase("V06", "Bitmap subtitles (PGS/VobSub)", false, listOf("discovery", "rendering", "timing")),
        BenchmarkCase("V07", "External SRT subtitle", true, listOf("SAF/picker access", "load", "rendering", "timing")),
        BenchmarkCase("V08", "Long high-bitrate playback", true, listOf("sustained playback", "memory", "heat", "battery", "stability")),
        BenchmarkCase("V09", "Portrait video and rotation metadata", true, listOf("orientation", "aspect ratio", "rotation", "return to playback")),
        BenchmarkCase("V10", "Persisted SAF document URI", true, listOf("open", "seek", "reopen after Activity recreation", "grant persistence"))
    )

    fun caseById(id: String): BenchmarkCase? = cases.firstOrNull { it.id == id }

    fun requiredCoverage(): Set<Pair<BenchmarkEngine, String>> =
        engines.flatMap { engine ->
            cases.filter { it.required }.map { testCase -> engine to testCase.id }
        }.toSet()
}

/**
 * A single manual or automated observation. Null metrics mean "not measured";
 * they must never be interpreted as zero or as a successful result.
 */
data class BenchmarkObservation(
    val engine: BenchmarkEngine,
    val caseId: String,
    val outcome: BenchmarkOutcome = BenchmarkOutcome.NOT_TESTED,
    val firstFrameMs: Long? = null,
    val firstAudioMs: Long? = null,
    val seekResponseMs: Long? = null,
    val playbackDurationMs: Long? = null,
    val memoryMb: Double? = null,
    val batteryDropPercent: Double? = null,
    val thermalNotes: String = "",
    val deviceAndOs: String = "",
    val buildOrLibraryVersion: String = "",
    val fileDetails: String = "",
    val notes: String = ""
) {
    fun validationErrors(): List<String> = buildList {
        if (PlaybackBenchmarkCatalog.caseById(caseId) == null) add("Unknown test case: $caseId")
        listOfNotNull(firstFrameMs, firstAudioMs, seekResponseMs, playbackDurationMs)
            .filter { it < 0L }
            .takeIf { it.isNotEmpty() }
            ?.let { add("Timing measurements cannot be negative") }
        if (memoryMb != null && (!memoryMb.isFinite() || memoryMb < 0.0)) {
            add("memoryMb must be finite and non-negative")
        }
        if (batteryDropPercent != null &&
            (!batteryDropPercent.isFinite() || batteryDropPercent < 0.0 || batteryDropPercent > 100.0)
        ) {
            add("batteryDropPercent must be between 0 and 100")
        }
        if (outcome == BenchmarkOutcome.PASS && playbackDurationMs == null) {
            add("A PASS requires a recorded playback duration")
        }
        if (outcome == BenchmarkOutcome.NOT_TESTED &&
            listOf(firstFrameMs, firstAudioMs, seekResponseMs, playbackDurationMs, memoryMb, batteryDropPercent).any { it != null }
        ) {
            add("NOT_TESTED observations cannot contain measured metrics")
        }
    }

    fun toCsvRow(): List<String> = listOf(
        engine.id,
        caseId,
        outcome.csvValue,
        firstFrameMs.toCsvCell(),
        firstAudioMs.toCsvCell(),
        seekResponseMs.toCsvCell(),
        playbackDurationMs.toCsvCell(),
        memoryMb.toCsvCell(),
        batteryDropPercent.toCsvCell(),
        thermalNotes,
        deviceAndOs,
        buildOrLibraryVersion,
        fileDetails,
        notes
    )
}

object PlaybackBenchmarkCsv {
    val header = listOf(
        "engine",
        "case_id",
        "outcome",
        "first_frame_ms",
        "first_audio_ms",
        "seek_response_ms",
        "playback_duration_ms",
        "memory_mb",
        "battery_drop_percent",
        "thermal_notes",
        "device_and_os",
        "build_or_library_version",
        "file_details",
        "notes"
    )

    fun encode(rows: List<BenchmarkObservation>): String =
        (listOf(header) + rows.map { it.toCsvRow() })
            .joinToString(separator = "\n") { row -> row.joinToString(",") { it.csvEscape() } }

    private fun String.csvEscape(): String =
        if (any { it == ',' || it == '"' || it == '\n' || it == '\r' }) {
            "\"" + replace("\"", "\"\"") + "\""
        } else this

}

private fun Long?.toCsvCell(): String = this?.toString().orEmpty()
private fun Double?.toCsvCell(): String = this?.toString().orEmpty()
