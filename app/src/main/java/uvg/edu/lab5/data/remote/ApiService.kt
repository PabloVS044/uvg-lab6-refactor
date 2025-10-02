package uvg.edu.lab5.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import uvg.edu.lab5.data.models.PokemonResponse
import uvg.edu.lab5.data.models.PokemonDetail

interface ApiService {
    @GET("pokemon")
    suspend fun getPokemonList(@Query("limit") limit: Int): PokemonResponse

    @GET("pokemon/{name}")
    suspend fun getPokemonDetail(@Path("name") name: String): PokemonDetail
}
