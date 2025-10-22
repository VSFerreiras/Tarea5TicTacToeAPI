package ucne.edu.tictactoeapi.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import ucne.edu.tictactoeapi.data.remote.dto.MovimientoDto
import ucne.edu.tictactoeapi.data.remote.dto.PartidaDto

interface ApiService {
    @GET("api/Movimientos/{partidaId}")
    suspend fun getMovimientos(@Path("partidaId") partidaId: Int): List<MovimientoDto>

    @GET("api/Partidas")
    suspend fun getPartidas(): List<PartidaDto>
}