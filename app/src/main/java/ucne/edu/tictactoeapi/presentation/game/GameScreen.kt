package ucne.edu.tictactoeapi.presentation.game

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ucne.edu.tictactoeapi.domain.model.Partida

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(
    state: GameState,
    onEvent: (GameEvent) -> Unit,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Tic Tac Toe")
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = state.partida?.partidaId?.toString() ?: "Nueva",
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { onEvent(GameEvent.CheckWinner) }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Check Winner")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = state.partidaIdInput,
                    onValueChange = { onEvent(GameEvent.PartidaIdChanged(it)) },
                    label = { Text("ID Partida") },
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(onClick = {
                    onEvent(GameEvent.LoadPartida(state.partidaIdInput))
                }) {
                    Text("Cargar")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Turno de: ${state.jugadorActual}",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = state.estado.ifEmpty { "Partida en curso" },
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(24.dp))

            TableroComponible(
                tablero = state.tablero,
                onCellClick = { fila, columna ->
                    onEvent(GameEvent.MakeMove(fila, columna))
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { onEvent(GameEvent.SyncMovimientos) },
                modifier = Modifier.fillMaxWidth(0.8f)
            ) {
                Text("Actualizar desde API")
            }
        }
    }
}

@Composable
fun TableroComponible(
    tablero: List<List<String>>,
    onCellClick: (Int, Int) -> Unit
) {
    Column(
        modifier = Modifier
            .border(2.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp))
            .padding(4.dp)
    ) {
        for (fila in 0 until 3) {
            Row {
                for (columna in 0 until 3) {
                    CeldaTablero(
                        valor = tablero[fila][columna],
                        onClick = { onCellClick(fila, columna) }
                    )
                }
            }
        }
    }
}

@Composable
fun CeldaTablero(
    valor: String,
    onClick: () -> Unit
) {
    val backgroundColor = if (valor.isEmpty()) Color.White else Color.LightGray

    Box(
        modifier = Modifier
            .size(80.dp)
            .border(1.dp, Color.Gray)
            .background(backgroundColor)
            .clickable(
                enabled = valor.isEmpty(),
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        if (valor.isNotEmpty()) {
            Text(
                text = valor,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = when (valor) {
                    "X" -> Color.Red
                    "O" -> Color.Blue
                    else -> Color.Gray
                }
            )
        }
    }
}

@Preview
@Composable
fun GameScreenPreview() {
    MaterialTheme {
        GameScreen(
            state = GameState(
                partida = Partida(1, "Jugador1", "Jugador2", "En curso"),
                tablero = listOf(
                    listOf("X", "O", ""),
                    listOf("", "X", ""),
                    listOf("", "", "O")
                ),
                jugadorActual = "X",
                estado = "En curso"
            ),
            onEvent = {},
            onNavigateBack = {}
        )
    }
}