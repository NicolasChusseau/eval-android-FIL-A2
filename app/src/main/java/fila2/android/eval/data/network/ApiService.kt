package fila2.android.eval.data.network

import fila2.android.eval.data.network.dto.response.RecipeCategoryResponse
import fila2.android.eval.data.network.dto.response.RecipeDetailsResponse
import fila2.android.eval.data.network.dto.response.RecipeListResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("categories.php")
    suspend fun findCategories(): RecipeCategoryResponse

    @GET("filter.php")
    suspend fun findRecipes(@Query("c") category: String): RecipeListResponse

    @GET("lookup.php")
    suspend fun findRecipeDetails(@Query("i") id: Int): RecipeDetailsResponse

}