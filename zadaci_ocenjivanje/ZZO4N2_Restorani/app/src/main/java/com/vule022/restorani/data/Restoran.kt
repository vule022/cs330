package com.vule022.restorani.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "restorani")
data class Restoran(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val naziv: String = "",
    val lokacija: String = "",
    val tipKuhinje: String = ""
)
