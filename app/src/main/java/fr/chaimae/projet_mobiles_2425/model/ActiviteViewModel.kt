package fr.chaimae.projet_mobiles_2425.model

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import fr.chaimae.projet_mobiles_2425.data.Activite
import fr.chaimae.projet_mobiles_2425.data.ActiviteBD
import fr.chaimae.projet_mobiles_2425.data.AnimalAvecEspece
import fr.chaimae.projet_mobiles_2425.data.AssocEspeceActivite
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class ActiviteViewModel(application: Application) : AndroidViewModel(application) {
    private val dao by lazy { ActiviteBD.getDataBase(application).myDao()}


    val allActivites: Flow<List<Activite>> = dao.getAllActivite()
    val allAssocEspeceActivite: Flow<List<AssocEspeceActivite>> = dao.getAllAssocEspeceActivite()

    fun ajouterActivite(activite: Activite) {
        viewModelScope.launch {
            try {
                dao.insert(activite)
            } catch (e: Exception) {
                Log.e("ActiviteViewModel", "Erreur lors de l'ajout : ${e.message}")
            }
        }
    }

    suspend fun getActiviteById(id: Int): Activite? {
        return dao.getActiviteById(id)
    }

    suspend fun getAnimalsForActivite(activiteId: Int): List<AnimalAvecEspece> {
        return dao.getAnimalsForActivite(activiteId)
    }

    fun supprimerActivite(activite: Activite) = viewModelScope.launch {
        dao.delete(activite)
    }

    // Associer une espèce à une activité
    fun ajouterAssocEspeceActivite(especeId: Int, activiteId: Int) {
        viewModelScope.launch {
            try {
                dao.insertAssocEspeceActivite(
                    AssocEspeceActivite(
                        ActiviteId = activiteId,
                        EspeceId = especeId
                    )
                )
            } catch (e: Exception) {
                Log.e("ActiviteViewModel", "Erreur lors de l'association : ${e.message}")
            }
        }
    }

    fun ajouterActiviteEtRetournerId(activite: Activite): Int {
        return runBlocking {
            dao.insert(activite).toInt() // Retourne l'ID de l'activité insérée
        }
    }

    // Supprimer une association entre une espèce et une activité
    fun supprimerAssocEspeceActivite(especeId: Int, activiteId: Int) {
        viewModelScope.launch {
            try {
                dao.deleteAssocEspeceActivite(
                    AssocEspeceActivite(
                        ActiviteId = activiteId,
                        EspeceId = especeId
                    )
                )
            } catch (e: Exception) {
                Log.e("ActiviteViewModel", "Erreur lors de la suppression de l'association : ${e.message}")
            }
        }
    }
}