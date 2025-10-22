package ucne.edu.tictactoeapi.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PartidaDto(
    val partidaId: Int,
    val jugadorX: String,
    val jugadorO: String,
    val estado: String,
    val ganador: String? = null
)