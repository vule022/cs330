package com.example.pokedex.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * Odgovor sa `GET /pokemon?limit=&offset=`.
 * Pojedinačni element nosi samo ime i URL; ID se izvlači iz URL-a (vidi mapere).
 */
data class PokemonListResponseDto(
    @SerializedName("count") val count: Int,
    @SerializedName("next") val next: String?,
    @SerializedName("previous") val previous: String?,
    @SerializedName("results") val results: List<PokemonListItemDto>
)

data class PokemonListItemDto(
    @SerializedName("name") val name: String,
    @SerializedName("url") val url: String
)
