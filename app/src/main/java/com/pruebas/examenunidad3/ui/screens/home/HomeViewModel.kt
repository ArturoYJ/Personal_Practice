package com.pruebas.examenunidad3.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pruebas.examenunidad3.data.repository.PokemonRepository
import com.pruebas.examenunidad3.domain.models.Pokemon
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: PokemonRepository
) : ViewModel() {

    private val _pokemonList = MutableStateFlow<List<Pokemon>>(emptyList())
    val pokemonList: StateFlow<List<Pokemon>> = _pokemonList

    // Para el buscador
    private val _searchText = MutableStateFlow("")
    val searchText: StateFlow<String> = _searchText

    // Lista filtrada que ve la UI
    private val _filteredList = MutableStateFlow<List<Pokemon>>(emptyList())
    val filteredList: StateFlow<List<Pokemon>> = _filteredList

    init {
        loadPokemon()
    }

    fun loadPokemon() {
        viewModelScope.launch {
            try {
                // Traemos 50 para que se vea bien la grilla
                val list = repository.getPokemonList(limit = 50, offset = 0)
                _pokemonList.value = list
                _filteredList.value = list
            } catch (e: Exception) {
                // Manejar error
            }
        }
    }

    fun onSearchTextChange(text: String) {
        _searchText.value = text
        if (text.isEmpty()) {
            _filteredList.value = _pokemonList.value
        } else {
            _filteredList.value = _pokemonList.value.filter {
                it.name.contains(text, ignoreCase = true)
            }
        }
    }

    fun toggleFavorite(pokemon: Pokemon) {
        viewModelScope.launch {
            repository.toggleFavorite(pokemon)
            // Actualizamos la UI localmente para ver el cambio inmediato del corazón
            val updatedList = _pokemonList.value.map {
                if (it.id == pokemon.id) it.copy(isFavorite = !it.isFavorite) else it
            }
            _pokemonList.value = updatedList
            // Re-aplicar filtro si hay búsqueda
            onSearchTextChange(_searchText.value)
        }
    }
}