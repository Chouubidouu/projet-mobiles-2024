package fr.chaimae.projet_mobiles_2425.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ActiviteDao {

    @Query("SELECT * FROM activities")
    fun getAllActivite(): Flow<List<Activite>>

    @Insert
    suspend fun insert(activity: Activite) : Long

    @Delete
    suspend fun delete(activity: Activite)

    @Insert
    suspend fun insertAssocEspeceActivite(assocEspeceActivite: AssocEspeceActivite)

    @Delete
    suspend fun deleteAssocEspeceActivite(assocEspeceActivite: AssocEspeceActivite)
}