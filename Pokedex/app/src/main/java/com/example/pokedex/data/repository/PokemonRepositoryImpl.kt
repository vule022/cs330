package com.example.pokedex.data.repository

import com.example.pokedex.data.local.PokemonDao
import com.example.pokedex.data.mapper.extractIdFromUrl
import com.example.pokedex.data.mapper.toDomain
import com.example.pokedex.data.mapper.toEntity
import com.example.pokedex.data.mapper.toFavoriteEntity
import com.example.pokedex.data.remote.PokeApiService
import com.example.pokedex.domain.model.Pokemon
import com.example.pokedex.domain.model.PokemonDetail
import com.example.pokedex.domain.repository.PokemonRepository
import com.example.pokedex.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject

/**
 * Konkretna implementacija repozitorijuma (MVVM data sloj).
 * Spaja mrežu (Retrofit) i lokalnu bazu (Room) po offline-first principu:
 * prvo se prikaže keš, zatim se podaci osveže sa mreže.
 */
class PokemonRepositoryImpl @Inject constructor(
    private val api: PokeApiService,
    private val dao: PokemonDao
) : PokemonRepository {

    override fun getPokemonList(): Flow<Resource<List<Pokemon>>> = flow {
        emit(Resource.Loading)

        // 1) Keš iz baze (ako postoji): trenutan prikaz, radi i offline.
        val cached = dao.getCachedPokemon().map { it.toDomain() }
        if (cached.isNotEmpty()) {
            emit(Resource.Success(cached))
        }

        // 2) Osvežavanje sa mreže.
        try {
            val remote = api.getPokemonList().results.map { it.toDomain() }
            dao.upsertPokemon(remote.map { it.toEntity() })
            emit(Resource.Success(remote))
        } catch (e: IOException) {
            if (cached.isEmpty()) {
                emit(Resource.Error("Nema internet konekcije, a keš je prazan."))
            }
            // Ako keš postoji, ostaje prikazan, greška se ignoriše.
        } catch (e: Exception) {
            if (cached.isEmpty()) {
                emit(Resource.Error(e.message ?: "Nepoznata greška."))
            }
        }
    }

    override suspend fun getPokemonDetail(id: Int): Resource<PokemonDetail> {
        return try {
            Resource.Success(api.getPokemonDetail(id).toDomain())
        } catch (e: IOException) {
            Resource.Error("Nema internet konekcije.")
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Greška pri učitavanju detalja.")
        }
    }

    override suspend fun getPokemonIdsByType(type: String): Resource<Set<Int>> {
        return try {
            val ids = api.getPokemonsByType(type).pokemon
                .map { extractIdFromUrl(it.pokemon.url) }
                .toSet()
            Resource.Success(ids)
        } catch (e: IOException) {
            Resource.Error("Nema internet konekcije.")
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Greška pri filtriranju po tipu.")
        }
    }

    override fun getFavorites(): Flow<List<Pokemon>> =
        dao.getFavorites().map { list -> list.map { it.toDomain() } }

    override fun isFavorite(id: Int): Flow<Boolean> = dao.isFavorite(id)

    override suspend fun toggleFavorite(pokemon: PokemonDetail) {
        val alreadyFavorite = dao.isFavorite(pokemon.id).first()
        if (alreadyFavorite) {
            dao.removeFavoriteById(pokemon.id)
        } else {
            dao.addFavorite(pokemon.toFavoriteEntity())
        }
    }
}
