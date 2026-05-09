package edu.msudenver.cs3013.pokedex.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun PokemonDetailScreen(
    viewModel: PokemonViewModel,
    pokemonName: String,
    onBackClick: () -> Unit
) {
    // Observe the same ViewModel state used by the list screen.
    val uiState by viewModel.uiState.collectAsState()

    // When this screen receives a Pokémon name from navigation,
    // load the matching Pokémon detail from the API.
    LaunchedEffect(pokemonName) {
        viewModel.loadPokemonDetail(pokemonName)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Basic back button that returns the user to the list screen.
        Button(
            onClick = onBackClick
        ) {
            Text("Back")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Display loading, error, or successful detail data.
        when {
            uiState.isLoading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }

            uiState.errorMessage != null -> {
                Text(
                    text = uiState.errorMessage ?: "Unknown error",
                    color = MaterialTheme.colorScheme.error
                )
            }

            uiState.selectedPokemon != null -> {
                val pokemon = uiState.selectedPokemon!!

                Text(
                    text = pokemon.name.replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.headlineLarge
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Coil loads the Pokémon sprite image from the API URL.
                AsyncImage(
                    model = pokemon.sprites.frontDefault,
                    contentDescription = pokemon.name,
                    modifier = Modifier
                        .size(160.dp)
                        .align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.padding(vertical = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("ID: ${pokemon.id}")
                        Text("Height: ${pokemon.height}")
                        Text("Weight: ${pokemon.weight}")

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Types:",
                            style = MaterialTheme.typography.titleMedium
                        )

                        // Display the selected Pokémon's type information.
                        pokemon.types.forEach { typeSlot ->
                            Text("- ${typeSlot.type.name.replaceFirstChar { it.uppercase() }}")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Base Stats",
                    style = MaterialTheme.typography.titleLarge
                )

                // Display the selected Pokémon's base stats.
                pokemon.stats.forEach { statSlot ->
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        Text(
                            text = statSlot.stat.name.replaceFirstChar { it.uppercase() } + ": "
                        )
                        Text(
                            text = statSlot.baseStat.toString()
                        )
                    }
                }
            }
        }
    }
}