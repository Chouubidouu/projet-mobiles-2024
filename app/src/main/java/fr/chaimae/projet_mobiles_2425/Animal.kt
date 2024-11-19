package fr.chaimae.projet_mobiles_2425

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class Animal(val nom: String, val espece: String) {
    var selected by mutableStateOf(false)
}