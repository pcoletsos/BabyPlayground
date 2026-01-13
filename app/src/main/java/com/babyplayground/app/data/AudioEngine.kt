package com.babyplayground.app.data

import android.media.ToneGenerator
import com.babyplayground.app.core.audio.SoundSynthesizer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object AudioEngine {
    
    // Simple frequency map for compat
    private fun mapToneToFreq(toneType: Int): Double {
        return when (toneType) {
            ToneGenerator.TONE_DTMF_1 -> 261.63 // C4
            ToneGenerator.TONE_DTMF_2 -> 293.66 // D4
            ToneGenerator.TONE_DTMF_3 -> 329.63 // E4
            ToneGenerator.TONE_DTMF_4 -> 349.23 // F4
            ToneGenerator.TONE_DTMF_5 -> 392.00 // G4
            ToneGenerator.TONE_DTMF_6 -> 440.00 // A4
            ToneGenerator.TONE_DTMF_7 -> 493.88 // B4
            ToneGenerator.TONE_DTMF_8 -> 523.25 // C5
            ToneGenerator.TONE_DTMF_0 -> 523.25 // C5 (Shake/Space)
            // SFX Mappings (Approximated as tones for now to avoid harsh buzz)
            ToneGenerator.TONE_CDMA_PIP -> 600.0 
            ToneGenerator.TONE_CDMA_ABBR_INTERCEPT -> 400.0
            ToneGenerator.TONE_SUP_RINGTONE -> 800.0
            ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD -> 1000.0
            else -> 440.0
        }
    }

    fun playTone(toneType: Int, duration: Int) {
        // Use synthesizer instead of ToneGenerator
        val freq = mapToneToFreq(toneType)
        // Ensure duration is reasonable
        SoundSynthesizer.playTone(freq, duration, 0.4f)
    }

    // Direct access
    fun playFreq(freq: Double, duration: Int) {
        SoundSynthesizer.playTone(freq, duration, 0.4f)
    }

    fun release() {
        // No-op for synth currently (static mode)
    }
}
