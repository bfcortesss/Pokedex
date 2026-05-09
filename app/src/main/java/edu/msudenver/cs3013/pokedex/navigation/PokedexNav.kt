package edu.msudenver.cs3013.pokedex.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import edu.msudenver.cs3013.pokedex.ui.PokemonDetailScreen
import edu.msudenver.cs3013.pokedex.ui.PokemonListScreen
import edu.msudenver.cs3013.pokedex.ui.PokemonViewModel

@Composable
fun PokedexNav() {
    val navController = rememberNavController()

    // Shared ViewModel used by both the list screen and detail scree.
    // This allows the Pokemon data to be kept in one place, instead of
    // recreating it on each screen
    val viewModel: PokemonViewModel = viewModel()

    // NavHost defines the navigation graph for the app.
    NavHost(
        navController = navController,
        startDestination = "pokemon_list"
    ) {
        // Will display the scrollable list of Pokemon
        composable("pokemon_list") {
            PokemonListScreen(
                viewModel = viewModel,
                onPokemonClick = { pokemonName ->
                    // Navigate to the detail screen and pass the selected Pokemon name.
                    navController.navigate("pokemon_detail/$pokemonName")
                }
            )
        }
        // The {pokemonName} part is a nav argument.
        composable(
            route = "pokemon_detail/{pokemonName}",
            arguments = listOf(
                navArgument("pokemonName") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            // Read the Pokemon name that was passed from the lidt screen
            val pokemonName = backStackEntry.arguments?.getString("pokemonName") ?: ""

            PokemonDetailScreen(
                viewModel = viewModel,
                pokemonName = pokemonName,
                onBackClick = {
                    // Return to the previous screen.
                    navController.popBackStack()
                }
            )
        }
    }
}