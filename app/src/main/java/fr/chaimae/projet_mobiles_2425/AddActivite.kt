package fr.chaimae.projet_mobiles_2425
import android.annotation.SuppressLint
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import fr.chaimae.projet_mobiles_2425.data.Activite
import fr.chaimae.projet_mobiles_2425.model.ActiviteViewModel
import fr.chaimae.projet_mobiles_2425.model.AnimalViewModel
import java.util.Calendar
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import fr.chaimae.projet_mobiles_2425.data.AnimalAvecEspece
import kotlinx.coroutines.launch

class Acctivite() {


    @Composable
    fun SelectAnimalsMenu(
        viewModel: AnimalViewModel,
        onAnimalsSelected: (List<AnimalAvecEspece>) -> Unit
    ) {
        val coroutineScope = rememberCoroutineScope()
        var especesWithAnimals by remember {
            mutableStateOf<Map<String, List<AnimalAvecEspece>>>(
                emptyMap()
            )
        }
        var selectedAnimals by remember { mutableStateOf<List<AnimalAvecEspece>>(emptyList()) }
        var expandedMenu by remember { mutableStateOf(false) }

        // Charger les données
        LaunchedEffect(Unit) {
            coroutineScope.launch {
                viewModel.getAnimauxParEspece().collect { groupedAnimals ->
                    especesWithAnimals = groupedAnimals
                }
            }
        }

        Box {
            // Bouton pour afficher le menu
            OutlinedButton(
                onClick = { expandedMenu = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (selectedAnimals.isEmpty()) "Sélectionnez des animaux" else "${selectedAnimals.size} animaux sélectionnés")
            }

            // Menu déroulant
            DropdownMenu(
                expanded = expandedMenu,
                onDismissRequest = { expandedMenu = false }
            ) {
                especesWithAnimals.forEach { (especeNom, animaux) ->
                    // Titre de l'espèce
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                            .background(Color.LightGray)
                    ) {
                        Text(
                            text = especeNom,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(8.dp)
                        )
                    }

                    // Liste des animaux
                    animaux.forEach { animal ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp)
                                .background(Color.White)
                                .clickable {
                                    selectedAnimals = if (selectedAnimals.contains(animal)) {
                                        selectedAnimals - animal
                                    } else {
                                        selectedAnimals + animal
                                    }
                                    onAnimalsSelected(selectedAnimals)
                                }
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(
                                    checked = selectedAnimals.contains(animal),
                                    onCheckedChange = null
                                )
                                Text(
                                    text = animal.animalNom,
                                    modifier = Modifier.padding(start = 8.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    @SuppressLint("DefaultLocale")
    @Composable
    fun ajouterEvents(viewModel: ActiviteViewModel = viewModel()) {
        var titre by remember { mutableStateOf("") }
        var dateDebut by remember { mutableStateOf("") }
        var heureDebut by remember { mutableStateOf("") }
        var dateFin by remember { mutableStateOf("") }
        var heureFin by remember { mutableStateOf("") }
        var lieu by remember { mutableStateOf("") }
        var animal by remember { mutableStateOf("") }
        var description by remember { mutableStateOf("") }
        val context = LocalContext.current
        var selectionAnimaux by remember { mutableStateOf<List<AnimalAvecEspece>>(emptyList()) }
        val animalViewModel: AnimalViewModel = viewModel()

        val coroutineScope = rememberCoroutineScope()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth() // La Box occupe toute la largeur de l'écran
                    .height(120.dp)
            ) {
                OutlinedTextField(
                    value = titre,
                    onValueChange = { titre = it },
                    label = {
                        Box(
                            modifier = Modifier.fillMaxWidth(), // La Box occupe toute la largeur
                            contentAlignment = Alignment.Center // Centrer le contenu
                        ) {
                            Text("TITRE") // Texte du label centré
                        }
                    },
                    singleLine = true, // Limite la saisie à une seule ligne
                    textStyle = TextStyle(
                        fontSize = 24.sp, // Taille du texte plus grande
                        fontWeight = FontWeight.Bold, // Optionnel : rendre le texte gras
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier
                        .fillMaxWidth() // L'OutlinedTextField occupe toute la largeur de la Box
                        .align(Alignment.Center) // Optionnel : centre l'élément dans la Box
                )
                Spacer(modifier = Modifier.height(8.dp))

            }
            OutlinedButton(
                onClick = {
                    val calendar = Calendar.getInstance()
                    val annee = calendar.get(Calendar.YEAR)
                    val mois = calendar.get(Calendar.MONTH)
                    val jour = calendar.get(Calendar.DAY_OF_MONTH)
                    val heure = calendar.get(Calendar.HOUR_OF_DAY)

                    android.app.DatePickerDialog(
                        context,
                        { _, a, m, j ->
                            dateDebut =
                                "$j/${m + 1}/$a " // on met le mois a +1 car il commence a 0
                            android.app.TimePickerDialog(
                                context,
                                { _, h, min -> // Sélectionnez l'heure et les minutes
                                    val formatMin = String.format("%02d", min)
                                    heureDebut = "$dateDebut $h" + "h$formatMin"
                                    dateDebut = heureDebut // Stocke la date complète avec heure
                                },
                                calendar.get(Calendar.HOUR_OF_DAY),
                                calendar.get(Calendar.MINUTE),
                                true
                            ).show() // Format 24h
                        },
                        annee, mois, jour
                    ).show()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (dateDebut.isEmpty()) "Début de l'activité" else "DEBUT : $dateDebut")
            }
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = {
                    val calendar2 = Calendar.getInstance()
                    val annee2 = calendar2.get(Calendar.YEAR)
                    val mois2 = calendar2.get(Calendar.MONTH)
                    val jour2 = calendar2.get(Calendar.DAY_OF_MONTH)
                    val heure2 = calendar2.get(Calendar.HOUR_OF_DAY)

                    android.app.DatePickerDialog(
                        context,
                        { _, a, m, j ->
                            dateFin =
                                "$j/${m + 1}/$a " // on met le mois a +1 car il commence a 0
                            android.app.TimePickerDialog(
                                context,
                                { _, h, min -> // Sélectionnez l'heure et les minutes
                                    val formatMin2 = String.format("%02d", min)
                                    heureFin = "$dateFin $h" + "h$formatMin2"
                                    dateFin = heureFin // Stocke la date complète avec heure
                                },
                                calendar2.get(Calendar.HOUR_OF_DAY),
                                calendar2.get(Calendar.MINUTE),
                                true
                            ).show() // Format 24h
                        },
                        annee2, mois2, jour2
                    ).show()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (dateFin.isEmpty()) "Fin de l'activité" else "FIN : $dateFin")
            }
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = lieu,
                onValueChange = { lieu = it },
                label = { Text("Lieu de l'activité") },
                singleLine = true, // Limite la saisie à une seule ligne
            )
            Spacer(modifier = Modifier.height(8.dp))

            SelectAnimalsMenu(
                viewModel = animalViewModel,
                onAnimalsSelected = { selectionAnimaux = it }
            )
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (dateDebut > dateFin) {
                        Toast.makeText(
                            context,
                            "Erreur : La date de début ne peut pas être après la date de fin.",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else if (dateDebut == dateFin && heureDebut >= heureFin) {
                        Toast.makeText(
                            context,
                            "Erreur : L'heure de début doit être avant l'heure de fin si l'activité est le même jour.",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else if (titre.isNotEmpty() && dateDebut.isNotEmpty() && dateFin.isNotEmpty() && lieu.isNotEmpty()) {
                        val nouvelleActivite = Activite(
                            titre = titre,
                            dateDebut = dateDebut,
                            dateFin = dateFin,
                            lieu = lieu,
                        )
                        coroutineScope.launch {
                            // Ajouter l'activité et récupérer son ID
                            val activiteId =
                                viewModel.ajouterActiviteEtRetournerId(nouvelleActivite)

                            // Associer les espèces des animaux sélectionnés à l'activité
                            selectionAnimaux.forEach { animal ->
                                val especeId =
                                    animalViewModel.getEspeceIdForAnimal(animal.animalId) // Rechercher especeID

                                viewModel.ajouterAssocEspeceActivite(
                                    especeId = especeId, // Utiliser l'ID de l'espèce
                                    activiteId = activiteId
                                )
                            }

                            Toast.makeText(
                                context,
                                "Activité ajouté avec succès",
                                Toast.LENGTH_SHORT
                            ).show()
                            // Réinitialisation des champs après soumission
                            titre = ""
                            dateDebut = ""
                            dateFin = ""
                            lieu = ""
                        }
                    } else {
                        Toast.makeText(
                            context,
                            "Veuillez remplir tous les champs",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
            ) {
                Text("Ajouter une activité")
            }
        }
    }

    @Composable
    fun AddEvenements(
        viewModel: ActiviteViewModel = viewModel(), // ViewModel pour gérer les données des activités
        navController: NavHostController // NavController pour la navigation
    ) {
        // État pour gérer l'activité sélectionnée pour suppression
        var activeASupprimer by remember {
            mutableStateOf(
                Activite(
                    titre = "",
                    dateDebut = "",
                    dateFin = "",
                    lieu = ""
                )
            )
        }

        // Collecte des activités depuis le ViewModel
        val lesActivites by viewModel.allActivites.collectAsState(initial = emptyList())

        // État pour ouvrir ou fermer le formulaire d'ajout d'activité
        var ouvrirActivite by remember { mutableStateOf(false) }

        // État pour afficher ou non la boîte de dialogue de suppression
        var demandeSupprimer by remember { mutableStateOf(false) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Titre principal
            Text(
                text = "Calendrier",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )

            // Section supérieure : Formulaire pour ajouter une activité
            if (ouvrirActivite) {
                ajouterEvents(viewModel = viewModel) // Appel au formulaire d'ajout
                Spacer(modifier = Modifier.height(16.dp)) // Espacement
            }

            Spacer(modifier = Modifier.height(16.dp)) // Espacement entre les sections

            // Section inférieure : Liste des activités
            LazyColumn {
                items(lesActivites) { event ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                            .background(Color.Transparent),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Contenu de l'activité cliquable pour naviguer vers sa description
                        Column(
                            modifier = Modifier
                                .weight(1f) // Prend tout l'espace disponible à gauche
                                .clickable {
                                    if (event.id != null) {
                                        // Navigation vers la description en passant l'ID de l'activité
                                        navController.navigate("evenementComplet/${event.id}")
                                    } else {
                                        // Gestion du cas où l'ID est nul
                                        Log.e("AddEvenements", "L'ID de l'activité est null")
                                    }
                                }
                        ) {
                            ActiviteItem(activite = event) // Affichage de l'activité
                            ActiviteItem2(activite = event) // Deuxième style d'affichage
                        }

                        // Icône de suppression alignée à droite
                        IconButton(
                            onClick = {
                                activeASupprimer = event // Définir l'activité à supprimer
                                demandeSupprimer = true // Ouvrir la boîte de dialogue
                            }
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

        // Bouton flottant pour ouvrir le formulaire d'ajout d'une activité
        Box(modifier = Modifier.fillMaxSize()) {
            FloatingActionButton(
                onClick = { ouvrirActivite = true }, // Affiche le formulaire
                containerColor = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .align(Alignment.BottomEnd) // Position en bas à droite
                    .padding(16.dp) // Marges
            ) {
                Icon(
                    imageVector = Icons.Default.Add, // Icône +
                    contentDescription = "Ajouter une activité",
                    tint = Color.White
                )
            }
        }

        // Boîte de dialogue pour confirmer la suppression
        if (demandeSupprimer) {
            AlertDialog(
                onDismissRequest = { demandeSupprimer = false }, // Ferme la boîte
                title = { Text("Confirmer la suppression") },
                text = {
                    Text("Êtes-vous sûr de vouloir supprimer l'activité : '${activeASupprimer.titre}' ?")
                },
                confirmButton = {
                    Button(onClick = {
                        viewModel.supprimerActivite(activeASupprimer) // Supprime l'activité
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
}

@Composable
fun EventDescription(viewModel: ActiviteViewModel, animalViewModel: AnimalViewModel, id: Int?) {
    var activite by remember { mutableStateOf<Activite?>(null) }
    var animauxAssocies by remember { mutableStateOf<List<AnimalAvecEspece>>(emptyList()) }

    // Charger l'activité et les animaux associés
    LaunchedEffect(id) {
        if (id != null) {
            val loadedActivite = viewModel.getActiviteById(id)
            activite = loadedActivite

            if (loadedActivite != null) {
                animauxAssocies = viewModel.getAnimalsForActivite(loadedActivite.id)
            }
        }
    }

    // Structure principale
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Afficher le titre et la période de l'activité
        activite?.let {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                ) {
                    Text(
                        text = it.titre,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = "${it.dateDebut} - ${it.dateFin}",
                        style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.primary),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = "Lieu : ${it.lieu.ifEmpty { "Non spécifié" }}",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }
            }
        } ?: Text("Chargement des détails de l'activité...")
        Spacer(modifier = Modifier.height(44.dp))
        // Animaux associés
        Text(
            text = "Animaux associés :",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(bottom = 8.dp)
        )

        if (animauxAssocies.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Aucun animal associé à cette activité.",
                    style = MaterialTheme.typography.bodyMedium.copy(color = Color.Gray)
                )
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(animauxAssocies) { animal ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = animal.animalNom,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )
                                Text(
                                    text = "Espèce : ${animal.especeNom}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

