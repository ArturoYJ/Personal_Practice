package com.pruebas.examenunidad3.domain.models

data class Pokemon(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val isFavorite: Boolean = false
)