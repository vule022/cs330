package com.example.pokedex.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pokedex.ui.detail.PokemonDetailScreen
import com.example.pokedex.ui.favorites.FavoritesScreen
import com.example.pokedex.ui.list.PokemonListScreen

/**
 * Navigacioni graf aplikacije. Povezuje tri ekrana:
 * lista → detalj, i lista → omiljeni.
 */
@Composable
fun PokedexNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.List.route) {

        composable(Screen.List.route) {
            PokemonListScreen(
                onPokemonClick = { id ->
                    navController.navigate(Screen.Detail.createRoute(id))
                },
                onFavoritesClick = {
                    navController.navigate(Screen.Favorites.route)
                }
            )
        }

        composable(Screen.Favorites.route) {
            FavoritesScreen(
                onPokemonClick = { id ->
                    navController.navigate(Screen.Detail.createRoute(id))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument(Screen.Detail.ARG_ID) { type = NavType.IntType })
        ) {
            PokemonDetailScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
