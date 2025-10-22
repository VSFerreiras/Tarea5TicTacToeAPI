package ucne.edu.tictactoeapi.domain.usecase

import ucne.edu.tictactoeapi.domain.repository.TicTacToeRepository
import javax.inject.Inject

class SyncMovimientos @Inject constructor(
    private val repository: TicTacToeRepository
) {
    suspend operator fun invoke(partidaId: Int) = repository.syncMovimientos(partidaId)
}