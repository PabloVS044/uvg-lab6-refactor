package uvg.edu.lab5.data.repository

import uvg.edu.lab5.data.models.Pokemon
import uvg.edu.lab5.data.models.PokemonDetail
import uvg.edu.lab5.data.remote.ApiService

class MainRepository(
    private val apiService: ApiService
) {
    suspend fun getPokemonList(limit: Int = 100): Result<List<Pokemon>> {
        return try {
            val response = apiService.getPokemonList(limit)
            Result.success(response.results)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getPokemonDetail(name: String): Result<PokemonDetail> {
        return try {
            val response = apiService.getPokemonDetail(name)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
