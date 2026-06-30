package com.example.pokedex.ui.list

import com.example.pokedex.domain.model.Pokemon
import com.example.pokedex.domain.model.PokemonDetail
import com.example.pokedex.domain.repository.PokemonRepository
import com.example.pokedex.domain.util.Resource
import com.example.pokedex.util.MainDispatcherRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

/**
 * Test logike ViewModel-a liste. Koristi lažni (fake) repozitorijum,
 * čime se demonstrira korist od programiranja prema interfejsu.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class PokemonListViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val samplePokemon = listOf(
        Pokemon(1, "Bulbasaur", ""),
        Pokemon(4, "Charmander", ""),
        Pokemon(6, "Charizard", "")
    )

    private class FakeRepository(private val data: List<Pokemon>) : PokemonRepository {
        override fun getPokemonList(): Flow<Resource<List<Pokemon>>> = flow {
            emit(Resource.Loading)
            emit(Resource.Success(data))
        }
        override suspend fun getPokemonDetail(id: Int): Resource<PokemonDetail> =
            Resource.Error("not used")
        override suspend fun getPokemonIdsByType(type: String): Resource<Set<Int>> =
            Resource.Success(emptySet())
        override fun getFavorites(): Flow<List<Pokemon>> = MutableStateFlow(emptyList())
        override fun isFavorite(id: Int): Flow<Boolean> = MutableStateFlow(false)
        override suspend fun toggleFavorite(pokemon: PokemonDetail) = Unit
    }

    @Test
    fun `ucitava punu listu kada nema pretrage`() = runTest {
        val viewModel = PokemonListViewModel(FakeRepository(samplePokemon))

        val state = viewModel.state.first { !it.isLoading }

        assertEquals(3, state.pokemons.size)
    }

    @Test
    fun `pretraga filtrira listu po imenu`() = runTest {
        val viewModel = PokemonListViewModel(FakeRepository(samplePokemon))
        viewModel.onSearchQueryChange("char")

        val state = viewModel.state.first { !it.isLoading && it.searchQuery == "char" }

        assertEquals(2, state.pokemons.size)
        assertTrue(state.pokemons.all { it.name.contains("char", ignoreCase = true) })
    }
}
