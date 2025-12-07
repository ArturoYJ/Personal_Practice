package com.pruebas.examenunidad3.domain.models

data class PokemonDetail(
        val id: Int,
        val name: String,
        val height: Int,
        val weight: Int,
        val types: List<String>, // Ej: ["fire", "flying"]
        val stats: Map<String, Int>, // Ej: "hp" -> 45
        val imageUrl: String
)