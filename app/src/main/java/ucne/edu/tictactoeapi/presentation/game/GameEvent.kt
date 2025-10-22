package ucne.edu.tictactoeapi.presentation.game

sealed class GameEvent {
    data class MakeMove(val fila: Int, val columna: Int) : GameEvent()
    object CheckWinner : GameEvent()
    data class LoadPartida(val id: String) : GameEvent()
    data class PartidaIdChanged(val text: String) : GameEvent()
    object SyncMovimientos : GameEvent()
}