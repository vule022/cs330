package com.example.pokedex.domain.repository

import com.example.pokedex.domain.model.Pokemon
import com.example.pokedex.domain.model.PokemonDetail
import com.example.pokedex.domain.util.Resource
import kotlinx.coroutines.flow.Flow

/**
 * Apstrakcija sloja podataka (interfejs, MVVM).
 * ViewModel zavisi od ovog interfejsa, ne od konkretne implementacije,
 * što olakšava testiranje (može se ubaciti lažni/fake repozitorijum).
 */
interface PokemonRepository {

    /** Lista Pokémona, offline-first: prvo keš iz baze, pa osvežavanje sa mreže. */
    fun getPokemonList(): Flow<Resource<List<Pokemon>>>

    /** Detalji jednog Pokémona po ID-u. */
    suspend fun getPokemonDetail(id: Int): Resource<PokemonDetail>

    /** Skup ID-jeva Pokémona koji pripadaju datom tipu (npr. "water"), za filter po elementu. */
    suspend fun getPokemonIdsByType(type: String): Resource<Set<Int>>

    /** Tok omiljenih Pokémona iz lokalne baze (Room + Flow). */
    fun getFavorites(): Flow<List<Pokemon>>

    /** Da li je Pokémon sa datim ID-em označen kao omiljen. */
    fun isFavorite(id: Int): Flow<Boolean>

    /** Dodaje ili uklanja Pokémona iz omiljenih (toggle). */
    suspend fun toggleFavorite(pokemon: PokemonDetail)
}
