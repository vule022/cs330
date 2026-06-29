package com.example.pokedex.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedex.domain.model.PokemonDetail
import com.example.pokedex.domain.repository.PokemonRepository
import com.example.pokedex.domain.util.Resource
import com.example.pokedex.ui.navigation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PokemonDetailState(
    val isLoading: Boolean = true,
    val detail: PokemonDetail? = null,
    val error: String? = null
)

/**
 * ViewModel ekrana detalja (MVVM, korutine).
 * ID Pokémona dobija iz navigacionih argumenata preko `SavedStateHandle`.
 */
@HiltViewModel
class PokemonDetailViewModel @Inject constructor(
    private val repository: PokemonRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val pokemonId: Int = checkNotNull(savedStateHandle[Screen.Detail.ARG_ID])

    private val _state = MutableStateFlow(PokemonDetailState())
    val state: StateFlow<PokemonDetailState> = _state.asStateFlow()

    /** Tok koji prati da li je ovaj Pokémon omiljen (Room + Flow). */
    val isFavorite: StateFlow<Boolean> = repository.isFavorite(pokemonId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    init {
        loadDetail()
    }

    private fun loadDetail() {
        viewModelScope.launch {
            _state.value = PokemonDetailState(isLoading = true)
            when (val result = repository.getPokemonDetail(pokemonId)) {
                is Resource.Success -> _state.value = PokemonDetailState(isLoading = false, detail = result.data)
                is Resource.Error -> _state.value = PokemonDetailState(isLoading = false, error = result.message)
                is Resource.Loading -> Unit
            }
        }
    }

    fun onToggleFavorite() {
        val detail = _state.value.detail ?: return
        viewModelScope.launch {
            repository.toggleFavorite(detail)
        }
    }
}
