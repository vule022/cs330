package com.example.pokedex.ui.theme

import androidx.compose.ui.graphics.Color

// Osnovne boje teme (Material 3).
val PokeRed = Color(0xFFE3350D)
val PokeRedDark = Color(0xFFB71C1C)
val PokeYellow = Color(0xFFFFCB05)
val PokeBlue = Color(0xFF3B4CCA)
val PokeBlueLight = Color(0xFF6E79F5)

/**
 * Boje po tipu Pokémona; koriste se na ekranu detalja i čipovima tipova.
 * Demonstrira upotrebu Map kolekcije i funkcionalni pristup.
 */
val typeColors: Map<String, Color> = mapOf(
    "normal" to Color(0xFFA8A77A),
    "fire" to Color(0xFFEE8130),
    "water" to Color(0xFF6390F0),
    "electric" to Color(0xFFF7D02C),
    "grass" to Color(0xFF7AC74C),
    "ice" to Color(0xFF96D9D6),
    "fighting" to Color(0xFFC22E28),
    "poison" to Color(0xFFA33EA1),
    "ground" to Color(0xFFE2BF65),
    "flying" to Color(0xFFA98FF3),
    "psychic" to Color(0xFFF95587),
    "bug" to Color(0xFFA6B91A),
    "rock" to Color(0xFFB6A136),
    "ghost" to Color(0xFF735797),
    "dragon" to Color(0xFF6F35FC),
    "dark" to Color(0xFF705746),
    "steel" to Color(0xFFB7B7CE),
    "fairy" to Color(0xFFD685AD)
)

fun colorForType(type: String): Color = typeColors[type.lowercase()] ?: PokeBlue
