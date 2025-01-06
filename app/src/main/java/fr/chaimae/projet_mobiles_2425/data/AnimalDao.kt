package fr.chaimae.projet_mobiles_2425.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import fr.chaimae.projet_mobiles_2425.data.Animal
import kotlinx.coroutines.flow.Flow


@Dao
interface AnimalDao {
    @Query("SELECT * FROM animal")
    fun getAllAnimaux(): Flow<List<Animal>>

    @Query("SELECT * FROM animal WHERE nom= :nom") //recherche par le nom
    fun getAnimalName(nom: String): Flow<Animal>

    @Query("SELECT * FROM animal WHERE id = :id")
    suspend fun getAnimalById(id: Int): Animal?

    @Insert
    suspend fun insert(animal: Animal)

    @Delete
    suspend fun delete(animal: Animal)

    @Query("DELETE FROM animal")
    suspend fun deleteAll()

    @Query("DELETE FROM espece")
    suspend fun deleteAllEspeces()

    @Delete
    suspend fun deleteMultiple(animals: List<Animal>)

    @Query("SELECT * FROM espece")
    fun getAllEspeces(): Flow<List<Espece>>

    @Query("SELECT espece.nom FROM animal INNER JOIN espece ON animal.especeID = espece.id WHERE animal.id = :animalId")
    suspend fun getEspeceNomForAnimal(animalId: Int): String

    // trouve l’ID de l’espèce associée à un animal
    @Query("SELECT especeID FROM animal WHERE id = :animalId LIMIT 1")
    suspend fun getEspeceIdForAnimal(animalId: Int): Int

    // les animaux associer a cette espece
    @Query("""
        SELECT espece.nom AS especeNom, espece.id AS especeId, animal.id AS animalId, animal.nom AS animalNom
        FROM animal
        JOIN espece ON animal.especeID = espece.id
    """)
    fun getAnimalsWithSpecies(): Flow<List<AnimalAvecEspece>>

    @Query("SELECT * FROM espece WHERE nom = :nom LIMIT 1")
    suspend fun getEspeceByName(nom: String): Espece?

    @Insert
    suspend fun insertEspece(espece: Espece): Long

    @Query("""
    SELECT espece.nom AS especeNom, animal.id AS animalId, animal.nom AS animalNom
    FROM animal 
    INNER JOIN espece ON animal.especeID = espece.id
    ORDER BY espece.nom, animal.nom
""")
    fun getAnimauxParEspece(): Flow<List<AnimalAvecEspece>>

    @Query("""
    SELECT activite.* 
    FROM activite
    INNER JOIN assocEspeceActivite ON activite.id = assocEspeceActivite.ActiviteId
    WHERE assocEspeceActivite.EspeceId = :especeId
""")
    suspend fun getActivitiesForEspece(especeId: Int): List<Activite>
}

