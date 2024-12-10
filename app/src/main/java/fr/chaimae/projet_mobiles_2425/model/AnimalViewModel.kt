package fr.chaimae.projet_mobiles_2425.model

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.chaimae.projet_mobiles_2425.data.Animal
import fr.chaimae.projet_mobiles_2425.data.AnimalBD
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class AnimalViewModel(application: Application) : AndroidViewModel(application) {
    private val dao by lazy { AnimalBD.getDataBase(application).myDao()}

    val allAnimal: Flow<List<Animal>> = dao.getAllAnimaux()

    fun ajouter(animal: Animal) {
        viewModelScope.launch {
            try {
                dao.insert(animal)
            } catch (e: Exception) {
                Log.e("AnimalViewModel", "Erreur lors de l'ajout : ${e.message}")
            }
        }
    }

    suspend fun getAnimalById(id: Int): Animal? {
        return dao.getAnimalById(id)
    }

    fun supprimer(animal: Animal)= viewModelScope.launch{
        dao.delete(animal)
    }

    fun resetAnimals() = viewModelScope.launch {
        dao.deleteAll() // Supprime toutes les lignes de la table "animal"
    }

    fun supprimerPlusieurs(animals : List<Animal>) = viewModelScope.launch {
        dao.deleteMultiple(animals)
    }
}