package nl.tictackids.app.model

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import nl.tictackids.app.R

object SoundManager {
    private var soundPool: SoundPool? = null
    private var tapId = 0
    private var winId = 0
    private var drawId = 0
    private var loaded = false

    fun initialize(context: Context) {
        if (soundPool != null) return
        val attrs = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()
        soundPool = SoundPool.Builder()
            .setMaxStreams(3)
            .setAudioAttributes(attrs)
            .build()
            .also { pool ->
                pool.setOnLoadCompleteListener { _, _, _ -> loaded = true }
                tapId = pool.load(context, R.raw.tap, 1)
                winId = pool.load(context, R.raw.win, 1)
                drawId = pool.load(context, R.raw.draw, 1)
            }
    }

    fun playTap() = play(tapId)
    fun playWin() = play(winId)
    fun playDraw() = play(drawId)

    private fun play(soundId: Int) {
        if (loaded) soundPool?.play(soundId, 1f, 1f, 1, 0, 1f)
    }

    fun release() {
        soundPool?.release()
        soundPool = null
        loaded = false
    }
}
