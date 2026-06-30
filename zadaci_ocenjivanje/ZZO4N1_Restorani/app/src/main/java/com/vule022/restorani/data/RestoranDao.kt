package com.vule022.restorani.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface RestoranDao {

    @Query("SELECT * FROM restorani")
    fun sviRestorani(): Flow<List<Restoran>>

    @Insert
    suspend fun dodaj(restoran: Restoran)

    @Update
    suspend fun izmeni(restoran: Restoran)

    @Delete
    suspend fun obrisi(restoran: Restoran)
}
