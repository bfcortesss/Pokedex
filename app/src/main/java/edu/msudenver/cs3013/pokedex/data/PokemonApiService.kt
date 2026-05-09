package edu.msudenver.cs3013.pokedex.data

// Here we will create the API Service satisfying the Ktor REST API project requirement

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class PokemonApiService {

    private val client = HttpClient(Android) {
        install(ContentNegotiation) {
            json(
                Json {
                    ignoreUnknownKeys = true
                }
            )
        }
    }

    suspend fun getPokemonList(): PokemonListResponse {
        return client.get("https://pokeapi.co/api/v2/pokemon?limit=50").body()
    }

    suspend fun getPokemonDetail(name: String): PokemonDetail {
        return client.get("https://pokeapi.co/api/v2/pokemon/$name").body()
    }
}