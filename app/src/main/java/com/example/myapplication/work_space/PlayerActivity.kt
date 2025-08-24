package com.example.myapplication.work_space

import android.annotation.SuppressLint
import android.net.Uri
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.common.Tracks
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector
import androidx.media3.ui.PlayerView
import com.example.myapplication.R

@UnstableApi
class PlayerActivity : AppCompatActivity() {

    private lateinit var player: ExoPlayer
    private lateinit var playerView: PlayerView
    private lateinit var trackSelector: DefaultTrackSelector

    private lateinit var audioSpinner: Spinner
    private lateinit var videoSpinner: Spinner
    private lateinit var subtitleSpinner: Spinner

    private val audioLanguages = mutableListOf<Pair<String, String>>() // (label, langCode)
    private val videoQualities = mutableListOf<Pair<String, Int>>()    // (label, height)
    private val subtitleLanguages = mutableListOf<Pair<String, String>>() // (label, langCode)

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.player_activity)

        playerView = findViewById(R.id.playerView)
        audioSpinner = findViewById(R.id.audioSpinner)
        videoSpinner = findViewById(R.id.videoSpinner)
        subtitleSpinner = findViewById(R.id.subtitleSpinner)

        trackSelector = DefaultTrackSelector(this)
        player = ExoPlayer.Builder(this).setTrackSelector(trackSelector).build()

        playerView.player = player

        val mediaItem = MediaItem.fromUri("https://bitdash-a.akamaihd.net/content/sintel/hls/playlist.m3u8")
        player.setMediaItem(mediaItem)
        player.prepare()
        player.play()

        setupTrackListener()
    }

    private fun setupTrackListener() {
        player.addListener(object : androidx.media3.common.Player.Listener {
            override fun onTracksChanged(tracks: Tracks) {
                audioLanguages.clear()
                videoQualities.clear()
                subtitleLanguages.clear()

                for (group in tracks.groups) {
                    for (i in 0 until group.length) {
                        val format = group.getTrackFormat(i)
                        val type = group.type

                        when (type) {
                            C.TRACK_TYPE_AUDIO -> {
                                val lang = format.language ?: "und"
                                val label = "Audio: ${lang.uppercase()}"
                                if (!audioLanguages.any { it.second == lang })
                                    audioLanguages.add(label to lang)
                            }
                            C.TRACK_TYPE_VIDEO -> {
                                val height = format.height
                                val label = "${height}p"
                                if (!videoQualities.any { it.second == height })
                                    videoQualities.add(label to height)
                            }
                            C.TRACK_TYPE_TEXT -> {
                                val lang = format.language ?: "und"
                                val label = "Subtitle: ${lang.uppercase()}"
                                if (!subtitleLanguages.any { it.second == lang })
                                    subtitleLanguages.add(label to lang)
                            }
                        }
                    }
                }

                populateSpinners()
            }
        })
    }

    private fun populateSpinners() {
        // AUDIO SPINNER
        val audioAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item,
            audioLanguages.map { it.first })
        audioSpinner.adapter = audioAdapter

        audioSpinner.setOnItemSelectedListener { _, _, position, _ ->
            val selectedLang = audioLanguages[position].second
            val params = trackSelector.parameters.buildUpon()
                .setPreferredAudioLanguage(selectedLang)
                .build()
            trackSelector.parameters = params
        }

        // VIDEO SPINNER
        val videoAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item,
            videoQualities.map { it.first })
        videoSpinner.adapter = videoAdapter

        videoSpinner.setOnItemSelectedListener { _, _, position, _ ->
            val selectedHeight = videoQualities[position].second
            val params = trackSelector.parameters.buildUpon()
                .setMaxVideoSize(Integer.MAX_VALUE, selectedHeight)
                .build()
            trackSelector.parameters = params
        }

        // SUBTITLE SPINNER
        val subtitleAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item,
            subtitleLanguages.map { it.first } + "Disable")
        subtitleSpinner.adapter = subtitleAdapter

        subtitleSpinner.setOnItemSelectedListener { _, _, position, _ ->
            val langOrDisable = subtitleLanguages.getOrNull(position)?.second
            val builder = trackSelector.parameters.buildUpon()
            if (langOrDisable == null) {
                builder.setRendererDisabled(C.TRACK_TYPE_TEXT, true)
            } else {
                builder.setPreferredTextLanguage(langOrDisable)
                builder.setRendererDisabled(C.TRACK_TYPE_TEXT, false)
            }
            trackSelector.parameters = builder.build()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        player.release()
    }

    // Spinner listener helper (Kotlin friendly)
    private fun Spinner.setOnItemSelectedListener(listener: (parent: Spinner, view: android.view.View?, position: Int, id: Long) -> Unit) {
        this.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
                listener(this@setOnItemSelectedListener, view, position, id)
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>) {}
        }
    }

    val subtitle = MediaItem.SubtitleConfiguration.Builder(Uri.parse("https://example.com/subtitles.vtt"))
        .setMimeType(MimeTypes.TEXT_VTT)
        .setLanguage("en")
        .build()

    val mediaItem = MediaItem.Builder()
        .setUri("videoUrl")
        .setSubtitleConfigurations(listOf(subtitle))
        .build()

}
