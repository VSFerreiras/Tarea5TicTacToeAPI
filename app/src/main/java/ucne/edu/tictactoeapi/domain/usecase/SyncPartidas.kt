package ucne.edu.tictactoeapi.domain.usecase

import ucne.edu.tictactoeapi.domain.repository.TicTacToeRepository
import javax.inject.Inject

class SyncPartidas @Inject constructor(
    private val repository: TicTacToeRepository
) {
    suspend operator fun invoke() = repository.syncPartidas()
}