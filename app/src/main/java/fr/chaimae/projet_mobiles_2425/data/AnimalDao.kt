package fr.chaimae.projet_mobiles_2425.data

import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import fr.chaimae.projet_mobiles_2425.data.Animal
import kotlinx.coroutines.flow.Flow

interface AnimalDao {
    @Query("SELECT * FROM animal")
    fun getAllAnimaux(): Flow<List<Animal>>

    @Insert
    fun insert(animal: Animal)

    @Delete
    fun delete(animal: Animal)
}

