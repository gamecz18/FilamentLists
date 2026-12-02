package cz.g18.filamentlists.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface SpoolmanApi {

    @GET("filaments.json")
    suspend fun getFilaments(): List<CatalogFilamentDto>

    companion object {
        private const val BASE_URL = "https://donkie.github.io/SpoolmanDB/"

        fun create(): SpoolmanApi =
            Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(SpoolmanApi::class.java)
    }
}