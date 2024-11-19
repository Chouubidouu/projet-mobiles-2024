package fr.chaimae.projet_mobiles_2425

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import fr.chaimae.projet_mobiles_2425.model.AnimalViewModel
import fr.chaimae.projet_mobiles_2425.ui.theme.Projet_mobiles_2425Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Projet_mobiles_2425Theme {
                MonEcran()
            }
        }
    }
}

@Composable
fun MonEcran(/*model: AnimalViewModel= viewModel()*/){
    // probleme view a gerer pour linstant
    var demandeSupprimer by remember { mutableStateOf(false) }

    Column(modifier=Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top){
        Text(text = "Animaux Domestiques",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.fillMaxWidth()
            .padding(16.dp),
            fontSize = 30.sp,
            textAlign = TextAlign.Center)
        //AfficherPersonnes(personnes)
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp)
        ){}
    }
}



