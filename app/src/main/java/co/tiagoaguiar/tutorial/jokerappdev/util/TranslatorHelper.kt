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
            Log.d("Teste", "Modelo não pronto. Retornando texto original.")
            onTranslated(text)
            return
        }

        Log.d("Teste", "Traduzindo texto: $text")

        translator?.translate(text)
            ?.addOnSuccessListener { translated ->
                Log.d("Teste", "Texto traduzido: $translated")
                onTranslated(translated)
            }
            ?.addOnFailureListener { e ->
                Log.e("Teste", "Erro ao traduzir '$text': ${e.message}")
                onTranslated(text)
            }
    }

    fun close() {
        translator?.close()
        translator = null
        isModelReady = false
    }
}
