package com.example.pokedex.ui.navigation

/**
 * Definicije ruta (ekrana) u aplikaciji.
 * `sealed class` drži sve rute na jednom mestu i sprečava greške u kucanju.
 */
sealed class Screen(val route: String) {
    data object List : Screen("list")
    data object Favorites : Screen("favorites")
    data object Detail : Screen("detail/{pokemonId}") {
        const val ARG_ID = "pokemonId"
        fun createRoute(pokemonId: Int) = "detail/$pokemonId"
    }
}
