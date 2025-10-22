package ucne.edu.tictactoeapi.navigation

sealed class Screen(val route: String) {
    object ListScreen : Screen("list_screen")
    object GameScreen : Screen("game_screen?partidaId={partidaId}") {
        fun createRoute(partidaId: Int?) = "game_screen?partidaId=${partidaId ?: -1}"
    }
}