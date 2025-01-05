package fr.chaimae.projet_mobiles_2425

import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import fr.chaimae.projet_mobiles_2425.data.Animal
import fr.chaimae.projet_mobiles_2425.model.AnimalViewModel
import kotlinx.coroutines.launch
import java.util.Calendar

@Composable
fun AddAnimalScreen(viewModel: AnimalViewModel = viewModel(), navController: NavController) {
    var nom by remember { mutableStateOf("") }
    var espece by remember { mutableStateOf("") }
    var especePerso by remember { mutableStateOf("") }
    var genre by remember { mutableStateOf("") }
    //var photo by remember { mutableStateOf<Uri?>(null) }

    var expandedEspece by remember { mutableStateOf(false) } // Contrôle de l'affichage du menu déroulant

    var expandedGenre by remember { mutableStateOf(false) }
    var datedeNaissance by remember { mutableStateOf("") }

    val coroutineScope = rememberCoroutineScope()

    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    val especes = viewModel.allEspeces.collectAsState(initial = emptyList()).value
    val optionsGenre = listOf("Mâle", "Femelle")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Champ texte pour le nom
        OutlinedTextField(
            value = nom,
            onValueChange = { nom = it },
            label = { Text("Nom") },
            singleLine = true, // Limite la saisie à une seule ligne
            modifier = Modifier.fillMaxWidth()
        )

        // Menu déroulant pour l'espèce
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = { expandedEspece = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (espece.isEmpty()) "Sélectionnez une espèce" else espece)
            }
            DropdownMenu(
                expanded = expandedEspece,
                onDismissRequest = { expandedEspece = false },
                modifier = Modifier
                    .heightIn(max = 200.dp) // Fixer une hauteur raisonnable
            ) {
                // Activer le défilement si nécessaire
                especes.forEach { e ->
                    DropdownMenuItem(
                        onClick = {
                            espece = e.nom
                            expandedEspece = false
                        },
                        text = {
                            Text(e.nom)
                        }
                    )
                }
                // Option "autre"
                DropdownMenuItem(
                    onClick = {
                        espece = "autre"
                        expandedEspece = false
                    },
                    text = {
                        Text("autre")
                    }
                )
            }
        }
        // Afficher une barre de texte si "autre" est sélectionné
        if (espece == "autre") {
            Spacer(modifier = Modifier.height(8.dp)) // Espacement entre le menu et le champ
            OutlinedTextField(
                value = especePerso,
                onValueChange = { especePerso = it },
                label = { Text("Entrez l'espèce de votre animal") },
                singleLine = true, // Limite la saisie à une seule ligne
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Menu déroulant pour le genre
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = { expandedGenre = true }, // Ouvrir le menu
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (genre.isEmpty()) "Sélectionnez le genre" else genre)
            }
            DropdownMenu(
                expanded = expandedGenre,
                onDismissRequest = { expandedGenre = false } // Fermer le menu
            ) {
                optionsGenre.forEach { option ->
                    DropdownMenuItem(
                        onClick = {
                            genre = option // Met à jour l'option sélectionnée
                            expandedGenre = false // Ferme le menu
                        },
                        text = {
                            Text(option) // Texte de l'option
                        }
                    )
                }
            }
        }
        OutlinedButton(
            onClick = {
                val annee = calendar.get(Calendar.YEAR)
                val mois = calendar.get(Calendar.MONTH)
                val jour = calendar.get(Calendar.DAY_OF_MONTH)

                android.app.DatePickerDialog(
                    context,
                    { _, a, m, j ->
                        datedeNaissance =
                            "$j/${m + 1}/$a" // on met le mois a +1 car il commence a 0
                    },
                    annee, mois, jour
                ).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (datedeNaissance.isEmpty()) "Date de naissance de l'animal" else datedeNaissance)
        }

        Spacer(modifier = Modifier.height(16.dp))


        // Bouton pour ajouter l'animal
        Button(
            onClick = {
                if (nom.isNotEmpty() && espece.isNotEmpty() && genre.isNotEmpty()) {
                    val especeNom = if (espece == "autre") especePerso else espece
                    coroutineScope.launch {
                        val especeId = viewModel.getOrInsertEspece(especeNom)
                        val newAnimal = Animal(
                            nom = nom,
                            date = datedeNaissance,
                            especeID = especeId,
                            genre = genre
                        )
                        viewModel.ajouter(newAnimal, especeNom)

                        // Réinitialisation des champs
                        nom = ""
                        datedeNaissance = ""
                        espece = ""
                        genre = ""
                        navController.navigate("home")
                    }
                }
            },
        ) {
            Text("Ajouter l'animal")
        }
    }
}

