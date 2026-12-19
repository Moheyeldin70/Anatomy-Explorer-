package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import com.example.model.AppLanguage
import java.util.Locale

class AnatomySpeechHelper(context: Context) {
    private var ready = false
    private val tts: TextToSpeech = TextToSpeech(context.applicationContext) { status ->
        ready = (status == TextToSpeech.SUCCESS)
    }

    fun speak(text: String, language: AppLanguage = AppLanguage.ENGLISH) {
        if (!ready || text.isBlank()) return
        val locale = when (language) {
            AppLanguage.ARABIC -> Locale.forLanguageTag("ar")
            AppLanguage.JAPANESE -> Locale.JAPANESE
            AppLanguage.CHINESE -> Locale.SIMPLIFIED_CHINESE
            AppLanguage.SPANISH -> Locale.forLanguageTag("es")
            AppLanguage.FRENCH -> Locale.FRENCH
            AppLanguage.GERMAN -> Locale.GERMAN
            else -> Locale.US
        }
        val result = tts.setLanguage(locale)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            tts.setLanguage(Locale.US)
        }
        tts.setSpeechRate(if (language == AppLanguage.ARABIC) 0.90f else 0.88f)
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "coratlas_${System.currentTimeMillis()}")
    }

    fun speakEnglishAndLatin(english: String, latin: String) {
        if (!ready) return
        tts.setLanguage(Locale.US)
        tts.setSpeechRate(0.86f)
        tts.speak("$english. $latin", TextToSpeech.QUEUE_FLUSH, null, "coratlas_enla_${System.currentTimeMillis()}")
    }

    fun stop() {
        runCatching { tts.stop() }
    }

    fun shutdown() {
        runCatching {
            tts.stop()
            tts.shutdown()
        }
    }
}
