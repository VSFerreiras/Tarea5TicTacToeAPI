package ucne.edu.tictactoeapi.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ucne.edu.tictactoeapi.data.local.MovimientoDao
import ucne.edu.tictactoeapi.data.local.PartidaDao
import ucne.edu.tictactoeapi.data.mapper.toMovimiento
import ucne.edu.tictactoeapi.data.mapper.toMovimientoEntity
import ucne.edu.tictactoeapi.data.mapper.toPartida
import ucne.edu.tictactoeapi.data.mapper.toPartidaEntity
import ucne.edu.tictactoeapi.data.remote.ApiService
import ucne.edu.tictactoeapi.domain.model.Movimiento
import ucne.edu.tictactoeapi.domain.model.Partida
import ucne.edu.tictactoeapi.domain.repository.TicTacToeRepository
import javax.inject.Inject

class TicTacToeRepositoryImpl @Inject constructor(
    private val partidaDao: PartidaDao,
    private val movimientoDao: MovimientoDao,
    private val apiService: ApiService
) : TicTacToeRepository {

    override fun getAllPartidas(): Flow<List<Partida>> {
        return partidaDao.getAllPartidas().map { entities ->
            entities.map { it.toPartida() }
        }
    }

    override fun getPartida(id: Int): Flow<Partida> {
        return partidaDao.getPartida(id).map { entity ->
            entity?.toPartida() ?: throw Exception("Partida no encontrada")
        }
    }

    override suspend fun insertPartida(partida: Partida) {
        partidaDao.insertPartida(partida.toPartidaEntity())
    }

    override fun getMovimientos(partidaId: Int): Flow<List<Movimiento>> {
        return movimientoDao.getMovimientos(partidaId).map { entities ->
            entities.map { it.toMovimiento() }
        }
    }

    override suspend fun insertMovimiento(movimiento: Movimiento) {
        movimientoDao.insertMovimiento(movimiento.toMovimientoEntity())
    }

    override suspend fun syncMovimientos(partidaId: Int) {
        try {
            val movimientos = apiService.getMovimientos(partidaId)
            movimientoDao.deleteMovimientosByPartidaId(partidaId)
            movimientos.forEach { dto ->
                insertMovimiento(dto.toMovimiento(partidaId))
            }
        } catch (e: Exception) {
            throw Exception("Error sincronizando movimientos: ${e.message}")
        }
    }

    override suspend fun syncPartidas() {
        try {
            val partidas = apiService.getPartidas()
            partidas.forEach { dto ->
                insertPartida(dto.toPartida())
            }
        } catch (e: Exception) {
            throw Exception("Error sincronizando partidas: ${e.message}")
        }
    }
}