package com.babyplayground.app.core.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import kotlin.math.sin

object SoundSynthesizer {
    private const val SAMPLE_RATE = 44100
    
    // Soft Sine Wave with Envelope
    fun playTone(frequency: Double, durationMs: Int, volume: Float = 0.5f) {
        Thread {
            try {
                val numSamples = (durationMs * SAMPLE_RATE / 1000)
                val sample = DoubleArray(numSamples)
                val generatedSnd = ByteArray(2 * numSamples)

                // Envelope parameters (Attack/Release in samples)
                val attackMs = 20
                val releaseMs = 50
                val attackSamples = (attackMs * SAMPLE_RATE / 1000)
                val releaseSamples = (releaseMs * SAMPLE_RATE / 1000)

                for (i in 0 until numSamples) {
                    // Envelope factor
                    val envelope = when {
                        i < attackSamples -> i.toDouble() / attackSamples
                        i > numSamples - releaseSamples -> (numSamples - i).toDouble() / releaseSamples
                        else -> 1.0
                    }

                    // Sine wave
                    sample[i] = sin(2 * Math.PI * i / (SAMPLE_RATE / frequency)) * envelope
                }

                // Convert to 16-bit PCM
                var idx = 0
                for (dVal in sample) {
                    // Apply volume and scale to Short range
                    val valShort = (dVal * 32767 * volume).toInt().toShort()
                    generatedSnd[idx++] = (valShort.toInt() and 0x00ff).toByte()
                    generatedSnd[idx++] = (valShort.toInt() and 0xff00 ushr 8).toByte()
                }

                val audioTrack = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(SAMPLE_RATE)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(generatedSnd.size)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                audioTrack.write(generatedSnd, 0, generatedSnd.size)
                audioTrack.play()
                
                // Cleanup after playing + buffer
                try {
                    Thread.sleep(durationMs.toLong() + 100)
                } catch (e: InterruptedException) { }
                
                audioTrack.release()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }.start()
    }
}
