package com.example.project3371.util

import android.media.AudioManager
import android.media.ToneGenerator

class AudioPlayer {

    private val tg = ToneGenerator(AudioManager.STREAM_MUSIC, 80)

    fun playClick() {
        tg.startTone(ToneGenerator.TONE_PROP_BEEP, 70)
    }

    fun playSuccess() {
        tg.startTone(ToneGenerator.TONE_PROP_ACK, 140)
    }

    fun playFail() {
        tg.startTone(ToneGenerator.TONE_PROP_NACK, 220)
    }

    fun startBgm() {
        tg.startTone(ToneGenerator.TONE_SUP_RINGTONE, 900)
    }

    fun stopBgm() {
        tg.stopTone()
    }

    fun release() {
        tg.release()
    }
}

