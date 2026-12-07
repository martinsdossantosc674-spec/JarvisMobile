package br.com.jarvismobile.ai

/**
 * Interface comum para os motores de IA.
 * A interface do app não precisa saber se a resposta veio da nuvem ou de um modelo local.
 */
interface AiEngine {
    suspend fun reply(message: String, conversationId: String): Result<String>
}

enum class AiRoute {
    CLOUD_GEMINI,
    LOCAL_MODEL
}

/**
 * Roteador inicial. A implementação real será adicionada depois que definirmos
 * o backend seguro e o runtime local compatível com o aparelho.
 */
interface AiRouter {
    suspend fun selectRoute(message: String): AiRoute
    suspend fun reply(message: String, conversationId: String): Result<String>
}
