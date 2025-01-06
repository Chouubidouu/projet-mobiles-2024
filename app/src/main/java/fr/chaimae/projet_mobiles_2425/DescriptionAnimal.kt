package fr.chaimae.projet_mobiles_2425

//import coil.compose.AsyncImage

import android.net.Uri
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import fr.chaimae.projet_mobiles_2425.data.Activite
import fr.chaimae.projet_mobiles_2425.data.Animal
import fr.chaimae.projet_mobiles_2425.model.ActiviteViewModel
import fr.chaimae.projet_mobiles_2425.model.AnimalViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale


class DescriptionAnimal {
}

fun calculerAge(dateDeNaissance: String): Int? {
    return try {
        // format de la date
        val format = SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE)
        val dateNaissance = format.parse(dateDeNaissance) ?: return null
        // calendrier basé sur la date de naissance
        val calendrierNaissance = Calendar.getInstance().apply { time = dateNaissance }
        // obtenir la date actuelle sous forme de calendrier
        val dateActuel = Calendar.getInstance()
        var age = dateActuel.get(Calendar.YEAR) - calendrierNaissance.get(Calendar.YEAR)
        // vérifier si l'anniversaire de cette année est déjà passé
        if (dateActuel.get(Calendar.DAY_OF_YEAR) < calendrierNaissance.get(Calendar.DAY_OF_YEAR)) {
            age--
        }
        age
    } catch (e: Exception) {
        null
    }
}

@Composable
fun DescriptionScreen(viewModel: AnimalViewModel, id: Int?) {
    var animal by remember { mutableStateOf<Animal?>(null) }
    var especeNom by remember { mutableStateOf<String>("") }
    var activites by remember { mutableStateOf<List<Activite>>(emptyList()) }
    var age = calculerAge(animal?.date ?: "")

    // Charger l'animal depuis la base de données
    LaunchedEffect(id) {
        if (id != null) {
            val loadedAnimal = viewModel.getAnimalById(id)
            animal = loadedAnimal

            // Une fois l'animal chargé, récupérer le nom de l'espèce
            if (loadedAnimal != null) {
                especeNom = viewModel.getEspeceNomForAnimal(loadedAnimal.id) // recup nom de l'espece
                viewModel.getActivitiesForAnimal(loadedAnimal.id) { result ->
                    activites = result
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        // Afficher le nom de l'animal
        Text(
            text = animal?.nom ?: "",
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 34.sp,
                color = Color(0xFF00008B) // Bleu foncé (Code couleur Hex)
            ),
        )
        Spacer(modifier = Modifier.height(16.dp))
        // Afficher le nom de l'espèce récupéré
        Text(text = "Espèce :\n $especeNom",
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
        )
        Spacer(modifier = Modifier.height(10.dp))
        // Afficher la date de naissance et l'âge sur la même ligne
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Ligne pour Date de naissance et age
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start // Aligner le texte à gauche
            ) {
                Text(
                    text = "Date de naissance : \n ${animal?.date ?: ""} ",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(end = 44.dp) // Espacement entre les deux valeurs
                )
                if (age != null) {
                    if (age > 1) {
                        Text(
                            text = "Âge : $age ans",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    } else {
                        Text(
                            text = "Âge :  $age an",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        // Afficher le genre
        Text(text = "Genre : \n ${animal?.genre ?: ""}",
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
        )

        Spacer(modifier = Modifier.height(44.dp))
        Text(
            text = "Activités associées :",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(bottom = 8.dp)
        )
        if (activites.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Aucune activité associée à cette animal.",
                    style = MaterialTheme.typography.bodyMedium.copy(color = Color.Gray)
                )
            }
        } else {
            Spacer(modifier = Modifier.height(10.dp))
            LazyColumn {
                // TODO essayer de faire marcher les ID
                items(activites) { activite ->
                    Text(text = activite.titre
                    )
                }
            }
        }
    }
}

/*@Composable
fun ImportImage(){
    // Stocker l'image selectionnée
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imageUri = uri // Mettre à jour l'état avec l'URI sélectionnée
    }

    //Charger l'image
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .padding(bottom = 16.dp)
        ) {
            if (imageUri != null) {
                AsyncImage(
                    model = imageUri,
                    contentDescription = "Image sélectionnée",
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Text(
                    text = "Aucune image sélectionnée",
                )
            }
        }
        Button(onClick = { launcher.launch("image/*") }) {
            Text("Importer une image")
        }

    }
}*/