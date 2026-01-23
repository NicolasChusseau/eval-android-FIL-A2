package fila2.android.eval.domain.repository

import fila2.android.eval.domain.model.Recipe
import fila2.android.eval.domain.model.RecipeCategory
import fila2.android.eval.domain.model.RecipeDetails
import kotlinx.coroutines.flow.Flow

interface RecipeRepository {

    suspend fun findCategories(): Flow<Result<List<RecipeCategory>>>

    suspend fun findRecipes(category: String): Flow<Result<List<Recipe>>>

    suspend fun findRecipeDetail(id: Int): Flow<Result<List<RecipeDetails>>>

}