package edu.msudenver.cs3013.pokedex.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

//Required @Serializable data classes for th API response

@Serializable
data class PokemonListResponse(
    val results: List<PokemonListItem>
)

@Serializable
data class PokemonListItem(
    val name: String,
    val url: String
)

@Serializable
data class PokemonDetail(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val sprites: PokemonSprites,
    val types: List<PokemonTypeSlot>,
    val stats: List<PokemonStatSlot>
)

@Serializable
data class PokemonSprites(
    @SerialName("front_default")
    val frontDefault: String? = null
)

@Serializable
data class PokemonTypeSlot(
    val slot: Int,
    val type: PokemonType
)

@Serializable
data class PokemonType(
    val name: String
)

@Serializable
data class PokemonStatSlot(
    @SerialName("base_stat")
    val baseStat: Int,
    val stat: PokemonStat
)

@Serializable
data class PokemonStat(
    val name: String
)