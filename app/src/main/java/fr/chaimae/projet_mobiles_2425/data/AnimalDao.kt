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

    @Delete
    suspend fun deleteMultiple(animals: List<Animal>)
}

