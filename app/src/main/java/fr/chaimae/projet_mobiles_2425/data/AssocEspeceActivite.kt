package fr.chaimae.projet_mobiles_2425.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "assocEspeceActivite",
    primaryKeys = ["ActiviteId", "EspeceId"],
    foreignKeys = [
        ForeignKey(
            entity = Activite::class,
            parentColumns = ["id"],
            childColumns = ["ActiviteId"],
            onDelete = ForeignKey.CASCADE // Supprime les associations si l'activité est supprimée
        ),
        ForeignKey(
            entity = Espece::class,
            parentColumns = ["id"],
            childColumns = ["EspeceId"],
            onDelete = ForeignKey.CASCADE // Supprime les associations si l'espèce est supprimée
        )
    ],
    indices = [Index(value = ["ActiviteId"]), Index(value = ["EspeceId"])]
)

data class AssocEspeceActivite (
    val ActiviteId: Int,
    val EspeceId: Int
)