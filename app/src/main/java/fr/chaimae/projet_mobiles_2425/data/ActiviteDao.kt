package fr.chaimae.projet_mobiles_2425.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ActiviteDao {

    @Query("SELECT * FROM activite")
    fun getAllActivite(): Flow<List<Activite>>

    @Query("SELECT * FROM assocEspeceActivite")
    fun getAllAssocEspeceActivite(): Flow<List<AssocEspeceActivite>>

    @Insert
    suspend fun insert(activity: Activite) : Long

    @Delete
    suspend fun delete(activity: Activite)

    @Insert
    suspend fun insertAssocEspeceActivite(assocEspeceActivite: AssocEspeceActivite)

    @Delete
    suspend fun deleteAssocEspeceActivite(assocEspeceActivite: AssocEspeceActivite)

    // Vérifie si une espèce existe par son ID
    @Query("SELECT * FROM espece WHERE id = :especeId LIMIT 1")
    suspend fun getEspeceById(especeId: Int): Espece?

    // Vérifie si une activité existe par son ID
    @Query("SELECT * FROM activite WHERE id = :activiteId LIMIT 1")
    suspend fun getActiviteById(activiteId: Int): Activite?

    @Query("""SELECT animal.id AS animalId, animal.nom AS animalNom, espece.nom AS especeNom
    FROM animal
    INNER JOIN espece ON animal.especeID = espece.id
    INNER JOIN assocEspeceActivite ON espece.id = assocEspeceActivite.EspeceId
    WHERE assocEspeceActivite.ActiviteId = :activiteId""")
    suspend fun getAnimalsForActivite(activiteId: Int): List<AnimalAvecEspece>
}