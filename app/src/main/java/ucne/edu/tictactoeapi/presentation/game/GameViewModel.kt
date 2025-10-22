package ucne.edu.tictactoeapi.presentation.game

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ucne.edu.tictactoeapi.domain.model.Movimiento
import ucne.edu.tictactoeapi.domain.model.Partida
import ucne.edu.tictactoeapi.domain.usecase.GetMovimientos
import ucne.edu.tictactoeapi.domain.usecase.GetPartida
import ucne.edu.tictactoeapi.domain.usecase.InsertMovimiento
import ucne.edu.tictactoeapi.domain.usecase.InsertPartida
import ucne.edu.tictactoeapi.domain.usecase.SyncMovimientos
import javax.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor(
    private val getPartida: GetPartida,
    private val getMovimientos: GetMovimientos,
    private val insertPartida: InsertPartida,
    private val insertMovimiento: InsertMovimiento,
    private val syncMovimientos: SyncMovimientos,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(GameState())
    val state = _state.asStateFlow()

    init {
        val partidaId = savedStateHandle.get<Int>("partidaId") ?: -1
        if (partidaId != -1) {
            loadPartida(partidaId)
        } else {
            createNewGame()
        }
    }

    fun onEvent(event: GameEvent) {
        when (event) {
            is GameEvent.MakeMove -> makeMove(event.fila, event.columna)
            is GameEvent.CheckWinner -> checkWinner()
            is GameEvent.LoadPartida -> {
                val id = event.id.toIntOrNull() ?: -1
                if (id != -1) loadPartida(id)
            }
            is GameEvent.PartidaIdChanged -> {
                _state.update { it.copy(partidaIdInput = event.text) }
            }
            is GameEvent.SyncMovimientos -> syncMovimientos()
        }
    }

    private fun createNewGame() {
        val nuevaPartida = Partida(
            partidaId = System.currentTimeMillis().toInt(),
            jugadorX = "Jugador X",
            jugadorO = "Jugador O",
            estado = "En curso"
        )

        viewModelScope.launch {
            insertPartida(nuevaPartida)
            _state.update {
                it.copy(
                    partida = nuevaPartida,
                    estado = "Nueva partida creada"
                )
            }
        }
    }

    private fun makeMove(fila: Int, columna: Int) {
        val currentState = _state.value
        val partida = currentState.partida ?: return

        if (partida.estado != "En curso") {
            _state.update { it.copy(estado = "La partida ya terminó") }
            return
        }

        val nuevoTablero = currentState.tablero.map { it.toMutableList() }.toMutableList()

        if (nuevoTablero[fila][columna].isNotEmpty()) {
            _state.update { it.copy(estado = "Casilla ocupada") }
            return
        }

        nuevoTablero[fila][columna] = currentState.jugadorActual

        val movimiento = Movimiento(
            movimientoId = System.currentTimeMillis().toInt(),
            partidaId = partida.partidaId,
            jugador = currentState.jugadorActual,
            posicionFila = fila,
            posicionColumna = columna
        )

        viewModelScope.launch {
            insertMovimiento(movimiento)

            _state.update {
                it.copy(
                    tablero = nuevoTablero.map { row -> row.toList() },
                    jugadorActual = if (it.jugadorActual == "X") "O" else "X",
                    movimientos = it.movimientos + movimiento,
                    estado = "Turno de: ${if (currentState.jugadorActual == "X") "O" else "X"}"
                )
            }
            checkWinner()
        }
    }

    private fun checkWinner() {
        val tablero = _state.value.tablero
        var ganador: String? = null

        for (i in 0 until 3) {
            if (tablero[i][0].isNotEmpty() && tablero[i][0] == tablero[i][1] && tablero[i][1] == tablero[i][2]) {
                ganador = tablero[i][0]
                break
            }
        }

        if (ganador == null) {
            for (i in 0 until 3) {
                if (tablero[0][i].isNotEmpty() && tablero[0][i] == tablero[1][i] && tablero[1][i] == tablero[2][i]) {
                    ganador = tablero[0][i]
                    break
                }
            }
        }

        if (ganador == null) {
            if (tablero[0][0].isNotEmpty() && tablero[0][0] == tablero[1][1] && tablero[1][1] == tablero[2][2]) {
                ganador = tablero[0][0]
            } else if (tablero[0][2].isNotEmpty() && tablero[0][2] == tablero[1][1] && tablero[1][1] == tablero[2][0]) {
                ganador = tablero[0][2]
            }
        }

        if (ganador != null) {
            updateWinner(ganador)
        } else if (tablero.all { row -> row.all { it.isNotEmpty() } }) {
            updateWinner(null)
        }
    }

    private fun updateWinner(ganador: String?) {
        viewModelScope.launch {
            val currentState = _state.value
            val partida = currentState.partida ?: return@launch

            val estado = if (ganador != null) "Ganada" else "Empate"
            val partidaActualizada = partida.copy(
                estado = estado,
                ganador = ganador
            )

            insertPartida(partidaActualizada)
            _state.update {
                it.copy(
                    partida = partidaActualizada,
                    estado = if (ganador != null) "¡Ganador: $ganador!" else "¡Empate!"
                )
            }
        }
    }

    private fun loadPartida(id: Int) {
        viewModelScope.launch {
            try {
                getPartida(id).collect { partida ->
                    _state.update { it.copy(partida = partida) }

                    getMovimientos(id).collect { movimientos ->
                        val nuevoTablero = List(3) { MutableList(3) { "" } }
                        movimientos.forEach { movimiento ->
                            if (movimiento.posicionFila in 0..2 && movimiento.posicionColumna in 0..2) {
                                nuevoTablero[movimiento.posicionFila][movimiento.posicionColumna] = movimiento.jugador
                            }
                        }

                        _state.update {
                            it.copy(
                                movimientos = movimientos,
                                tablero = nuevoTablero,
                                estado = partida.estado,
                                jugadorActual = if (movimientos.size % 2 == 0) "X" else "O"
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                _state.update { it.copy(estado = "Error: Partida no encontrada") }
            }
        }
    }

    private fun syncMovimientos() {
        viewModelScope.launch {
            val partidaId = _state.value.partida?.partidaId
            if (partidaId != null && partidaId != -1) {
                try {
                    syncMovimientos(partidaId)
                    loadPartida(partidaId)
                    _state.update { it.copy(estado = "Movimientos sincronizados") }
                } catch (e: Exception) {
                    _state.update { it.copy(estado = "Error: ${e.message}") }
                }
            } else {
                _state.update { it.copy(estado = "No hay partida para sincronizar") }
            }
        }
    }
}
