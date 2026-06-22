package com.example.pokedex.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * Odgovor sa `GET /type/{name}`: lista Pokémona koji pripadaju datom tipu.
 * Koristi se za filtriranje liste po elementu (voda, vatra, ...).
 */
data class TypeResponseDto(
    @SerializedName("pokemon") val pokemon: List<TypePokemonSlotDto>
)

data class TypePokemonSlotDto(
    @SerializedName("pokemon") val pokemon: NamedApiResourceDto
)
