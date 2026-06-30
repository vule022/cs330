package com.vule022.restorani

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vule022.restorani.ui.AddScreen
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

                NavHost(navController = navController, startDestination = "lista") {
                    composable("lista") {
                        ListScreen(
                            viewModel = viewModel,
                            onDodaj = { navController.navigate("dodaj") }
                        )
                    }
                    composable("dodaj") {
                        AddScreen(
                            viewModel = viewModel,
                            onGotovo = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
