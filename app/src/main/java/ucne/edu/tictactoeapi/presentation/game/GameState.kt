package ucne.edu.tictactoeapi.presentation.game

import ucne.edu.tictactoeapi.domain.model.Movimiento
import ucne.edu.tictactoeapi.domain.model.Partida

data class GameState(
    val partida: Partida? = null,
    val movimientos: List<Movimiento> = emptyList(),
    val tablero: List<List<String>> = List(3) { List(3) { "" } },
    val jugadorActual: String = "X",
    val estado: String = "",
    val partidaIdInput: String = ""
)