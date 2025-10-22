package ucne.edu.tictactoeapi.presentation.list

sealed class ListEvent {
    object LoadPartidas : ListEvent()
    object SyncPartidas : ListEvent()
    object CreateNewGame : ListEvent()
    data class SelectPartida(val id: Int) : ListEvent()
}