package com.example.pokedex.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.pokedex.data.local.entity.FavoriteEntity
import com.example.pokedex.data.local.entity.PokemonEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO: pristup lokalnoj bazi. Upiti koji vraćaju `Flow` automatski emituju
 * nove vrednosti kada se podaci promene (Room + Flow).
 */
@Dao
interface PokemonDao {

    // --- Keš liste ---

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPokemon(pokemon: List<PokemonEntity>)

    @Query("SELECT * FROM pokemon ORDER BY id ASC")
    suspend fun getCachedPokemon(): List<PokemonEntity>

    // --- Omiljeni ---

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(favorite: FavoriteEntity)

    @Delete
    suspend fun removeFavorite(favorite: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE id = :id")
    suspend fun removeFavoriteById(id: Int)

    @Query("SELECT * FROM favorites ORDER BY id ASC")
    fun getFavorites(): Flow<List<FavoriteEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE id = :id)")
    fun isFavorite(id: Int): Flow<Boolean>
}
