package com.northstar.player.benchmark

import android.content.Context
import android.net.Uri
import android.os.Debug
import android.os.Looper
import android.os.SystemClock
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.analytics.AnalyticsListener
import androidx.media3.ui.PlayerView
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

/**
 * Debug-only Media3 adapter. Requires a visible PlayerView hosted by the
 * benchmark Activity so first-frame timing represents a real rendered frame.
 * All Player/PlayerView operations must run on the main thread.
 */
@OptIn(UnstableApi::class)
class Media3BenchmarkAdapter(
    context: Context,
    private val playerView: PlayerView,
    private val audioStartGraceMs: Long = 1_000
) : PlaybackBenchmarkAdapter {
    private val appContext = context.applicationContext

    init {
        require(audioStartGraceMs >= 0L) { "audioStartGraceMs cannot be negative" }
    }

    override val engine: BenchmarkEngine = BenchmarkEngine.MEDIA3

    override suspend fun open(source: BenchmarkMediaSource): PlaybackBenchmarkSession {
        checkMainThread()
        val uri = Uri.parse(source.uri)
        require(uri.scheme == "content" || uri.scheme == "file") {
            "Unsupported media URI scheme: ${uri.scheme}"
        }
        check(playerView.player == null) { "PlayerView already has an attached player" }
        val player = ExoPlayer.Builder(appContext).build()
        playerView.useController = false
        playerView.player = player
        return Media3BenchmarkSession(player, playerView, uri, audioStartGraceMs)
    }

    private fun checkMainThread() {
        check(Looper.myLooper() == Looper.getMainLooper()) {
            "Media3 benchmark adapter must be called from the main thread"
        }
    }
}

@OptIn(UnstableApi::class)
private class Media3BenchmarkSession(
    private val player: ExoPlayer,
    private val playerView: PlayerView,
    private val uri: Uri,
    private val audioStartGraceMs: Long
) : PlaybackBenchmarkSession {
    private var startedAtElapsedMs: Long? = null
    private var closed = false
    private val firstFrame = CompletableDeferred<Long>()
    private val firstAudio = CompletableDeferred<Long>()

    private val analyticsListener = object : AnalyticsListener {
        override fun onRenderedFirstFrame(
            eventTime: AnalyticsListener.EventTime,
            output: Any,
            renderTimeMs: Long
        ) {
            val start = startedAtElapsedMs ?: return
            if (!firstFrame.isCompleted) firstFrame.complete((SystemClock.elapsedRealtime() - start).coerceAtLeast(0L))
        }

        override fun onAudioPositionAdvancing(
            eventTime: AnalyticsListener.EventTime,
            playoutStartSystemTimeMs: Long
        ) {
            val start = startedAtElapsedMs ?: return
            if (!firstAudio.isCompleted) {
                firstAudio.complete((SystemClock.elapsedRealtime() - start).coerceAtLeast(0L))
            }
        }
    }

    private val playerListener = object : Player.Listener {
        override fun onPlayerError(error: PlaybackException) {
            if (!firstFrame.isCompleted) firstFrame.completeExceptionally(error)
            if (!firstAudio.isCompleted) firstAudio.completeExceptionally(error)
        }
    }

    init {
        checkMainThread()
        player.addAnalyticsListener(analyticsListener)
        player.addListener(playerListener)
    }

    override suspend fun prepare(): BenchmarkPrepareResult {
        checkMainThread()
        check(!closed) { "Benchmark session is closed" }
        startedAtElapsedMs = SystemClock.elapsedRealtime()
        player.setMediaItem(MediaItem.fromUri(uri))
        player.playWhenReady = true
        player.prepare()

        val frameMs = firstFrame.await()
        val audioMs = withTimeoutOrNull(audioStartGraceMs) { firstAudio.await() }
        return BenchmarkPrepareResult(firstFrameMs = frameMs, firstAudioMs = audioMs)
    }

    override suspend fun playFor(durationMs: Long): Long {
        checkMainThread()
        check(!closed) { "Benchmark session is closed" }
        require(durationMs > 0L) { "Playback duration must be positive" }
        val started = SystemClock.elapsedRealtime()
        val initialPosition = player.currentPosition
        var elapsed = 0L
        while (elapsed < durationMs) {
            delay(minOf(100L, durationMs - elapsed))
            player.playerError?.let { throw it }
            elapsed = SystemClock.elapsedRealtime() - started
            if (player.playbackState == Player.STATE_ENDED) break
        }
        val advanced = player.currentPosition - initialPosition
        if (advanced <= 0L) throw IllegalStateException("Media position did not advance during playback")
        if (!player.isPlaying && player.playbackState != Player.STATE_ENDED) {
            throw IllegalStateException("Player was not actively playing at the end of the measurement")
        }
        return elapsed.coerceAtLeast(1L)
    }

    override suspend fun seekTo(positionMs: Long): BenchmarkSeekResult {
        checkMainThread()
        check(!closed) { "Benchmark session is closed" }
        require(positionMs >= 0L) { "Seek position cannot be negative" }

        return suspendCancellableCoroutine { continuation ->
            val requestStarted = SystemClock.elapsedRealtime()
            val listener = object : Player.Listener {
                override fun onPositionDiscontinuity(
                    oldPosition: Player.PositionInfo,
                    newPosition: Player.PositionInfo,
                    reason: Int
                ) {
                    if (reason != Player.DISCONTINUITY_REASON_SEEK || continuation.isCompleted) return
                    player.removeListener(this)
                    continuation.resume(
                        BenchmarkSeekResult(
                            responseMs = (SystemClock.elapsedRealtime() - requestStarted).coerceAtLeast(0L),
                            landedPositionMs = newPosition.positionMs
                        )
                    )
                }

                override fun onPlayerError(error: PlaybackException) {
                    if (continuation.isCompleted) return
                    player.removeListener(this)
                    continuation.resumeWithException(error)
                }
            }
            player.addListener(listener)
            continuation.invokeOnCancellation { player.removeListener(listener) }
            player.seekTo(positionMs)
        }
    }

    override suspend fun runtimeMetrics(): BenchmarkRuntimeMetrics {
        checkMainThread()
        check(!closed) { "Benchmark session is closed" }
        return BenchmarkRuntimeMetrics(memoryMb = Debug.getPss() / 1024.0)
    }

    override suspend fun close() {
        checkMainThread()
        if (closed) return
        closed = true
        player.removeAnalyticsListener(analyticsListener)
        player.removeListener(playerListener)
        if (playerView.player === player) playerView.player = null
        player.release()
    }

    private fun checkMainThread() {
        check(Looper.myLooper() == Looper.getMainLooper()) {
            "Media3 benchmark session must be used from the main thread"
        }
    }
}
