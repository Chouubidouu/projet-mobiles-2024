package fr.chaimae.projet_mobiles_2425.model

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.chaimae.projet_mobiles_2425.data.Animal
import fr.chaimae.projet_mobiles_2425.data.AnimalAvecEspece
import fr.chaimae.projet_mobiles_2425.data.Espece
import fr.chaimae.projet_mobiles_2425.data.AnimalBD
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class AnimalViewModel(application: Application) : AndroidViewModel(application) {
    val dao by lazy { AnimalBD.getDataBase(application).myDao()}

    val allAnimal: Flow<List<Animal>> = dao.getAllAnimaux()
    val allEspeces: Flow<List<Espece>> = dao.getAllEspeces()
    val allAnimalsWithSpecies: Flow<List<AnimalAvecEspece>> = dao.getAnimalsWithSpecies()

    init {
        viewModelScope.launch(Dispatchers.IO) {
            val especesExistantes = dao.getAllEspeces().first()

            // Supprimez les doublons s'il y en a
            val especesUniques = especesExistantes.distinctBy { it.nom }
            if (especesExistantes.size != especesUniques.size) {
                dao.deleteAllEspeces() // Supprime toutes les espèces
                especesUniques.forEach { dao.insertEspece(it) } // Réinsère les espèces uniques
            }
            // Ajoute les espèces par défaut manquantes
            val especesParDefaut = listOf("Chat", "Chien", "Hamster", "Poisson")
            especesParDefaut.forEach { especeNom ->
                if (especesUniques.none { it.nom == especeNom }) {
                    dao.insertEspece(Espece(nom = especeNom))
                }
            }
        }
    }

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

    suspend fun getOrInsertEspece(nomEspece: String): Int {
        val especeExistante = dao.getEspeceByName(nomEspece)
        return if (especeExistante != null) {
            especeExistante.id
        } else {
            val nouvelleEspece = Espece(nom = nomEspece)
            val id = dao.insertEspece(nouvelleEspece).toInt()
            id
        }
    }

    suspend fun getEspeceNomForAnimal(animalId: Int): String {
        return dao.getEspeceNomForAnimal(animalId)
    }

    suspend fun getEspeceIdForAnimal(animalId: Int): Int {
        return dao.getEspeceIdForAnimal(animalId)
    }

    fun getAnimauxParEspece(): Flow<Map<String, List<AnimalAvecEspece>>> {
        return dao.getAnimauxParEspece()
            .map { animauxParEspece ->
                animauxParEspece.groupBy { it.especeNom } // Grouper par nom d'espèce
            }
    }
}