package com.pruebas.examenunidad3.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.pruebas.examenunidad3.domain.models.Pokemon
@Entity(tableName = "pokemon_table")
data class PokemonEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val imageUrl: String
)

// Función de extensión para convertir de Entidad a Modelo de Dominio
fun PokemonEntity.toDomain(): Pokemon {
    return Pokemon(
        id = id,
        name = name,
        imageUrl = imageUrl,
        isFavorite = true // Si está en la DB local, es favorito
    )
}

// Función inversa: de Modelo a Entidad (para guardar)
fun Pokemon.toEntity(): PokemonEntity {
    return PokemonEntity(
        id = id,
        name = name,
        imageUrl = imageUrl
    )
}