package fr.chaimae.projet_mobiles_2425.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "espece")
data class Espece (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nom: String
)

