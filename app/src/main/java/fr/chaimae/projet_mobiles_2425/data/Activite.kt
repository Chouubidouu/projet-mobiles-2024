package fr.chaimae.projet_mobiles_2425.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "activities")
data class Activite(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titre: String,
    val dateDebut: String,
    val dateFin: String,
    val lieu: String,
)