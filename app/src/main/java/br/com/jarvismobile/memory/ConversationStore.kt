package br.com.jarvismobile.memory

data class ConversationMessage(
    val id: String,
    val conversationId: String,
    val role: String,
    val content: String,
    val createdAtEpochMs: Long
)

/**
 * Contrato de persistência. A implementação Room/SQLite será adicionada
 * na próxima etapa, mantendo a memória local e sob controle do usuário.
 */
interface ConversationStore {
    suspend fun add(message: ConversationMessage)
    suspend fun recent(conversationId: String, limit: Int = 30): List<ConversationMessage>
    suspend fun clear(conversationId: String)
}
