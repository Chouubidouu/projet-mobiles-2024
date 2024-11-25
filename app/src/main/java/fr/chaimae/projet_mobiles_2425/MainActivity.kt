package fr.chaimae.projet_mobiles_2425

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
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
            composable("add_animal") { AddAnimalScreen() }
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
            modifier = Modifier.fillMaxWidth().padding(16.dp),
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
            selected = currentRoute == "add_animal",
            onClick = { navController.navigate("add_animal") },
            icon = { Icon(Icons.Default.Add, contentDescription = "Ajouter") },
            label = { Text("Ajouter") }
        )
        NavigationBarItem(
            selected = currentRoute == "home",
            onClick = { navController.navigate("home") },
            icon = { Icon(Icons.Default.Home, contentDescription = "Accueil") },
            label = { Text("Accueil") }
        )
        NavigationBarItem(
            selected = currentRoute == "events",
            onClick = { navController.navigate("events") },
            icon = { Icon(painter = painterResource(R.drawable.calendar), contentDescription = "Événements") },
            label = { Text("Événements") }
        )
    }
}

@Composable
fun HomeScreen(viewModel: AnimalViewModel = viewModel()) {
    val animals by viewModel.allAnimal.collectAsState(initial = emptyList()) // Flow des animaux
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Liste des Animaux",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        )

        LazyColumn {
            items(animals) { animal ->}
        }
    }
}

@Composable
fun AnimalItem(animal: Animal) {
    Text(
        text = "${animal.nom} (${animal.espece})",
        style = MaterialTheme.typography.bodyLarge,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

@Composable
fun AddAnimalScreen() {
    // Placeholder pour ajouter un animal
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "Écran Ajouter un Animal")
    }
}

@Composable
fun EventsScreen() {
    // Placeholder pour les événements
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "Écran des Événements")
    }
}



