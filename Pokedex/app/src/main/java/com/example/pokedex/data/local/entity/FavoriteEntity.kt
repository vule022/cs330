package com.example.pokedex.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Omiljeni Pokémon koji je korisnik sačuvao. Trajno se čuva u bazi
 * i dostupan je offline.
 */
@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val imageUrl: String
)
