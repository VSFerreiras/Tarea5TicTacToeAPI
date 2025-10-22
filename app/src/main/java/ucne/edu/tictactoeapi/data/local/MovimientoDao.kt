package ucne.edu.tictactoeapi.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MovimientoDao {
    @Query("SELECT * FROM movimientos WHERE partidaId = :partidaId")
    fun getMovimientos(partidaId: Int): Flow<List<MovimientoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovimiento(movimiento: MovimientoEntity)

    @Query("DELETE FROM movimientos WHERE partidaId = :partidaId")
    suspend fun deleteMovimientosByPartidaId(partidaId: Int)
}