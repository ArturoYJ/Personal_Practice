package com.pruebas.examenunidad3.data.repository

import com.pruebas.examenunidad3.data.local.PokemonDao
import com.pruebas.examenunidad3.data.local.toDomain
import com.pruebas.examenunidad3.data.local.toEntity
import com.pruebas.examenunidad3.data.remote.PokeApiService
import com.pruebas.examenunidad3.domain.models.Pokemon
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton
import com.pruebas.examenunidad3.domain.models.PokemonDetail

@Singleton
class PokemonRepository @Inject constructor(
    private val api: PokeApiService,
    private val dao: PokemonDao
) {
    // 1. Obtener lista desde la API (Internet)
    suspend fun getPokemonList(limit: Int, offset: Int): List<Pokemon> {
        val response = api.getPokemonList(limit, offset)
        return response.results.map { dto ->
            // Truco: Extraer ID de la URL "https://pokeapi.co/api/v2/pokemon/25/"
            val id = dto.url.split("/").dropLast(1).last().toInt()
            val imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png"

            // Verificamos si ya es favorito en la DB local
            val isFav = dao.isPokemonFavorite(id)

            Pokemon(id = id, name = dto.name, imageUrl = imageUrl, isFavorite = isFav)
        }
    }

    // 2. Obtener SOLO los favoritos (Base de Datos Local)
    fun getFavoritePokemon(): Flow<List<Pokemon>> {
        return dao.getAllFavorites().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    // 3. Guardar/Eliminar favorito (Lógica del corazón/basura)
    suspend fun toggleFavorite(pokemon: Pokemon) {
        val exists = dao.isPokemonFavorite(pokemon.id)
        if (exists) {
            dao.deleteFavorite(pokemon.toEntity())
        } else {
            dao.insertFavorite(pokemon.toEntity())
        }
    }

    // Función específica para el botón de basura (borrar directo)
    suspend fun removeFavorite(pokemonId: Int) {
        dao.deleteFavoriteById(pokemonId)
    }

    suspend fun getPokemonDetail(id: Int): PokemonDetail {
        // En PokeAPI se puede buscar por ID o Nombre. Usamos el ID directamente.
        val dto = api.getPokemonDetail(id.toString())

        // Mapeo manual para limpiar los datos antes de que lleguen a la UI
        return PokemonDetail(
            id = dto.id,
            name = dto.name,
            height = dto.height,
            weight = dto.weight,
            types = dto.types.map { it.type.name },
            stats = dto.stats.associate { it.stat.name to it.baseStat },
            imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/${dto.id}.png"
        )
    }
}