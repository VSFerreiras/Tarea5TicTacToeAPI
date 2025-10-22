package ucne.edu.tictactoeapi.domain.repository

import kotlinx.coroutines.flow.Flow
import ucne.edu.tictactoeapi.domain.model.Movimiento
import ucne.edu.tictactoeapi.domain.model.Partida

interface TicTacToeRepository {
    fun getAllPartidas(): Flow<List<Partida>>
    fun getPartida(id: Int): Flow<Partida>
    suspend fun insertPartida(partida: Partida)
    fun getMovimientos(partidaId: Int): Flow<List<Movimiento>>
    suspend fun insertMovimiento(movimiento: Movimiento)
    suspend fun syncMovimientos(partidaId: Int)
    suspend fun syncPartidas()
}