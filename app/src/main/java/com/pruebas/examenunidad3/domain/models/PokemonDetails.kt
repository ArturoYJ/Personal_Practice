package com.pruebas.examenunidad3.domain.models

data class PokemonDetail(
        val id: Int,
        val name: String,
        val height: Int,
        val weight: Int,
        val types: List<String>,
        val stats: Map<String, Int>,
        val imageUrl: String
)