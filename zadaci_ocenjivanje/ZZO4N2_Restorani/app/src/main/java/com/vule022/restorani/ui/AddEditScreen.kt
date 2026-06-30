package com.vule022.restorani.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vule022.restorani.data.Restoran

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditScreen(
    viewModel: RestoranViewModel,
    postojeci: Restoran?,
    onGotovo: () -> Unit
) {
    var naziv by remember { mutableStateOf(postojeci?.naziv ?: "") }
    var lokacija by remember { mutableStateOf(postojeci?.lokacija ?: "") }
    var tipKuhinje by remember { mutableStateOf(postojeci?.tipKuhinje ?: "") }

    val naslov = if (postojeci == null) "Dodaj restoran" else "Izmeni restoran"

    Scaffold(
        topBar = { TopAppBar(title = { Text(naslov) }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = naziv,
                onValueChange = { naziv = it },
                label = { Text("Naziv") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = lokacija,
                onValueChange = { lokacija = it },
                label = { Text("Lokacija") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )
            OutlinedTextField(
                value = tipKuhinje,
                onValueChange = { tipKuhinje = it },
                label = { Text("Tip kuhinje") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            Button(
                onClick = {
                    if (postojeci == null) {
                        viewModel.dodaj(
                            Restoran(
                                naziv = naziv,
                                lokacija = lokacija,
                                tipKuhinje = tipKuhinje
                            )
                        )
                    } else {
                        viewModel.izmeni(
                            postojeci.copy(
                                naziv = naziv,
                                lokacija = lokacija,
                                tipKuhinje = tipKuhinje
                            )
                        )
                    }
                    onGotovo()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                Text("Sacuvaj")
            }
        }
    }
}
