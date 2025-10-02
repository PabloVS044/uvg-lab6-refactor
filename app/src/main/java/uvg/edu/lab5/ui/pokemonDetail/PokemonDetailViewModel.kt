package uvg.edu.lab5.ui.pokemonDetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import uvg.edu.lab5.data.repository.MainRepository

class PokemonDetailViewModel(
    private val repository: MainRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PokemonDetailUiState())
    val uiState: StateFlow<PokemonDetailUiState> = _uiState.asStateFlow()

    fun loadPokemonDetail(pokemonName: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            
            repository.getPokemonDetail(pokemonName).fold(
                onSuccess = { pokemonDetail ->
                    _uiState.value = _uiState.value.copy(
                        pokemonDetail = pokemonDetail,
                        isLoading = false,
                        errorMessage = null
                    )
                },
                onFailure = { exception ->
                    _uiState.value = _uiState.value.copy(
                        pokemonDetail = null,
                        isLoading = false,
                        errorMessage = exception.message ?: "Error al cargar los detalles del Pokémon"
                    )
                }
            )
        }
    }

    fun retry(pokemonName: String) {
        loadPokemonDetail(pokemonName)
    }
}
