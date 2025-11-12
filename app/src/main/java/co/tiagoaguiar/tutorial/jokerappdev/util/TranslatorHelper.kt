package co.tiagoaguiar.tutorial.jokerappdev.util

import android.util.Log
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.Translator
import com.google.mlkit.nl.translate.TranslatorOptions

object TranslatorHelper {

    private var translator: Translator? = null
    private var isModelReady = false

    fun initialize(onReady: () -> Unit, onError: (String) -> Unit) {
        if (isModelReady) {
            onReady()
            return
        }

        val options = TranslatorOptions.Builder()
            .setSourceLanguage(TranslateLanguage.ENGLISH)
            .setTargetLanguage(TranslateLanguage.PORTUGUESE)
            .build()

        translator = Translation.getClient(options)

        translator?.downloadModelIfNeeded()
            ?.addOnSuccessListener {
                isModelReady = true
                onReady()
            }
            ?.addOnFailureListener { e ->
                onError(e.message ?: "Falha ao baixar modelo de tradução")
            }
    }

    fun translate(text: String, onTranslated: (String) -> Unit) {
        if (!isModelReady) {
            onTranslated(text) // caso o modelo não esteja pronto, retorna original
            return
        }

        translator?.translate(text)
            ?.addOnSuccessListener { translated ->
                onTranslated(translated)
            }
            ?.addOnFailureListener { e ->
                Log.e("TranslatorHelper", "Erro ao traduzir '$text': ${e.message}")
                onTranslated(text)
            }
    }

    fun close() {
        translator?.close()
        translator = null
        isModelReady = false
    }
}
