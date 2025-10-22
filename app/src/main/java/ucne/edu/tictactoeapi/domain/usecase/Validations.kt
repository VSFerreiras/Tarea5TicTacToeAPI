package ucne.edu.tictactoeapi.domain.usecase

object Validations {
    fun validateJugadorName(name: String): Boolean {
        return name.isNotBlank() && name.length in 1..20
    }

    fun validatePartidaId(id: String): Boolean {
        return id.toIntOrNull() != null
    }
}