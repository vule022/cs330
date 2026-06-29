package com.vule022.restorani.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vule022.restorani.data.Restoran
import com.vule022.restorani.data.RetrofitClient
import kotlinx.coroutines.launch

class RestoranViewModel : ViewModel() {

    var restorani by mutableStateOf<List<Restoran>>(emptyList())
        private set

    var greska by mutableStateOf<String?>(null)
        private set

    fun ucitaj() {
        viewModelScope.launch {
            try {
                restorani = RetrofitClient.api.getRestorani()
                greska = null
            } catch (e: Exception) {
                greska = "Greska pri ucitavanju: ${e.message}"
            }
        }
    }

    fun dodaj(restoran: Restoran, onGotovo: () -> Unit) {
        viewModelScope.launch {
            try {
                RetrofitClient.api.addRestoran(restoran)
                ucitaj()
                onGotovo()
            } catch (e: Exception) {
                greska = "Greska pri dodavanju: ${e.message}"
            }
        }
    }

    fun izmeni(id: String, restoran: Restoran, onGotovo: () -> Unit) {
        viewModelScope.launch {
            try {
                RetrofitClient.api.updateRestoran(id, restoran)
                ucitaj()
                onGotovo()
            } catch (e: Exception) {
                greska = "Greska pri izmeni: ${e.message}"
            }
        }
    }

    fun obrisi(id: String) {
        viewModelScope.launch {
            try {
                RetrofitClient.api.deleteRestoran(id)
                ucitaj()
            } catch (e: Exception) {
                greska = "Greska pri brisanju: ${e.message}"
            }
        }
    }
}
