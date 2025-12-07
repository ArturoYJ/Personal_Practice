package com.pruebas.examenunidad3.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.pruebas.examenunidad3.domain.models.Pokemon

@Composable
fun PokemonGridItem(
    pokemon: Pokemon,
    onClick: () -> Unit,
    onIconClick: () -> Unit,
    isFavoriteScreen: Boolean = false // Para saber si mostramos corazón o basura
) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .aspectRatio(0.8f) // Hace que sea un poco más alta que ancha (rectangular vertical)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)) // Gris muy claro
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // IMAGEN GRANDE (Tu compañero apenas usa imágenes)
                AsyncImage(
                    model = pokemon.imageUrl,
                    contentDescription = pokemon.name,
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Fit
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = pokemon.name.replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }

            // BOTÓN DE ACCIÓN (Corazón o Basura según pantalla)
            IconButton(
                onClick = onIconClick,
                modifier = Modifier
                    .align(Alignment.TopEnd) // Esquina superior derecha
                    .background(Color.White.copy(alpha = 0.7f), shape = RoundedCornerShape(50))
            ) {
                if (isFavoriteScreen) {
                    // Requisito Pizarrón: Icono Basura en Favoritos
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Borrar",
                        tint = Color.Red
                    )
                } else {
                    // Requisito Pizarrón: Icono Corazón en Home
                    Icon(
                        imageVector = if (pokemon.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorito",
                        tint = if (pokemon.isFavorite) Color.Red else Color.Gray
                    )
                }
            }
        }
    }
}