package fr.chaimae.projet_mobiles_2425

//import coil.compose.AsyncImage
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.unit.dp
import fr.chaimae.projet_mobiles_2425.data.Animal
import fr.chaimae.projet_mobiles_2425.model.AnimalViewModel


class DescriptionAnimal {
}

@Composable
fun DescriptionScreen(viewModel: AnimalViewModel, id: Int?) {
    var animal by remember { mutableStateOf<Animal?>(null) }
    var especeNom by remember { mutableStateOf<String>("") }

    // Charger l'animal depuis la base de données
    LaunchedEffect(id) {
        if (id != null) {
            val loadedAnimal = viewModel.getAnimalById(id)
            animal = loadedAnimal

            // Une fois l'animal chargé, récupérer le nom de l'espèce
            if (loadedAnimal != null) {
                especeNom = viewModel.getEspeceNomForAnimal(loadedAnimal.id)
            }
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Afficher le nom de l'animal
        Text(
            text = animal?.nom ?: "",
            style = MaterialTheme.typography.headlineMedium
        )
        // Afficher le nom de l'espèce récupéré
        Text(text = "Espèce : $especeNom")
        // Afficher la date de naissance
        Text(text = "Date de naissance : ${animal?.date ?: ""}")
        // Afficher le genre
        Text(text = "Genre : ${animal?.genre ?: ""}")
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