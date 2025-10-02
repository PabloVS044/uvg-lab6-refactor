package uvg.edu.lab5.ui.pokemonList

import uvg.edu.lab5.data.models.Pokemon

data class PokemonListUiState(
    val pokemonList: List<Pokemon> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
