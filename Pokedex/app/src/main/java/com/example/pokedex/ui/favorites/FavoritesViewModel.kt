package com.example.pokedex.ui.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedex.domain.model.Pokemon
import com.example.pokedex.domain.repository.PokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * ViewModel ekrana omiljenih.
 * Direktno izlaže tok omiljenih iz baze kao `StateFlow`; lista se sama
 * ažurira kada se nešto doda/ukloni iz omiljenih.
 */
@HiltViewModel
class FavoritesViewModel @Inject constructor(
    repository: PokemonRepository
) : ViewModel() {

    val favorites: StateFlow<List<Pokemon>> = repository.getFavorites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}
