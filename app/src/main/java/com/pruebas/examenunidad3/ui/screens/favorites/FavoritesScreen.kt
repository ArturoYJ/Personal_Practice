package com.pruebas.examenunidad3.ui.screens.favorites

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.pruebas.examenunidad3.ui.components.PokemonGridItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen( // Cambiado a Plural para evitar confusión
    onNavigateToDetail: (Int) -> Unit,
    viewModel: FavoritesViewModel = hiltViewModel()
) {
    val favorites by viewModel.favorites.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis Favoritos") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Red,
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        if (favorites.isEmpty()) {
            Text(
                text = "Aún no tienes favoritos",
                modifier = Modifier.padding(padding).padding(16.dp)
            )
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(8.dp),
                modifier = Modifier.padding(padding)
            ) {
                // Esto funcionará ahora gracias al import manual de arriba
                items(favorites) { pokemon ->
                    PokemonGridItem(
                        pokemon = pokemon,
                        onClick = { onNavigateToDetail(pokemon.id) },
                        onIconClick = { viewModel.deleteFavorite(pokemon) },
                        isFavoriteScreen = true
                    )
                }
            }
        }
    }
}