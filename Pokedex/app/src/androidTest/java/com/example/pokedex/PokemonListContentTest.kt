package com.example.pokedex

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.pokedex.domain.model.Pokemon
import com.example.pokedex.ui.list.PokemonListContent
import com.example.pokedex.ui.list.PokemonListState
import com.example.pokedex.ui.theme.PokedexTheme
import org.junit.Rule
import org.junit.Test

/**
 * Compose UI test. Testira stateless `PokemonListContent` bez Hilt-a,
 * tako što mu se direktno prosledi stanje.
 */
class PokemonListContentTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun prikazuje_imena_pokemona_iz_stanja() {
        val state = PokemonListState(
            pokemons = listOf(
                Pokemon(1, "Bulbasaur", ""),
                Pokemon(25, "Pikachu", "")
            )
        )

        composeRule.setContent {
            PokedexTheme {
                PokemonListContent(
                    state = state,
                    onQueryChange = {},
                    onPokemonClick = {},
                    onFavoritesClick = {}
                )
            }
        }

        composeRule.onNodeWithText("Bulbasaur").assertIsDisplayed()
        composeRule.onNodeWithText("Pikachu").assertIsDisplayed()
    }

    @Test
    fun prikazuje_poruku_o_gresci() {
        val state = PokemonListState(error = "Nema interneta")

        composeRule.setContent {
            PokedexTheme {
                PokemonListContent(
                    state = state,
                    onQueryChange = {},
                    onPokemonClick = {},
                    onFavoritesClick = {}
                )
            }
        }

        composeRule.onNodeWithText("Nema interneta").assertIsDisplayed()
    }
}
