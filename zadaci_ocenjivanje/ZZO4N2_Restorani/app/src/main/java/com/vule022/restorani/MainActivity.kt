package com.vule022.restorani

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vule022.restorani.data.Restoran
import com.vule022.restorani.ui.AddEditScreen
import com.vule022.restorani.ui.ListScreen
import com.vule022.restorani.ui.RestoranViewModel
import com.vule022.restorani.ui.theme.RestoraniTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RestoraniTheme {
                val navController = rememberNavController()
                val viewModel: RestoranViewModel = viewModel()

                // restoran koji se trenutno menja (null = dodavanje novog)
                var selektovani by remember { mutableStateOf<Restoran?>(null) }

                NavHost(navController = navController, startDestination = "lista") {
                    composable("lista") {
                        ListScreen(
                            viewModel = viewModel,
                            onDodaj = {
                                selektovani = null
                                navController.navigate("forma")
                            },
                            onIzmeni = { restoran ->
                                selektovani = restoran
                                navController.navigate("forma")
                            }
                        )
                    }
                    composable("forma") {
                        AddEditScreen(
                            viewModel = viewModel,
                            postojeci = selektovani,
                            onGotovo = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
