package com.pruebas.examenunidad3.ui.screens.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import kotlin.text.get

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(
    pokemonId: Int,
    onBack: () -> Unit,
    viewModel: DetailsViewModel = hiltViewModel()
) {
    // Cargar datos al entrar
    LaunchedEffect(pokemonId) {
        viewModel.loadPokemonDetails(pokemonId)
    }

    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("") }, // Título vacío para estética limpia
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        containerColor = Color.White // Fondo base
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize()) {
            when (val currentState = state) {
                is DetailUiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is DetailUiState.Error -> {
                    Text(text = currentState.message, modifier = Modifier.align(Alignment.Center))
                }
                is DetailUiState.Success -> {
                    val pokemon = currentState.pokemon
                    val primaryType = pokemon.types.firstOrNull() ?: "normal"
                    val typeColor = getPokemonTypeColor(primaryType)

                    // 1. FONDO DE COLOR (Mitad superior)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                            .background(typeColor)
                    )

                    // 2. CONTENIDO (Mitad inferior en hoja blanca)
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 220.dp) // Empieza abajo para superponerse
                            .padding(padding)
                    ) {
                        // Imagen Superpuesta
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .offset(y = (-130).dp), // Subimos la imagen
                            contentAlignment = Alignment.Center
                        ) {
                            AsyncImage(
                                model = pokemon.imageUrl,
                                contentDescription = pokemon.name,
                                modifier = Modifier.size(250.dp)
                            )
                        }

                        // Datos en Tarjeta Blanca
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .offset(y = (-80).dp) // Subimos el contenido
                                .background(Color.White, shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                                .padding(24.dp)
                                .verticalScroll(rememberScrollState())
                        ) {
                            // Nombre y Tipos
                            Text(
                                text = pokemon.name.uppercase(),
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                pokemon.types.forEach { type ->
                                    SuggestionChip(
                                        onClick = { },
                                        label = { Text(type.uppercase(), color = Color.White) },
                                        colors = SuggestionChipDefaults.suggestionChipColors(containerColor = getPokemonTypeColor(type)),
                                        border = null,
                                        modifier = Modifier.padding(horizontal = 4.dp)
                                    )
                                }
                            }

                            // Medidas
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("${pokemon.weight / 10.0} KG", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                                    Text("Peso", color = Color.Gray)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("${pokemon.height / 10.0} M", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                                    Text("Altura", color = Color.Gray)
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))
                            Text("Estadísticas Base", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(16.dp))

                            // Barras de Progreso (La gran diferencia con tu compañero)
                            StatBar("HP", pokemon.stats["hp"] ?: 0, typeColor)
                            StatBar("ATK", pokemon.stats["attack"] ?: 0, typeColor)
                            StatBar("DEF", pokemon.stats["defense"] ?: 0, typeColor)
                            StatBar("SPD", pokemon.stats["speed"] ?: 0, typeColor)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatBar(label: String, value: Int, color: Color) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, fontWeight = FontWeight.Bold, modifier = Modifier.width(50.dp), color = Color.Gray)
        Text(text = String.format("%03d", value), modifier = Modifier.width(40.dp), fontWeight = FontWeight.Bold)
        LinearProgressIndicator(
            progress = { value / 150f }, // Normalizado (max stat suele ser ~150)
            modifier = Modifier.weight(1f).height(10.dp).padding(start = 8.dp),
            color = color,
            trackColor = color.copy(alpha = 0.2f),
        )
    }
}