package com.example.pokedex.domain.model

/**
 * Detaljan domenski model jednog Pokémona (ekran detalja).
 */
data class PokemonDetail(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val height: Int,
    val weight: Int,
    val baseExperience: Int,
    val types: List<String>,
    val abilities: List<String>,
    val stats: List<Stat>
)

/**
 * Jedna statistika Pokémona (npr. "hp" = 45).
 */
data class Stat(
    val name: String,
    val value: Int
)
