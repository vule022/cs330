package com.example.pokedex.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Keširana lista Pokémona u lokalnoj bazi (Room).
 * Omogućava prikaz liste i kada nema interneta (offline-first).
 */
@Entity(tableName = "pokemon")
data class PokemonEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val imageUrl: String
)
