package ucne.edu.tictactoeapi.presentation.list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    state: ListState,
    onEvent: (ListEvent) -> Unit,
    onNavigateToGame: (Int?) -> Unit
) {
    Scaffold(
        floatingActionButton = {
            Box {
                ExtendedFloatingActionButton(
                    onClick = { onEvent(ListEvent.SyncPartidas) },
                    modifier = Modifier.padding(end = 80.dp),
                    icon = { Icon(Icons.Default.Refresh, contentDescription = "Sync") },
                    text = { Text("Sincronizar") }
                )
                FloatingActionButton(
                    onClick = { onNavigateToGame(null) },
                    modifier = Modifier.align(Alignment.BottomEnd)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Nueva partida")
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(Modifier.align(Alignment.Center))
            } else {
                LazyColumn {
                    items(state.partidas) { partida ->
                        PartidaItem(
                            partida = partida,
                            onClick = { onNavigateToGame(partida.partidaId) }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PartidaItem(
    partida: ucne.edu.tictactoeapi.domain.model.Partida,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.padding(8.dp)
    ) {
        Text(
            text = "Partida ${partida.partidaId}",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(16.dp)
        )
        Text(
            text = "${partida.jugadorX} vs ${partida.jugadorO}",
            modifier = Modifier.padding(16.dp)
        )
        Text(
            text = "Estado: ${partida.estado}",
            modifier = Modifier.padding(16.dp)
        )
        if (partida.ganador != null) {
            Text(
                text = "Ganador: ${partida.ganador}",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Preview
@Composable
fun ListScreenPreview() {
    MaterialTheme {
        ListScreen(
            state = ListState(
                partidas = listOf(
                    ucne.edu.tictactoeapi.domain.model.Partida(
                        partidaId = 1,
                        jugadorX = "Jugador1",
                        jugadorO = "Jugador2",
                        estado = "En curso"
                    )
                )
            ),
            onEvent = {},
            onNavigateToGame = {}
        )
    }
}