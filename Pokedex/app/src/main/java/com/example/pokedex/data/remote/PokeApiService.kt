package com.example.pokedex.data.remote

import com.example.pokedex.data.remote.dto.PokemonDetailDto
import com.example.pokedex.data.remote.dto.PokemonListResponseDto
import com.example.pokedex.data.remote.dto.TypeResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Retrofit definicija PokeAPI servisa (rad sa API).
 * Bazni URL se postavlja u NetworkModule: https://pokeapi.co/api/v2/
 */
interface PokeApiService {

    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int = 151,
        @Query("offset") offset: Int = 0
    ): PokemonListResponseDto

    @GET("pokemon/{id}")
    suspend fun getPokemonDetail(
        @Path("id") id: Int
    ): PokemonDetailDto

    @GET("type/{name}")
    suspend fun getPokemonsByType(
        @Path("name") name: String
    ): TypeResponseDto

    companion object {
        const val BASE_URL = "https://pokeapi.co/api/v2/"
    }
}
