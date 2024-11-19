package fr.chaimae.projet_mobiles_2425.data

import androidx.room.Entity
import androidx.room.PrimaryKey



@Entity(tableName = "animal")
data class Animal (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nom: String,
    val type: String,
    val date: String,
    val espece: String,
    // variable pour les photos
    val genre: String
)
