package ucne.edu.tictactoeapi.data.mapper

import ucne.edu.tictactoeapi.data.local.MovimientoEntity
import ucne.edu.tictactoeapi.data.remote.dto.MovimientoDto
import ucne.edu.tictactoeapi.domain.model.Movimiento

fun MovimientoEntity.toMovimiento(): Movimiento = Movimiento(
    movimientoId = movimientoId,
    partidaId = partidaId,
    jugador = jugador,
    posicionFila = posicionFila,
    posicionColumna = posicionColumna
)

fun Movimiento.toMovimientoEntity(): MovimientoEntity = MovimientoEntity(
    movimientoId = movimientoId,
    partidaId = partidaId,
    jugador = jugador,
    posicionFila = posicionFila,
    posicionColumna = posicionColumna
)

fun MovimientoDto.toMovimiento(partidaId: Int): Movimiento = Movimiento(
    movimientoId = movimientoId,
    partidaId = partidaId,
    jugador = jugador,
    posicionFila = posicionFila,
    posicionColumna = posicionColumna
)