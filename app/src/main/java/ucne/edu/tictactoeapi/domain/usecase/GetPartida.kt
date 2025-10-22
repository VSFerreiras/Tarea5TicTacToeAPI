package ucne.edu.tictactoeapi.domain.usecase

import kotlinx.coroutines.flow.Flow
import ucne.edu.tictactoeapi.domain.model.Partida
import ucne.edu.tictactoeapi.domain.repository.TicTacToeRepository
import javax.inject.Inject

class GetPartida @Inject constructor(
    private val repository: TicTacToeRepository
) {
    operator fun invoke(id: Int): Flow<Partida> = repository.getPartida(id)
}