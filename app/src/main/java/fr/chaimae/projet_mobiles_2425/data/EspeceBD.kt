package fr.chaimae.projet_mobiles_2425.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Activite::class, Animal::class, Espece::class, AssocEspeceActivite::class], version = 12)
abstract class EspeceBD : RoomDatabase(){

    abstract fun myDao(): ActiviteDao




}