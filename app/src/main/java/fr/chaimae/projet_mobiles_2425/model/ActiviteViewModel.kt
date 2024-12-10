package fr.chaimae.projet_mobiles_2425.model

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import fr.chaimae.projet_mobiles_2425.data.Activite
import fr.chaimae.projet_mobiles_2425.data.ActiviteBD
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class ActiviteViewModel(application: Application) : AndroidViewModel(application) {
    private val dao by lazy { ActiviteBD.getDataBase(application).myDao()}

    val allActivites: Flow<List<Activite>> = dao.getAllActivite()

    fun ajouterActivite(activite: Activite) {
        viewModelScope.launch {
            try {
                dao.insert(activite)
            } catch (e: Exception) {
                Log.e("ActiviteViewModel", "Erreur lors de l'ajout : ${e.message}")
            }
        }
    }

    fun supprimerActivite(activite: Activite) = viewModelScope.launch {
        dao.delete(activite)
    }
}