package nl.tictackids.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import nl.tictackids.app.ui.screens.GameScreen
import nl.tictackids.app.ui.screens.HomeScreen
import nl.tictackids.app.ui.screens.ResultScreen
import nl.tictackids.app.viewmodel.GameViewModel

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Game : Screen("game?mode={mode}") {
        fun createRoute(mode: String) = "game?mode=$mode"
    }
    data object Result : Screen("result?result={result}&mode={mode}") {
        fun createRoute(result: String, mode: String) = "result?result=$result&mode=$mode"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val gameViewModel: GameViewModel = viewModel()

    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(
                onModeSelected = { mode ->
                    gameViewModel.newGame()
                    gameViewModel.setMode(mode == "single")
                    navController.navigate(Screen.Game.createRoute(mode))
                }
            )
        }
        composable(
            route = Screen.Game.route,
            arguments = listOf(
                navArgument("mode") {
                    type = NavType.StringType
                    defaultValue = "multi"
                }
            )
        ) { backStackEntry ->
            val mode = backStackEntry.arguments?.getString("mode") ?: "multi"
            GameScreen(
                mode = mode,
                gameViewModel = gameViewModel,
                onNavigateToResult = { result ->
                    navController.navigate(Screen.Result.createRoute(result, mode)) {
                        popUpTo(Screen.Game.route) { inclusive = true }
                    }
                },
                onNavigateHome = {
                    gameViewModel.newGame()
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
        composable(
            route = Screen.Result.route,
            arguments = listOf(
                navArgument("result") { type = NavType.StringType },
                navArgument("mode") { type = NavType.StringType; defaultValue = "multi" }
            )
        ) { backStackEntry ->
            val result = backStackEntry.arguments?.getString("result") ?: "DRAW"
            val mode = backStackEntry.arguments?.getString("mode") ?: "multi"
            ResultScreen(
                resultString = result,
                mode = mode,
                gameViewModel = gameViewModel,
                onPlayAgain = {
                    gameViewModel.resetGame()
                    navController.navigate(Screen.Game.createRoute(mode)) {
                        popUpTo(Screen.Home.route)
                    }
                },
                onMenu = {
                    gameViewModel.newGame()
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
