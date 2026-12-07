package com.northstar.player.benchmark

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PlaybackBenchmarkCatalogTest {
    @Test
    fun catalogContainsAllThreeCandidatesAndTenStableCases() {
        assertEquals(
            setOf("media3", "libvlc", "mpv"),
            PlaybackBenchmarkCatalog.engines.map { it.id }.toSet()
        )
        assertEquals(10, PlaybackBenchmarkCatalog.cases.size)
        assertEquals(
            setOf("V01", "V02", "V03", "V04", "V05", "V06", "V07", "V08", "V09", "V10"),
            PlaybackBenchmarkCatalog.cases.map { it.id }.toSet()
        )
    }

    @Test
    fun requiredCoverageIncludesEveryRequiredCaseForEveryCandidate() {
        val expected = PlaybackBenchmarkCatalog.engines.size *
            PlaybackBenchmarkCatalog.cases.count { it.required }
        assertEquals(expected, PlaybackBenchmarkCatalog.requiredCoverage().size)
        assertFalse(PlaybackBenchmarkCatalog.requiredCoverage().any { it.second == "V06" })
    }

    @Test
    fun onlyMedia3IsMarkedAsCurrentlyIntegrated() {
        assertEquals(
            setOf("media3"),
            PlaybackBenchmarkCatalog.engines.filter { it.currentAppBaseline }.map { it.id }.toSet()
        )
    }

    @Test
    fun notTestedIsNotAZeroOrSuccessfulMeasurement() {
        val observation = BenchmarkObservation(
            engine = BenchmarkEngine.LIBVLC,
            caseId = "V01"
        )
        assertTrue(observation.validationErrors().isEmpty())
        assertEquals(BenchmarkOutcome.NOT_TESTED, observation.outcome)
        assertEquals(null, observation.firstFrameMs)
    }

    @Test
    fun passRequiresPlaybackDurationAndRejectsNegativeMetrics() {
        val missingDuration = BenchmarkObservation(
            engine = BenchmarkEngine.MEDIA3,
            caseId = "V01",
            outcome = BenchmarkOutcome.PASS
        )
        assertTrue(missingDuration.validationErrors().contains("A PASS requires a recorded playback duration"))

        val negativeTiming = BenchmarkObservation(
            engine = BenchmarkEngine.MEDIA3,
            caseId = "V01",
            outcome = BenchmarkOutcome.FAIL,
            firstFrameMs = -1
        )
        assertTrue(negativeTiming.validationErrors().contains("Timing measurements cannot be negative"))
    }

    @Test
    fun csvEscapesCommasQuotesAndNewlines() {
        val observation = BenchmarkObservation(
            engine = BenchmarkEngine.MEDIA3,
            caseId = "V01",
            outcome = BenchmarkOutcome.FAIL,
            playbackDurationMs = 30_000,
            notes = "Decoder failed, message: \"unsupported\"\nsecond line"
        )
        val csv = PlaybackBenchmarkCsv.encode(listOf(observation))
        assertTrue(csv.contains("\"Decoder failed, message: \"\"unsupported\"\"\nsecond line\""))
        assertTrue(csv.startsWith("engine,case_id,outcome,"))
    }
}
