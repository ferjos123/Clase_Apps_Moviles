import Models.PokemonResponse
import retrofit2.http.GET

interface PokemonApi {
    @GET("pokemon?limit=20")
    suspend fun getPokemons(): PokemonResponse
}
