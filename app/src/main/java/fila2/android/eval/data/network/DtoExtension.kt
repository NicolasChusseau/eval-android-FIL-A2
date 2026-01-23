package fila2.android.eval.data.network

import fila2.android.eval.data.network.dto.response.RecipeCategoryResponse
import fila2.android.eval.data.network.dto.response.RecipeListResponse
import fila2.android.eval.domain.model.Recipe
import fila2.android.eval.domain.model.RecipeCategory

fun RecipeCategoryResponse.toDomain(): List<RecipeCategory> {
    return this.categories.map {
        RecipeCategory(
            name = it.strCategory,
            imageUrl = it.strCategoryThumb
        )
    }
}

fun RecipeListResponse.toDomain(): List<Recipe> {
    return this.meals.map {
        Recipe(
            id = it.idMeal,
            name = it.strMeal,
            imageUrl = it.strMealThumb
        )
    }
}