package com.example.pokedex.domain.model

/**
 * Domenski model jednog Pokémona u listi.
 * `data class` automatski dobija equals/hashCode/toString/copy (OOP u Kotlinu).
 */
data class Pokemon(
    val id: Int,
    val name: String,
    val imageUrl: String
)
