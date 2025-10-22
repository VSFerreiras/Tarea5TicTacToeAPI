package ucne.edu.tictactoeapi.domain.usecase

import ucne.edu.tictactoeapi.domain.model.Partida
import ucne.edu.tictactoeapi.domain.repository.TicTacToeRepository
import javax.inject.Inject

class InsertPartida @Inject constructor(
    private val repository: TicTacToeRepository
) {
    suspend operator fun invoke(partida: Partida) = repository.insertPartida(partida)
}