package ucne.edu.tictactoeapi.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "partidas")
data class PartidaEntity(
    @PrimaryKey val partidaId: Int,
    val jugadorX: String,
    val jugadorO: String,
    val estado: String,
    val ganador: String? = null
)