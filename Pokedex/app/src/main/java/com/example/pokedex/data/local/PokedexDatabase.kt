package com.example.pokedex.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.pokedex.data.local.entity.FavoriteEntity
import com.example.pokedex.data.local.entity.PokemonEntity

/**
 * Room baza podataka. Sadrži tabele za keš liste i omiljene Pokémone.
 */
@Database(
    entities = [PokemonEntity::class, FavoriteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class PokedexDatabase : RoomDatabase() {
    abstract fun pokemonDao(): PokemonDao

    companion object {
        const val NAME = "pokedex.db"
    }
}
