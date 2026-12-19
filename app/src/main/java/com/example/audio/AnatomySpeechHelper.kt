package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import com.example.model.AppLanguage
import java.util.Locale

private const val TTS_TAG = "CorAtlasTTS"

class AnatomySpeechHelper(context: Context) {
    private val appContext = context.applicationContext
    private var tts: TextToSpeech? = null
    private var ready = false
    private var initializing = false
    private var pendingAction: (() -> Unit)? = null

    private fun ensureInitialized(onReady: () -> Unit) {
        if (ready && tts != null) {
            onReady()
            return
        }
        pendingAction = onReady
        if (initializing) return
        initializing = true
        try {
            tts = TextToSpeech(appContext) { status ->
                initializing = false
                ready = (status == TextToSpeech.SUCCESS)
                if (ready) {
                    val action = pendingAction
                    pendingAction = null
                    runCatching { action?.invoke() }
                        .onFailure { Log.w(TTS_TAG, "TTS playback failed", it) }
                } else {
                    pendingAction = null
                    Log.w(TTS_TAG, "TTS initialization returned status=$status")
                }
            }
        } catch (e: Exception) {
            initializing = false
            ready = false
            pendingAction = null
            tts = null
            Log.w(TTS_TAG, "TTS unavailable on this device", e)
        }
    }

    fun speak(text: String, language: AppLanguage = AppLanguage.ENGLISH) {
        if (text.isBlank()) return
        ensureInitialized {
            val engine = tts ?: return@ensureInitialized
            val locale = when (language) {
                AppLanguage.ARABIC -> Locale.forLanguageTag("ar")
                AppLanguage.JAPANESE -> Locale.JAPANESE
                AppLanguage.CHINESE -> Locale.SIMPLIFIED_CHINESE
                AppLanguage.SPANISH -> Locale.forLanguageTag("es")
                AppLanguage.FRENCH -> Locale.FRENCH
                AppLanguage.GERMAN -> Locale.GERMAN
                else -> Locale.US
            }
            val result = engine.setLanguage(locale)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                engine.setLanguage(Locale.US)
            }
            engine.setSpeechRate(if (language == AppLanguage.ARABIC) 0.90f else 0.88f)
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "coratlas_${System.currentTimeMillis()}")
        }
    }

    fun speakEnglishAndLatin(english: String, latin: String) {
        if (english.isBlank() && latin.isBlank()) return
        ensureInitialized {
            val engine = tts ?: return@ensureInitialized
            engine.setLanguage(Locale.US)
            engine.setSpeechRate(0.86f)
            engine.speak("$english. $latin", TextToSpeech.QUEUE_FLUSH, null, "coratlas_enla_${System.currentTimeMillis()}")
        }
    }

    fun stop() {
        runCatching { tts?.stop() }
    }

    fun shutdown() {
        pendingAction = null
        ready = false
        initializing = false
        runCatching {
            tts?.stop()
            tts?.shutdown()
        }
        tts = null
    }
}
