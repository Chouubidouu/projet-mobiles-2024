package fr.chaimae.projet_mobiles_2425.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "activite")

data class Activite(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nom: String,
    val dateDébut: String,
    val dateFin: String,
    val lieu: String,
    val animal: String,
    val description: String
)