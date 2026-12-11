package com.northstar.player.benchmark

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout

/**
 * Engine-neutral contract used only by the debug benchmark harness.
 * Adapters must report measured engine callbacks; missing callbacks are not zero.
 */
data class BenchmarkMediaSource(val uri: String, val displayName: String)
data class BenchmarkPrepareResult(val firstFrameMs: Long?, val firstAudioMs: Long?)
data class BenchmarkSeekResult(val responseMs: Long, val landedPositionMs: Long)
data class BenchmarkRuntimeMetrics(
    val memoryMb: Double? = null,
    val batteryDropPercent: Double? = null
)

interface PlaybackBenchmarkAdapter {
    val engine: BenchmarkEngine
    suspend fun open(source: BenchmarkMediaSource): PlaybackBenchmarkSession
}

interface PlaybackBenchmarkSession {
    suspend fun prepare(): BenchmarkPrepareResult
    suspend fun playFor(durationMs: Long): Long
    suspend fun seekTo(positionMs: Long): BenchmarkSeekResult
    suspend fun runtimeMetrics(): BenchmarkRuntimeMetrics

    /** Release player, surfaces, listeners and temporary resources. */
    suspend fun close()
}

data class BenchmarkRunResult(
    val observation: BenchmarkObservation,
    val failedStage: String? = null
)

/**
 * Runs one controlled open -> prepare -> playback -> seek -> close pass.
 * Track/subtitle and lifecycle suites can be added on this same contract.
 */
class PlaybackBenchmarkRunner(
    private val operationTimeoutMs: Long = 30_000,
    private val seekToleranceMs: Long = 2_000
) {
    suspend fun runBasicCase(
        adapter: PlaybackBenchmarkAdapter,
        caseId: String,
        source: BenchmarkMediaSource,
        playbackDurationMs: Long,
        seekPositionMs: Long
    ): BenchmarkRunResult {
        require(PlaybackBenchmarkCatalog.caseById(caseId) != null) { "Unknown benchmark case: $caseId" }
        require(source.uri.isNotBlank()) { "A non-empty media URI is required" }
        require(source.displayName.isNotBlank()) { "A display name is required" }
        require(playbackDurationMs > 0L) { "Playback duration must be positive" }
        require(seekPositionMs >= 0L) { "Seek position cannot be negative" }
        require(operationTimeoutMs > 0L) { "Operation timeout must be positive" }
        require(seekToleranceMs >= 0L) { "Seek tolerance cannot be negative" }

        var session: PlaybackBenchmarkSession? = null
        var firstFrameMs: Long? = null
        var firstAudioMs: Long? = null
        var actualPlaybackMs: Long? = null
        var seekResponseMs: Long? = null
        var metrics = BenchmarkRuntimeMetrics()
        var failedStage: String? = null
        var failureMessage: String? = null

        try {
            failedStage = "open"
            val openedSession = withTimeout(operationTimeoutMs) { adapter.open(source) }
            session = openedSession

            failedStage = "prepare"
            val prepared = withTimeout(operationTimeoutMs) { openedSession.prepare() }
            firstFrameMs = prepared.firstFrameMs
            firstAudioMs = prepared.firstAudioMs
            if (firstFrameMs == null) {
                throw IllegalStateException("The adapter did not report a first video frame")
            }
            if (firstFrameMs < 0L || (firstAudioMs != null && firstAudioMs < 0L)) {
                throw IllegalStateException("The adapter reported a negative startup time")
            }

            failedStage = "play"
            actualPlaybackMs = withTimeout(operationTimeoutMs) { openedSession.playFor(playbackDurationMs) }
            if (actualPlaybackMs <= 0L) {
                throw IllegalStateException("No positive playback duration was observed")
            }

            failedStage = "seek"
            val seek = withTimeout(operationTimeoutMs) { openedSession.seekTo(seekPositionMs) }
            seekResponseMs = seek.responseMs
            if (seek.responseMs < 0L || seek.landedPositionMs < 0L) {
                throw IllegalStateException("The adapter reported an invalid seek measurement")
            }
            val seekError = kotlin.math.abs(seek.landedPositionMs - seekPositionMs)
            if (seekError > seekToleranceMs) {
                throw IllegalStateException(
                    "Seek landed ${seekError}ms from the requested position (tolerance ${seekToleranceMs}ms)"
                )
            }

            failedStage = "metrics"
            metrics = withTimeout(operationTimeoutMs) { openedSession.runtimeMetrics() }
            if (metrics.memoryMb != null && (!metrics.memoryMb.isFinite() || metrics.memoryMb < 0.0)) {
                throw IllegalStateException("The adapter reported invalid memory usage")
            }
            if (metrics.batteryDropPercent != null &&
                (!metrics.batteryDropPercent.isFinite() || metrics.batteryDropPercent !in 0.0..100.0)
            ) {
                throw IllegalStateException("The adapter reported invalid battery usage")
            }
            failedStage = null
        } catch (timeout: TimeoutCancellationException) {
            failureMessage = timeout.message ?: "Benchmark operation timed out"
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (error: Exception) {
            failureMessage = error.message ?: error::class.java.simpleName
        } finally {
            val closingSession = session
            if (closingSession != null) {
                try {
                    withContext(NonCancellable) {
                        withTimeout(operationTimeoutMs) { closingSession.close() }
                    }
                } catch (closeError: Exception) {
                    if (failureMessage == null) {
                        failedStage = "close"
                        failureMessage = closeError.message ?: closeError::class.java.simpleName
                    } else {
                        failureMessage = "$failureMessage; close failed: ${closeError.message ?: closeError::class.java.simpleName}"
                    }
                }
            }
        }

        val passed = failureMessage == null && actualPlaybackMs != null && actualPlaybackMs > 0L
        val observation = BenchmarkObservation(
            engine = adapter.engine,
            caseId = caseId,
            outcome = if (passed) BenchmarkOutcome.PASS else BenchmarkOutcome.FAIL,
            firstFrameMs = firstFrameMs,
            firstAudioMs = firstAudioMs,
            seekResponseMs = seekResponseMs,
            playbackDurationMs = actualPlaybackMs,
            memoryMb = metrics.memoryMb,
            batteryDropPercent = metrics.batteryDropPercent,
            fileDetails = source.displayName,
            notes = failureMessage.orEmpty()
        )
        return BenchmarkRunResult(observation, failedStage)
    }
}
