package com.pruebas.examenunidad3.data.remote.models

import com.google.gson.annotations.SerializedName

data class PokemonDetailDto(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val types: List<TypeSlot>,
    val stats: List<StatSlot>
)

data class TypeSlot(
    val type: TypeName
)

data class TypeName(
    val name: String
)

data class StatSlot(
    @SerializedName("base_stat") val baseStat: Int,
    val stat: StatName
)

data class StatName(
    val name: String
)