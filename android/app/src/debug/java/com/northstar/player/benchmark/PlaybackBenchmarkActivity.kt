package com.northstar.player.benchmark

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.lifecycleScope
import androidx.media3.ui.PlayerView
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/**
 * Manual debug-only driver for the Media3 benchmark adapter.
 *
 * Pick a local corpus file, identify its matching V01-V03 case, then run one
 * controlled pass. This screen is deliberately not present in release builds.
 */
class PlaybackBenchmarkActivity : ComponentActivity() {
    private lateinit var playerView: PlayerView
    private lateinit var caseSpinner: Spinner
    private lateinit var seekInput: EditText
    private lateinit var selectedFileText: TextView
    private lateinit var statusText: TextView
    private lateinit var runButton: Button
    private lateinit var exportButton: Button

    private var selectedUri: Uri? = null
    private var selectedName: String? = null
    private val observations = mutableListOf<BenchmarkObservation>()
    private var runJob: Job? = null

    private val openVideo = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) acceptSelectedDocument(uri)
    }

    private val createCsv = registerForActivityResult(ActivityResultContracts.CreateDocument("text/csv")) { uri ->
        if (uri != null) writeCsv(uri)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        buildScreen()
    }

    private fun buildScreen() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(12), dp(16), dp(16))
            setBackgroundColor(0xFF000000.toInt())
        }
        val scroll = ScrollView(this).apply {
            isFillViewport = true
            addView(root)
        }

        root.addView(TextView(this).apply {
            text = "Playback benchmark"
            textSize = 22f
            setTextColor(0xFFFFFFFF.toInt())
            setPadding(0, 0, 0, dp(8))
        })
        root.addView(TextView(this).apply {
            text = "Debug-only Media3 baseline · local files only · no upload"
            textSize = 12f
            setTextColor(0xFFAAAAAA.toInt())
        })

        playerView = PlayerView(this).apply {
            useController = false
            setBackgroundColor(0xFF171717.toInt())
        }
        root.addView(playerView, LinearLayout.LayoutParams(-1, dp(220)).apply {
            topMargin = dp(12)
            bottomMargin = dp(12)
        })

        val pickButton = actionButton("Choose local video") {
            openVideo.launch(arrayOf("video/*"))
        }
        root.addView(pickButton)
        selectedFileText = bodyText("No video selected")
        root.addView(selectedFileText)

        root.addView(labelText("Corpus case"))
        val basicCases = PlaybackBenchmarkCatalog.cases.take(3)
        caseSpinner = Spinner(this).apply {
            adapter = ArrayAdapter(
                this@PlaybackBenchmarkActivity,
                android.R.layout.simple_spinner_dropdown_item,
                basicCases.map { "${it.id} — ${it.title}" }
            )
        }
        root.addView(caseSpinner)

        root.addView(labelText("Seek target (milliseconds)"))
        seekInput = EditText(this).apply {
            setSingleLine(true)
            inputType = InputType.TYPE_CLASS_NUMBER
            setText("2000")
            setTextColor(0xFFFFFFFF.toInt())
            setHintTextColor(0xFF888888.toInt())
            setPadding(dp(10), 0, dp(10), 0)
            setBackgroundColor(0xFF202020.toInt())
        }
        root.addView(seekInput, LinearLayout.LayoutParams(-1, dp(48)))

        root.addView(bodyText("Each pass plays for 5 seconds, then seeks. Choose a target within the selected file's duration. Match the file format to V01, V02 or V03; the app does not verify codec/container labels."))

        runButton = actionButton("Run Media3 benchmark") { runBenchmark() }
        root.addView(runButton)
        exportButton = actionButton("Export results CSV") { exportResults() }.apply {
            isEnabled = false
            alpha = 0.45f
        }
        root.addView(exportButton)

        statusText = bodyText("Ready. Select a local test file to begin.")
        root.addView(statusText)
        setContentView(scroll)
    }

    private fun acceptSelectedDocument(uri: Uri) {
        try {
            contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
        } catch (_: SecurityException) {
            // The picker grant may be temporary on some document providers.
            // The current run can still use the URI while this Activity remains alive.
        }
        selectedUri = uri
        selectedName = queryDisplayName(uri) ?: uri.lastPathSegment ?: "Selected video"
        selectedFileText.text = "Selected: $selectedName"
        statusText.text = "File selected. Confirm its V01–V03 corpus case, then run."
    }

    private fun queryDisplayName(uri: Uri): String? {
        return try {
            contentResolver.query(uri, arrayOf(android.provider.OpenableColumns.DISPLAY_NAME), null, null, null)
                ?.use { cursor ->
                    if (cursor.moveToFirst()) {
                        val index = cursor.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME)
                        if (index >= 0) cursor.getString(index) else null
                    } else null
                }
        } catch (_: Exception) {
            null
        }
    }

    private fun runBenchmark() {
        val uri = selectedUri
        val name = selectedName
        if (uri == null || name.isNullOrBlank()) {
            Toast.makeText(this, "Choose a local video first", Toast.LENGTH_SHORT).show()
            return
        }
        val seekMs = seekInput.text.toString().toLongOrNull()
        if (seekMs == null || seekMs < 0L) {
            seekInput.error = "Enter a valid non-negative time in milliseconds"
            return
        }
        if (runJob?.isActive == true) return

        val caseId = PlaybackBenchmarkCatalog.cases.take(3)[caseSpinner.selectedItemPosition].id
        runButton.isEnabled = false
        statusText.text = "Running $caseId… Keep the app in the foreground."
        runJob = lifecycleScope.launch {
            try {
                val adapter = Media3BenchmarkAdapter(this@PlaybackBenchmarkActivity, playerView)
                val result = PlaybackBenchmarkRunner().runBasicCase(
                    adapter = adapter,
                    caseId = caseId,
                    source = BenchmarkMediaSource(uri.toString(), name),
                    playbackDurationMs = 5_000L,
                    seekPositionMs = seekMs
                )
                val observation = result.observation.copy(
                    deviceAndOs = "${Build.MANUFACTURER} ${Build.MODEL} / Android ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})",
                    buildOrLibraryVersion = "Northstar debug build / Media3 1.11.1"
                )
                observations += observation
                exportButton.isEnabled = true
                exportButton.alpha = 1f
                val measured = buildString {
                    append("Result: ${observation.outcome.csvValue.uppercase()} · ${observation.caseId}\n")
                    append("First frame: ${observation.firstFrameMs?.let { "${it} ms" } ?: "not measured"}\n")
                    append("First audio: ${observation.firstAudioMs?.let { "${it} ms" } ?: "not measured"}\n")
                    append("Seek callback: ${observation.seekResponseMs?.let { "${it} ms" } ?: "not measured"}\n")
                    append("Memory PSS: ${observation.memoryMb?.let { "%.1f MB".format(it) } ?: "not measured"}\n")
                    if (result.failedStage != null) append("Failed stage: ${result.failedStage}\n")
                    if (observation.notes.isNotBlank()) append("Notes: ${observation.notes}")
                }
                statusText.text = measured
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                statusText.text = "Benchmark could not run: ${error.message ?: error::class.java.simpleName}"
            } finally {
                runButton.isEnabled = true
            }
        }
    }

    private fun exportResults() {
        if (observations.isEmpty()) {
            Toast.makeText(this, "There are no results to export", Toast.LENGTH_SHORT).show()
            return
        }
        createCsv.launch("northstar-media3-benchmark.csv")
    }

    private fun writeCsv(uri: Uri) {
        try {
            val csv = PlaybackBenchmarkCsv.encode(observations)
            contentResolver.openOutputStream(uri)?.bufferedWriter(Charsets.UTF_8)?.use { it.write(csv) }
                ?: throw IllegalStateException("Could not open the selected export destination")
            Toast.makeText(this, "Benchmark CSV saved", Toast.LENGTH_LONG).show()
        } catch (error: Exception) {
            Toast.makeText(this, "CSV export failed: ${error.message ?: "storage error"}", Toast.LENGTH_LONG).show()
        }
    }

    private fun actionButton(title: String, action: () -> Unit) = Button(this).apply {
        text = title
        isAllCaps = false
        setOnClickListener { action() }
    }

    private fun labelText(value: String) = TextView(this).apply {
        text = value
        textSize = 13f
        setTextColor(0xFFCCCCCC.toInt())
        setPadding(0, dp(12), 0, dp(4))
    }

    private fun bodyText(value: String) = TextView(this).apply {
        text = value
        textSize = 12f
        setTextColor(0xFFAAAAAA.toInt())
        setPadding(0, dp(8), 0, dp(8))
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
