package ucne.edu.tictactoeapi.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class MovimientoDto(
    val movimientoId: Int,
    val jugador: String,
    val posicionFila: Int,
    val posicionColumna: Int
)