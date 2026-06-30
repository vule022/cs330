package com.vule022.restorani.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.vule022.restorani.data.AppDatabase
import com.vule022.restorani.data.Restoran
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RestoranViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getInstance(application).restoranDao()

    val restorani: StateFlow<List<Restoran>> = dao.sviRestorani()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun dodaj(restoran: Restoran) {
        viewModelScope.launch {
            dao.dodaj(restoran)
        }
    }

    fun izmeni(restoran: Restoran) {
        viewModelScope.launch {
            dao.izmeni(restoran)
        }
    }

    fun obrisi(restoran: Restoran) {
        viewModelScope.launch {
            dao.obrisi(restoran)
        }
    }
}
