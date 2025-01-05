package fr.chaimae.projet_mobiles_2425.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Activite::class, Espece::class, AssocEspeceActivite::class, Animal::class], version = 7)
abstract class ActiviteBD : RoomDatabase(){

    abstract fun myDao(): ActiviteDao

    companion object {
        @Volatile
        private var instance: ActiviteBD? = null
        fun getDataBase(context: Context): ActiviteBD {
            return instance ?: synchronized(this) {
                val db = Room.databaseBuilder(context.applicationContext,
                    ActiviteBD::class.java,
                    "activities"
                ).fallbackToDestructiveMigration().build()
                instance = db
                db
            }
        }
    }
}