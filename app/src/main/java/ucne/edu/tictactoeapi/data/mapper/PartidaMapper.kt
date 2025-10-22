package ucne.edu.tictactoeapi.data.mapper

import ucne.edu.tictactoeapi.data.local.PartidaEntity
import ucne.edu.tictactoeapi.data.remote.dto.PartidaDto
import ucne.edu.tictactoeapi.domain.model.Partida

fun PartidaEntity.toPartida(): Partida = Partida(
    partidaId = partidaId,
    jugadorX = jugadorX,
    jugadorO = jugadorO,
    estado = estado,
    ganador = ganador
)

fun Partida.toPartidaEntity(): PartidaEntity = PartidaEntity(
    partidaId = partidaId,
    jugadorX = jugadorX,
    jugadorO = jugadorO,
    estado = estado,
    ganador = ganador
)

fun PartidaDto.toPartida(): Partida = Partida(
    partidaId = partidaId,
    jugadorX = jugadorX,
    jugadorO = jugadorO,
    estado = estado,
    ganador = ganador
)