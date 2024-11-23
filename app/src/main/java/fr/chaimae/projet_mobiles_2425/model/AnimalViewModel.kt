package fr.chaimae.projet_mobiles_2425.model

import android.app.Application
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

    fun ajouter(animal: Animal)= viewModelScope.launch{
        dao.insert(animal)
    }

    fun supprimer(animal: Animal)= viewModelScope.launch{
        dao.delete(animal)
    }
}