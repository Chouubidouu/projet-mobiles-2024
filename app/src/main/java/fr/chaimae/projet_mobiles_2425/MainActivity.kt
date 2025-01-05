package fr.chaimae.projet_mobiles_2425

import fr.chaimae.projet_mobiles_2425.AddAnimalScreen

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import java.util.Calendar
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.google.firebase.events.Event
import fr.chaimae.projet_mobiles_2425.data.Activite
import fr.chaimae.projet_mobiles_2425.data.Animal
import fr.chaimae.projet_mobiles_2425.data.AnimalAvecEspece
import fr.chaimae.projet_mobiles_2425.data.AnimalDao
import fr.chaimae.projet_mobiles_2425.model.ActiviteViewModel
import fr.chaimae.projet_mobiles_2425.model.AnimalViewModel
import fr.chaimae.projet_mobiles_2425.ui.theme.Projet_mobiles_2425Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Projet_mobiles_2425Theme {
                MainApp()
            }
        }
    }
}
// récupérer la fonction de la clase activite pour pouvoir ajouter des evenements
val activiteScreen = Acctivite()

@Composable
fun MainApp(
    AnimalviewModel: AnimalViewModel = viewModel(),
    ActiviteviewModel: ActiviteViewModel = viewModel()
) {
    val navController = rememberNavController()
    Scaffold(
        topBar = { AppTopBar() },
        bottomBar = { AppBottomBar(navController) }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("home") {
                HomeScreen(navController = navController)
            }
            composable("add_animal") {
                AddAnimalScreen(navController = navController)
            }
            composable("events") {
                activiteScreen.AddEvenements(
                    viewModel = ActiviteviewModel,
                    navController = navController // Passer le même NavController
                )
            }
            composable(
                route = "description/{animalId}",
                arguments = listOf(navArgument("animalId") { type = NavType.IntType })
            ) { backStackEntry ->
                val animalId = backStackEntry.arguments?.getInt("animalId")
                if (animalId != null) {
                    DescriptionScreen(AnimalviewModel, id = animalId)
                } else {
                    Log.e("MainApp", "animalId is null in description/{animalId}")
                }
            }
            composable(
                route = "evenementComplet/{eventId}",
                arguments = listOf(navArgument("eventId") { type = NavType.IntType })
            ) { backStackEntry ->
                val eventId = backStackEntry.arguments?.getInt("eventId")
                if (eventId != null) {
                    EventDescription(
                        ActiviteviewModel,
                        AnimalviewModel,
                        id = eventId
                    )
                } else {
                    Log.e("MainApp", "eventId is null in evenementComplet/{eventId}")
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar() {
    TopAppBar(
        title = { Text("Mes Animaux Domestiques",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            fontSize = 30.sp,
            textAlign = TextAlign.Center)
        },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun AppBottomBar(navController: NavHostController) {
    NavigationBar {
        val currentRoute = navController.currentBackStackEntry?.destination?.route
        NavigationBarItem(
            selected = currentRoute == "events",
            onClick = { navController.navigate("events") },
            icon = { Icon(painter = painterResource(R.drawable.calendar), contentDescription = "Événements") },
            label = { Text("Événements") }
        )
        NavigationBarItem(
            selected = currentRoute == "home",
            onClick = { navController.navigate("home") },
            icon = { Icon(Icons.Default.Home, contentDescription = "Accueil") },
            label = { Text("Accueil") }
        )
        NavigationBarItem(
            selected = currentRoute == "add_animal",
            onClick = { navController.navigate("add_animal") },
            icon = { Icon(Icons.Default.Add, contentDescription = "Ajouter") },
            label = { Text("Ajouter") }
        )
    }
}

@Composable
fun HomeScreen(viewModel: AnimalViewModel = viewModel(), navController: NavHostController) {
    val animals by viewModel.allAnimal.collectAsState(initial = emptyList()) // Flow des animaux
    var demandeSupprimer by remember { mutableStateOf(false) }
    var animalASupprimer by remember { mutableStateOf<Animal>(Animal(nom = "", date = "", especeID = 0, genre = ""/*, imageUrl = null*/)) }
    val context = LocalContext.current
    var descriptionA by remember { mutableStateOf<Animal?>(null) }
    //var animauxASupprimer by remember { mutableStateOf(mutableSetOf<Animal>()) } // selectionner plusieurs animaux
    //var selectionMode by remember { mutableStateOf(false) } // mode de selection
    var demanderReset by remember { mutableStateOf(false) }
    val dao = viewModel.dao

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Liste des Animaux",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )
        Box(modifier = Modifier.fillMaxWidth()){
            Button(onClick = {demanderReset = true }) {
                Text("Reinitialiser la liste de vos animaux")

            }
        }
        if (demanderReset) {
            AlertDialog(
                onDismissRequest = { demanderReset = false }, // Fermer la boîte
                title = { Text("Confirmer la réinitialisation") },
                text = {
                    Text("Êtes-vous sûr de vouloir reinitialiser la liste des animaux ?")
                },
                confirmButton = {
                    Button(onClick = {
                        viewModel.resetAnimals() // Supprime TOUT
                        demanderReset = false // Ferme la boîte
                    }) {
                        Text("reinitialiser")
                    }
                },
                dismissButton = {
                    Button(onClick = {
                        demanderReset = false // Annule la suppression
                    }) {
                        Text("Annuler")
                    }
                }
            )
        }
        // Boutons pour la sélection et la suppression
        /*
        Row(

            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = { selectionMode = !selectionMode },
                modifier = Modifier.weight(1f)
            ) {
                Text(if (selectionMode) "Annuler sélection" else "Sélectionner")
            }

            Button(
                onClick = {
                    viewModel.supprimerPlusieurs(animauxASupprimer.toList())
                    animauxASupprimer.clear()
                    selectionMode = false
                },
                enabled = animauxASupprimer.isNotEmpty(),
                modifier = Modifier.weight(1f)
            ) {
                Text("Supprimer")
            }
        }
        */

        LazyColumn {
            items(animals) { animal ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .background(Color.Transparent),
                    verticalAlignment = Alignment.CenterVertically // Alignement vertical des éléments
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f) // Permet à cet élément de prendre tout l'espace disponible à gauche
                            .padding(8.dp)
                            .background(Color.Transparent)
                            .clickable {
                                navController.navigate("description/${animal.id}")
                            }
                    ) {
                        AnimalItem(
                            animal = animal,
                            dao = dao,
                        )
                    }

                    // Bouton de suppression aligné à droite
                    IconButton(
                        onClick = {
                            animalASupprimer = animal
                            demandeSupprimer = true
                        },
                        modifier = Modifier.padding(end = 8.dp) // Ajoute une marge à droite
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Supprimer",
                            tint = Color.Red
                        )
                    }
                }
            }
        }
    }
    Box(modifier = Modifier.fillMaxSize()) {
        FloatingActionButton(
            onClick = { parametreAppli() }, // Navigation vers la page des paramètres
            containerColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .align(Alignment.BottomEnd) // Positionner en bas à droite
                .padding(16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Settings, // Icône des paramètres
                contentDescription = "setting",
                tint = Color.White
            )
        }
    }

    /*Button(
onClick = {
    viewModel.supprimerPlusieurs(animauxASupprimer.toList())
    animauxASupprimer.clear()
    selectionMode = false
},
enabled = animauxASupprimer.isNotEmpty(),
modifier = Modifier.fillMaxWidth()
) {
Text("Supprimer les animaux sélectionnés")
}*/

    // Afficher la boîte de dialogue de confirmation si demandé
    if (demandeSupprimer) {
        AlertDialog(
            onDismissRequest = { demandeSupprimer = false }, // Fermer la boîte
            title = { Text("Confirmer la suppression") },
            text = {
                Text("Êtes-vous sûr de vouloir supprimer l'animal '${animalASupprimer.nom}' ?")
            },
            confirmButton = {
                Button(onClick = {
                    viewModel.supprimer(animalASupprimer) // Supprime l'animal
                    demandeSupprimer = false // Ferme la boîte
                }) {
                    Text("Supprimer")
                }
            },
            dismissButton = {
                Button(onClick = {
                    demandeSupprimer = false // Annule la suppression
                }) {
                    Text("Annuler")
                }
            }
        )
    }
}

fun parametreAppli() {
    TODO("Not yet implemented")
}

@Composable
fun AnimalItem(animal: Animal, dao: AnimalDao, modifier: Modifier = Modifier) {
    var especeNom by remember { mutableStateOf("") }
    LaunchedEffect(animal.id) {
        especeNom = dao.getEspeceNomForAnimal(animal.id)
    }
    // Construction de la Map avec les données de l'animal
    val animalData = mapOf(
        "nom" to animal.nom,
        "especeNom" to especeNom,
    )
    Card(
        modifier = modifier
            .fillMaxWidth(0.85f)
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = modifier.padding(8.dp)) {
            Text(
                text = animalData["nom"] as? String ?: "",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                ),
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Espèce : ${animalData["especeNom"] as? String ?: ""}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun ActiviteItem(activite: Activite, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(
                text = activite.titre,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                ),
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Début : ${activite.dateDebut}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun ActiviteItem2(activite: Activite, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(
                text = activite.titre,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                ),
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Fin : ${activite.dateFin}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}


