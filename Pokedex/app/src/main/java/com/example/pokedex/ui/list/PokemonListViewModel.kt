package com.example.pokedex.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedex.domain.model.Pokemon
import com.example.pokedex.domain.repository.PokemonRepository
import com.example.pokedex.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Stanje ekrana liste (State u Compose).
 */
data class PokemonListState(
    val isLoading: Boolean = false,
    val pokemons: List<Pokemon> = emptyList(),
    val error: String? = null,
    val searchQuery: String = "",
    val selectedType: String? = null
)

/**
 * ViewModel liste (MVVM). Spaja podatke iz repozitorijuma sa tekućim
 * tekstom pretrage i izabranim tipom (elementom) i izlaže jedinstveno
 * `StateFlow` stanje UI sloju. Filtriranje se radi funkcionalno (`filter`).
 */
@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class PokemonListViewModel @Inject constructor(
    private val repository: PokemonRepository
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")

    /** Izabrani tip kao API naziv (npr. "water"); null = bez filtera po elementu. */
    private val selectedType = MutableStateFlow<String?>(null)

    /**
     * Skup ID-jeva za izabrani tip. Pri promeni izbora prvo emituje Loading,
     * pa rezultat sa mreže. Kad nema izabranog tipa, emituje null (nema filtera).
     */
    private val typeFilter = selectedType.flatMapLatest { type ->
        if (type == null) flowOf<Resource<Set<Int>>?>(null)
        else flow {
            emit(Resource.Loading)
            emit(repository.getPokemonIdsByType(type))
        }
    }

    val state: StateFlow<PokemonListState> =
        combine(
            repository.getPokemonList(),
            searchQuery,
            selectedType,
            typeFilter
        ) { listResource, query, type, typeResult ->
            when (listResource) {
                is Resource.Loading ->
                    PokemonListState(isLoading = true, searchQuery = query, selectedType = type)

                is Resource.Error ->
                    PokemonListState(error = listResource.message, searchQuery = query, selectedType = type)

                is Resource.Success -> {
                    // 1) Filter po izabranom tipu (ako postoji).
                    val afterType = when (typeResult) {
                        null -> listResource.data
                        is Resource.Loading ->
                            return@combine PokemonListState(
                                isLoading = true, searchQuery = query, selectedType = type
                            )
                        is Resource.Error ->
                            return@combine PokemonListState(
                                error = typeResult.message, searchQuery = query, selectedType = type
                            )
                        is Resource.Success ->
                            listResource.data.filter { it.id in typeResult.data }
                    }

                    // 2) Filter po imenu (pretraga).
                    val filtered =
                        if (query.isBlank()) afterType
                        else afterType.filter { it.name.contains(query, ignoreCase = true) }

                    PokemonListState(pokemons = filtered, searchQuery = query, selectedType = type)
                }
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = PokemonListState(isLoading = true)
        )

    fun onSearchQueryChange(query: String) {
        searchQuery.value = query
    }

    /** Klik na čip tipa; ponovni klik na isti tip ga isključuje (toggle). */
    fun onTypeSelected(apiName: String) {
        selectedType.value = if (selectedType.value == apiName) null else apiName
    }
}
