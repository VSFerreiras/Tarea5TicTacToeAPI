package ucne.edu.tictactoeapi.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movimientos")
data class MovimientoEntity(
    @PrimaryKey val movimientoId: Int,
    val partidaId: Int,
    val jugador: String,
    val posicionFila: Int,
    val posicionColumna: Int
)