package uvg.edu.lab5.ui.pokemonDetail

import uvg.edu.lab5.data.models.PokemonDetail

data class PokemonDetailUiState(
    val pokemonDetail: PokemonDetail? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
