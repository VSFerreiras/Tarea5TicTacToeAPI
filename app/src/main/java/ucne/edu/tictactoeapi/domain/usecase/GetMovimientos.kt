package ucne.edu.tictactoeapi.domain.usecase

import kotlinx.coroutines.flow.Flow
import ucne.edu.tictactoeapi.domain.model.Movimiento
import ucne.edu.tictactoeapi.domain.repository.TicTacToeRepository
import javax.inject.Inject

class GetMovimientos @Inject constructor(
    private val repository: TicTacToeRepository
) {
    operator fun invoke(partidaId: Int): Flow<List<Movimiento>> = repository.getMovimientos(partidaId)
}