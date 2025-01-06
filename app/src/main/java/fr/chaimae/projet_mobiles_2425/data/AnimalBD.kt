package fr.chaimae.projet_mobiles_2425.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Animal::class, Espece::class, AssocEspeceActivite::class, Activite::class], version = 10)
abstract class AnimalBD : RoomDatabase(){

    abstract fun myDao(): AnimalDao

    companion object {
        @Volatile
        private var instance: AnimalBD? = null
        fun getDataBase(c: Context): AnimalBD {
            if (instance != null) return instance!!
            val db = Room.databaseBuilder(c.applicationContext, AnimalBD::class.java, "animal")
                .fallbackToDestructiveMigration().build()
            instance = db
            return instance!!
        }
    }
}