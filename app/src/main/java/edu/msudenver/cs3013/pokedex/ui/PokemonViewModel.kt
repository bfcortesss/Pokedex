package edu.msudenver.cs3013.pokedex.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.msudenver.cs3013.pokedex.data.PokemonApiService
import edu.msudenver.cs3013.pokedex.data.PokemonDetail
import edu.msudenver.cs3013.pokedex.data.PokemonListItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// This class will represent the current state of the screen.
data class PokemonUiState(
    val isLoading: Boolean = false,
    val pokemonList: List<PokemonListItem> = emptyList(),
    val selectedPokemon: PokemonDetail? = null,
    val errorMessage: String? = null
)

// Extending from ViewModel which means it will get recognized as a lifecycle-aware class
// that can hold UI-related data.
class PokemonViewModel : ViewModel() {

    //Instance of API.
    private val apiService = PokemonApiService()

    private val _uiState = MutableStateFlow(PokemonUiState())
    val uiState: StateFlow<PokemonUiState> = _uiState.asStateFlow()

    init {
        loadPokemonList()
    }

    fun loadPokemonList() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val response = apiService.getPokemonList()

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    pokemonList = response.results,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to load Pokémon. Please check your internet connection."
                )
            }
        }
    }

    fun loadPokemonDetail(name: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                selectedPokemon = null,
                errorMessage = null
            )

            try {
                val pokemon = apiService.getPokemonDetail(name)

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    selectedPokemon = pokemon,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to load Pokémon details."
                )
            }
        }
    }
}