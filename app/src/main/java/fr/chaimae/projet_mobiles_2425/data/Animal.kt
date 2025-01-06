package fr.chaimae.projet_mobiles_2425.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "animal",
    foreignKeys = [ForeignKey(
        entity = Espece::class,
        parentColumns = ["id"],
        childColumns = ["especeID"],
        onDelete = ForeignKey.CASCADE
    )],
)

data class Animal (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nom: String,
    val date: String,
    val especeID: Int,
    val genre: String
    //val imageUrl: String? // URL de l'image de l'animal
)
