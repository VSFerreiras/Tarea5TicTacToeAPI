package ucne.edu.tictactoeapi.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ucne.edu.tictactoeapi.domain.usecase.GetAllPartidas
import ucne.edu.tictactoeapi.domain.usecase.SyncPartidas
import javax.inject.Inject

@HiltViewModel
class ListViewModel @Inject constructor(
    private val getAllPartidas: GetAllPartidas,
    private val syncPartidas: SyncPartidas
) : ViewModel() {

    private val _state = MutableStateFlow(ListState())
    val state = _state.asStateFlow()

    init {
        loadPartidas()
        syncPartidasFromApi()
    }

    private fun loadPartidas() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            getAllPartidas().collect { partidas ->
                _state.update {
                    it.copy(
                        partidas = partidas,
                        isLoading = false
                    )
                }
            }
        }
    }

    private fun syncPartidasFromApi() {
        viewModelScope.launch {
            try {
                syncPartidas()
                loadPartidas()
            } catch (e: Exception) {
            }
        }
    }

    fun onEvent(event: ListEvent) {
        when (event) {
            is ListEvent.LoadPartidas -> loadPartidas()
            is ListEvent.SyncPartidas -> syncPartidasFromApi()
            else -> {}
        }
    }
}