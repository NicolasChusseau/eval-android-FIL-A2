package fila2.android.eval.data.repository

import fila2.android.eval.data.network.ApiClient
import fila2.android.eval.data.network.ApiService
import fila2.android.eval.data.network.toDomain
import fila2.android.eval.domain.model.Recipe
import fila2.android.eval.domain.model.RecipeCategory
import fila2.android.eval.domain.model.RecipeDetails
import fila2.android.eval.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow

class RecipeRepositoryImpl(
    private val apiService: ApiService = ApiClient.create()
) : RecipeRepository {

    override suspend fun findCategories(): Flow<Result<List<RecipeCategory>>> = flow {
        val response = apiService.findCategories()
        emit(Result.success(response.toDomain()))
    }.catch { e ->
        emit(Result.failure(e))
    }

    override suspend fun findRecipes(category: String): Flow<Result<List<Recipe>>> = flow {
        val response = apiService.findRecipes(category)
        emit(Result.success(response.toDomain()))
    }.catch { e ->
        emit(Result.failure(e))
    }

    override suspend fun findRecipeDetail(id: Int): Flow<Result<RecipeDetails>> = flow {
        val response = apiService.findRecipeDetails(id)
        emit(Result.success(response.toDomain()))
    }.catch { e ->
        emit(Result.failure(e))
    }
}