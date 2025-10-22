package ucne.edu.tictactoeapi.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [PartidaEntity::class, MovimientoEntity::class],
    version = 1
)
abstract class TicTacToeDatabase : RoomDatabase() {
    abstract val partidaDao: PartidaDao
    abstract val movimientoDao: MovimientoDao
}