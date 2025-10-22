package ucne.edu.tictactoeapi.presentation.list

import ucne.edu.tictactoeapi.domain.model.Partida

data class ListState(
    val partidas: List<Partida> = emptyList(),
    val isLoading: Boolean = false
)