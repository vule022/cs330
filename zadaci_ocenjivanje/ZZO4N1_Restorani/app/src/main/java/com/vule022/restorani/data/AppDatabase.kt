package com.vule022.restorani.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Restoran::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun restoranDao(): RestoranDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val baza = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "restorani.db"
                ).build()
                INSTANCE = baza
                baza
            }
        }
    }
}
