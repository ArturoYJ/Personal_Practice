package com.pruebas.examenunidad3.ui.screens.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pruebas.examenunidad3.data.repository.PokemonRepository
import com.pruebas.examenunidad3.domain.models.PokemonDetail
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import androidx.compose.foundation.lazy.grid.items

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val repository: PokemonRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState

    fun loadPokemonDetails(id: Int) {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            try {
                val detail = repository.getPokemonDetail(id)
                _uiState.value = DetailUiState.Success(detail)
            } catch (e: Exception) {
                _uiState.value = DetailUiState.Error("Error al cargar: ${e.message}")
            }
        }
    }
}

sealed class DetailUiState {
    object Loading : DetailUiState()
    data class Success(val pokemon: PokemonDetail) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}