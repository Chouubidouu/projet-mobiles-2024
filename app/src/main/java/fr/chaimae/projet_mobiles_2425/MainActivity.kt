package fr.chaimae.projet_mobiles_2425

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import fr.chaimae.projet_mobiles_2425.data.Animal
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

@Composable
fun MainApp() {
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
            composable("home") { HomeScreen() }
            composable("add_animal") { AddAnimalScreen(navController = navController) }
            composable("events") { EventsScreen() }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar() {
    TopAppBar(
        title = { Text("Animaux Domestiques",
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
fun AnimalItem(animal: Animal, modifier: Modifier = Modifier) {
    Text(
        text = animal.nom,
        style = MaterialTheme.typography.bodyLarge.copy(
            fontWeight = FontWeight.Bold, fontSize = 20.sp)
            /*text = "Prénom : ${animal.nom} \nespèce : ${animal.espece}",
            modifier = Modifier.padding(vertical = 8.dp)*/
    )
    Text( text = animal.espece,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

@Composable
fun HomeScreen(viewModel: AnimalViewModel = viewModel()) {
    val animals by viewModel.allAnimal.collectAsState(initial = emptyList()) // Flow des animaux
    var demandeSupprimer by remember { mutableStateOf(false) }
    var animalASupprimer by remember { mutableStateOf<Animal>(Animal(nom = "", date = "", espece = "", genre = "")) }
    //var animauxASupprimer by remember { mutableStateOf(mutableSetOf<Animal>()) } // selectionner plusieurs animaux
    //var selectionMode by remember { mutableStateOf(false) } // mode de selection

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

        // Boutons pour la sélection et la suppression
        /*Row(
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
        //fin*/


        LazyColumn {
            items(animals) { animal ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .background(Color.Transparent),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    AnimalItem(
                        animal = animal,
                        modifier = Modifier
                            .weight(1f)
                            //.align(Alignment.CenterVertically)
                    )

                    IconButton(
                        onClick = {
                            animalASupprimer = animal
                            demandeSupprimer = true
                        },
                        modifier = Modifier.padding(start = 110.dp)
                    ){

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


    @Composable
    fun AddAnimalScreen(viewModel: AnimalViewModel = viewModel(), navController: NavController) {
        var nom by remember { mutableStateOf("") }
        var espece by remember { mutableStateOf("") }
        var especePerso by remember { mutableStateOf("") }
        var genre by remember { mutableStateOf("") }

        var expandedEspece by remember { mutableStateOf(false) } // Contrôle de l'affichage du menu déroulant

        var expandedGenre by remember { mutableStateOf(false) }
        var datedeNaissance by remember { mutableStateOf("") }


        val context = LocalContext.current
        val calendar = Calendar.getInstance()

        val optionsEspece = listOf("Chat", "Chien", "Hamster", "Poisson", "autre")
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
                    onClick = { expandedEspece = true }, // Ouvrir le menu
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (espece.isEmpty()) "Sélectionnez une espèce" else espece)
                }
                DropdownMenu(
                    expanded = expandedEspece,
                    onDismissRequest = { expandedEspece = false } // Fermer le menu
                ) {
                    optionsEspece.forEach { option ->
                        DropdownMenuItem(
                            onClick = {
                                espece = option // Met à jour l'option sélectionnée
                                expandedEspece = false // Ferme le menu
                            },
                            text = {
                                Text(option) // Texte de l'option
                            }
                        )
                    }
                }
            }
            if (espece == "autre") {
                OutlinedTextField(
                    value = especePerso,
                    onValueChange = { especePerso = it },
                    label = { Text("entrez l'espèce de votre animal ici") },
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
                        if (espece == "autre") {
                            val newAnimal = Animal(
                                nom = nom,
                                date = datedeNaissance,
                                espece = especePerso,
                                genre = genre
                            )
                            viewModel.ajouter(newAnimal)
                        } else {
                            val newAnimal = Animal(
                                nom = nom,
                                date = datedeNaissance,
                                espece = espece,
                                genre = genre
                            )
                            viewModel.ajouter(newAnimal)
                        }

                        // Réinitialisation des champs
                        nom = ""
                        datedeNaissance = ""
                        espece = ""
                        genre = ""
                        navController.navigate("home")
                    }
                },
            ) {
                Text("Ajouter l'animal")
            }
        }
    }

    @Composable
    fun EventsScreen() {
        // Placeholder pour les événements
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = "Écran des Événements")
        }
    }


