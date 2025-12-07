package com.pruebas.examenunidad3.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.pruebas.examenunidad3.ui.components.PokemonGridItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToDetail: (Int) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val pokemonList by viewModel.filteredList.collectAsState()
    val searchText by viewModel.searchText.collectAsState()

    Scaffold(
        topBar = {
            // Buscador integrado en la barra superior (Más limpio que una pantalla aparte)
            OutlinedTextField(
                value = searchText,
                onValueChange = viewModel::onSearchTextChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text("Buscar Pokémon...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                shape = MaterialTheme.shapes.medium
            )
        }
    ) { padding ->
        // LA GRILLA (Diferencia clave con tu compañero)
        LazyVerticalGrid(
            columns = GridCells.Fixed(2), // 2 Columnas
            contentPadding = PaddingValues(8.dp),
            modifier = Modifier.padding(padding)
        ) {
            items(pokemonList) { pokemon ->
                PokemonGridItem(
                    pokemon = pokemon,
                    onClick = { onNavigateToDetail(pokemon.id) },
                    onIconClick = { viewModel.toggleFavorite(pokemon) },
                    isFavoriteScreen = false // Muestra Corazón
                )
            }
        }
    }
} {
}