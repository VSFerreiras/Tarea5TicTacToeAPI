package ucne.edu.tictactoeapi.domain.usecase

import ucne.edu.tictactoeapi.domain.model.Movimiento
import ucne.edu.tictactoeapi.domain.repository.TicTacToeRepository
import javax.inject.Inject

class InsertMovimiento @Inject constructor(
    private val repository: TicTacToeRepository
) {
    suspend operator fun invoke(movimiento: Movimiento) = repository.insertMovimiento(movimiento)
}