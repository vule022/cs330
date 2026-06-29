package com.vule022.restorani.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vule022.restorani.data.Restoran

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    viewModel: RestoranViewModel,
    onDodaj: () -> Unit,
    onIzmeni: (Restoran) -> Unit
) {
    // Ucitaj listu kada se ekran prikaze
    LaunchedEffect(Unit) {
        viewModel.ucitaj()
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Restorani") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onDodaj) {
                Icon(Icons.Default.Add, contentDescription = "Dodaj")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {

            viewModel.greska?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(16.dp)
                )
            }

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(viewModel.restorani) { restoran ->
                    RestoranKartica(
                        restoran = restoran,
                        onIzmeni = { onIzmeni(restoran) },
                        onObrisi = { restoran.id?.let { viewModel.obrisi(it) } }
                    )
                }
            }
        }
    }
}

@Composable
fun RestoranKartica(
    restoran: Restoran,
    onIzmeni: () -> Unit,
    onObrisi: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = restoran.naziv, style = MaterialTheme.typography.titleLarge)
            Text(text = "Lokacija: ${restoran.lokacija}")
            Text(text = "Tip kuhinje: ${restoran.tipKuhinje}")

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.End
            ) {
                OutlinedButton(onClick = onIzmeni) {
                    Text("Izmeni")
                }
                Button(
                    onClick = onObrisi,
                    modifier = Modifier.padding(start = 8.dp)
                ) {
                    Text("Obrisi")
                }
            }
        }
    }
}
