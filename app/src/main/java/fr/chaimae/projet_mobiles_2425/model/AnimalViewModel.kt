package fr.chaimae.projet_mobiles_2425.model

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.chaimae.projet_mobiles_2425.data.Activite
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
            try {
                val especesParDefaut = listOf("Chat", "Chien", "Hamster", "Poisson")
                val especesExistantes = dao.getAllEspeces().first()

                especesParDefaut.forEach { especeNom ->
                    if (especesExistantes.none { it.nom == especeNom }) {
                        dao.insertEspece(Espece(nom = especeNom))
                        Log.d("AnimalViewModel", "Espèce ajoutée : $especeNom")
                    }
                }
            } catch (e: Exception) {
                Log.e("AnimalViewModel", "Erreur lors de l'initialisation des espèces : ${e.message}")
            }
        }
    }

    fun ajouter(animal: Animal, especeNom: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                // Vérifiez si l'espèce existe déjà
                val especeExistante = dao.getEspeceByName(especeNom)

                // Récupérez ou insérez l'espèce
                val especeId = if (especeExistante != null) {
                    especeExistante.id
                } else {
                    val nouvelleEspece = Espece(nom = especeNom)
                    dao.insertEspece(nouvelleEspece).toInt()
                }

                // Ajoutez l'animal avec le bon especeID
                val nouvelAnimal = animal.copy(especeID = especeId)
                dao.insert(nouvelAnimal)

                Log.d("AnimalViewModel", "Animal ajouté avec succès : ${nouvelAnimal.nom}, especeID=${nouvelAnimal.especeID}")
            } catch (e: Exception) {
                Log.e("AnimalViewModel", "Erreur lors de l'ajout de l'animal et de l'espèce : ${e.message}")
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
        return especeExistante?.id ?: dao.insertEspece(Espece(nom = nomEspece)).toInt()
    }

    suspend fun getEspeceNomForAnimal(animalId: Int): String {
        return dao.getEspeceNomForAnimal(animalId)
    }

    suspend fun getEspeceIdForAnimal(animalId: Int): Int {
        return dao.getEspeceIdForAnimal(animalId)
    }

    fun getAnimauxParEspece(): Flow<Map<String, List<AnimalAvecEspece>>> {
        return dao.getAnimauxParEspece().map { animauxParEspece ->
            animauxParEspece.groupBy { it.especeNom } // Grouper par nom d'espèce
        }
    }

    fun getActivitiesForAnimal(animalId: Int, onResult: (List<Activite>) -> Unit) {
        viewModelScope.launch {
            try {
                // Récupérer l'animal par son ID
                val animal = dao.getAnimalById(animalId)
                if (animal != null) {
                    // Récupérer les activités liées à l'espèce de cet animal
                    val activities = dao.getActivitiesForEspece(animal.especeID)
                    onResult(activities)
                } else {
                    Log.e("AnimalViewModel", "Animal introuvable pour l'ID $animalId")
                    onResult(emptyList())
                }
            } catch (e: Exception) {
                Log.e("AnimalViewModel", "Erreur lors de la récupération des activités : ${e.message}")
                onResult(emptyList())
            }
        }
    }
}