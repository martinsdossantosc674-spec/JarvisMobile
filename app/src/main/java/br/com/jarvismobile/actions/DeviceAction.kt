package br.com.jarvismobile.actions

/**
 * Toda ação no Android deve passar por este contrato.
 * Não execute comandos arbitrários recebidos diretamente do modelo de IA.
 */
sealed interface DeviceAction {
    data class OpenApp(val packageName: String) : DeviceAction
    data object ReadAllowedNotifications : DeviceAction
    data class Speak(val text: String) : DeviceAction
}

enum class ActionRisk {
    LOW,
    SENSITIVE,
    BLOCKED
}

data class ActionDecision(
    val allowed: Boolean,
    val requiresConfirmation: Boolean,
    val reason: String
)

interface ActionGuard {
    fun evaluate(action: DeviceAction): ActionDecision
}

interface DeviceActionExecutor {
    suspend fun execute(action: DeviceAction): Result<String>
}
