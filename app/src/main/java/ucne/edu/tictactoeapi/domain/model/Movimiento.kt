package ucne.edu.tictactoeapi.domain.model

data class Movimiento(
    val movimientoId: Int,
    val partidaId: Int,
    val jugador: String,
    val posicionFila: Int,
    val posicionColumna: Int
)