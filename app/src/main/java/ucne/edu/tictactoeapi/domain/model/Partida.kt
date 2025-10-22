package ucne.edu.tictactoeapi.domain.model

data class Partida(
    val partidaId: Int,
    val jugadorX: String,
    val jugadorO: String,
    val estado: String,
    val ganador: String? = null
)