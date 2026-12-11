package com.northstar.player.benchmark

import kotlinx.coroutines.async
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PlaybackBenchmarkRunnerTest {
    @Test
    fun successfulRunCapturesMetricsAndAlwaysClosesSession() = runBlocking {
        val session = FakeSession()
        val result = PlaybackBenchmarkRunner().runBasicCase(
            adapter = FakeAdapter(session),
            caseId = "V01",
            source = BenchmarkMediaSource("content://test/video/1", "sample.mp4"),
            playbackDurationMs = 5_000,
            seekPositionMs = 2_000
        )

        assertEquals(BenchmarkOutcome.PASS, result.observation.outcome)
        assertEquals(120L, result.observation.firstFrameMs)
        assertEquals(160L, result.observation.firstAudioMs)
        assertEquals(85L, result.observation.seekResponseMs)
        assertEquals(5_000L, result.observation.playbackDurationMs)
        assertEquals(42.0, result.observation.memoryMb!!, 0.0)
        assertTrue(session.closed)
        assertNull(result.failedStage)
        assertTrue(result.observation.validationErrors().isEmpty())
    }

    @Test
    fun inaccurateSeekFailsAndStillClosesSession() = runBlocking {
        val session = FakeSession(
            seekResult = BenchmarkSeekResult(responseMs = 100, landedPositionMs = 9_500)
        )
        val result = PlaybackBenchmarkRunner(seekToleranceMs = 500).runBasicCase(
            adapter = FakeAdapter(session),
            caseId = "V02",
            source = BenchmarkMediaSource("content://test/video/2", "sample.mkv"),
            playbackDurationMs = 2_000,
            seekPositionMs = 2_000
        )

        assertEquals(BenchmarkOutcome.FAIL, result.observation.outcome)
        assertEquals("seek", result.failedStage)
        assertTrue(result.observation.notes.contains("Seek landed"))
        assertTrue(session.closed)
    }

    @Test
    fun openFailureIsRecordedWithoutInventingMeasurements() = runBlocking {
        val result = PlaybackBenchmarkRunner().runBasicCase(
            adapter = FakeAdapter(openFailure = IllegalStateException("URI permission revoked")),
            caseId = "V10",
            source = BenchmarkMediaSource("content://test/video/10", "saf-video.mp4"),
            playbackDurationMs = 1_000,
            seekPositionMs = 500
        )

        assertEquals(BenchmarkOutcome.FAIL, result.observation.outcome)
        assertEquals("open", result.failedStage)
        assertEquals(null, result.observation.firstFrameMs)
        assertEquals(null, result.observation.playbackDurationMs)
        assertTrue(result.observation.notes.contains("permission revoked"))
        assertTrue(result.observation.validationErrors().isEmpty())
    }

    @Test
    fun cancellationStillClosesAnOpenedSession() = runBlocking {
        val session = FakeSession(playDelayMs = 5_000)
        val task = async {
            PlaybackBenchmarkRunner().runBasicCase(
                adapter = FakeAdapter(session),
                caseId = "V01",
                source = BenchmarkMediaSource("content://test/video/1", "sample.mp4"),
                playbackDurationMs = 5_000,
                seekPositionMs = 2_000
            )
        }

        delay(50)
        task.cancelAndJoin()
        assertTrue(session.closed)
    }

    @Test
    fun missingFirstFrameCannotBeReportedAsPass() = runBlocking {
        val session = FakeSession(prepareResult = BenchmarkPrepareResult(null, null))
        val result = PlaybackBenchmarkRunner().runBasicCase(
            adapter = FakeAdapter(session),
            caseId = "V03",
            source = BenchmarkMediaSource("content://test/video/3", "hevc.mkv"),
            playbackDurationMs = 1_000,
            seekPositionMs = 500
        )

        assertEquals(BenchmarkOutcome.FAIL, result.observation.outcome)
        assertEquals("prepare", result.failedStage)
        assertFalse(result.observation.notes.isBlank())
        assertTrue(session.closed)
    }

    private class FakeAdapter(
        private val session: FakeSession? = null,
        private val openFailure: Exception? = null
    ) : PlaybackBenchmarkAdapter {
        override val engine = BenchmarkEngine.MEDIA3

        override suspend fun open(source: BenchmarkMediaSource): PlaybackBenchmarkSession {
            openFailure?.let { throw it }
            return requireNotNull(session)
        }
    }

    private class FakeSession(
        private val prepareResult: BenchmarkPrepareResult = BenchmarkPrepareResult(120, 160),
        private val seekResult: BenchmarkSeekResult = BenchmarkSeekResult(85, 2_050),
        private val playDelayMs: Long = 0
    ) : PlaybackBenchmarkSession {
        var closed = false
            private set

        override suspend fun prepare() = prepareResult
        override suspend fun playFor(durationMs: Long): Long {
            if (playDelayMs > 0) delay(playDelayMs)
            return durationMs
        }
        override suspend fun seekTo(positionMs: Long) = seekResult
        override suspend fun runtimeMetrics() = BenchmarkRuntimeMetrics(memoryMb = 42.0)
        override suspend fun close() {
            closed = true
        }
    }
}
