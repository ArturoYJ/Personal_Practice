package com.pruebas.examenunidad3.ui.screens.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pruebas.examenunidad3.data.repository.PokemonRepository
import com.pruebas.examenunidad3.domain.models.Pokemon
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val repository: PokemonRepository
) : ViewModel() {

    // Estado de la UI: Una lista de Pokémon
    private val _favorites = MutableStateFlow<List<Pokemon>>(emptyList())
    val favorites: StateFlow<List<Pokemon>> = _favorites.asStateFlow()

    init {
        loadFavorites()
    }

    private fun loadFavorites() {
        viewModelScope.launch {
            repository.getFavoritePokemon().collectLatest { lista ->
                _favorites.value = lista
            }
        }
    }

    // Esta función la llamarás cuando le den click al icono de BASURA
    fun deleteFavorite(pokemon: Pokemon) {
        viewModelScope.launch {
            repository.removeFavorite(pokemon.id)
            // La lista se actualiza sola gracias al Flow del repositorio
        }
    }
}