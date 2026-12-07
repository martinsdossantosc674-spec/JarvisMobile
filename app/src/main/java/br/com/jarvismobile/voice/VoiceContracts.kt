package br.com.jarvismobile.voice

interface SpeechInput {
    suspend fun listenOnce(): Result<String>
}

interface SpeechOutput {
    suspend fun speak(text: String)
    fun stop()
}

/**
 * O detector de palavra-chave será um módulo separado.
 * Ele só poderá operar após consentimento explícito e com estado visível.
 */
interface WakeWordDetector {
    val isRunning: Boolean
    fun start(onWakeWord: () -> Unit)
    fun stop()
}
