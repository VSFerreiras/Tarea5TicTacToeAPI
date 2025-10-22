package ucne.edu.tictactoeapi.navigation

import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ucne.edu.tictactoeapi.presentation.game.GameScreen
import ucne.edu.tictactoeapi.presentation.game.GameViewModel
import ucne.edu.tictactoeapi.presentation.list.ListScreen
import ucne.edu.tictactoeapi.presentation.list.ListViewModel

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.ListScreen.route
    ) {
        composable(Screen.ListScreen.route) {
            val viewModel = hiltViewModel<ListViewModel>()
            ListScreen(
                state = viewModel.state.value,
                onEvent = viewModel::onEvent,
                onNavigateToGame = { partidaId ->
                    navController.navigate(Screen.GameScreen.createRoute(partidaId))
                }
            )
        }

        composable(
            route = Screen.GameScreen.route,
            arguments = listOf(
                navArgument("partidaId") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStackEntry ->
            val partidaId = backStackEntry.arguments?.getInt("partidaId") ?: -1
            val viewModel = hiltViewModel<GameViewModel>()
            GameScreen(
                state = viewModel.state.value,
                onEvent = viewModel::onEvent,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}