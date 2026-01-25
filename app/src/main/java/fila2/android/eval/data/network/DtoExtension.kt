package fila2.android.eval.data.network

import fila2.android.eval.data.network.dto.response.RecipeCategoryResponse
import fila2.android.eval.data.network.dto.response.RecipeDetailsResponse
import fila2.android.eval.data.network.dto.response.RecipeListResponse
import fila2.android.eval.domain.model.Ingredient
import fila2.android.eval.domain.model.Recipe
import fila2.android.eval.domain.model.RecipeCategory
import fila2.android.eval.domain.model.RecipeDetails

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

fun RecipeDetailsResponse.toDomain(): RecipeDetails {
    val meals = this.meals
    if (meals.isEmpty()) throw IllegalArgumentException("No meal details found")
    val meal = meals[0]
    val ingredients = listOf(
        Pair(meal.strIngredient1, meal.strMeasure1),
        Pair(meal.strIngredient2, meal.strMeasure2),
        Pair(meal.strIngredient3, meal.strMeasure3),
        Pair(meal.strIngredient4, meal.strMeasure4),
        Pair(meal.strIngredient5, meal.strMeasure5),
        Pair(meal.strIngredient6, meal.strMeasure6),
        Pair(meal.strIngredient7, meal.strMeasure7),
        Pair(meal.strIngredient8, meal.strMeasure8),
        Pair(meal.strIngredient9, meal.strMeasure9),
        Pair(meal.strIngredient10, meal.strMeasure10),
        Pair(meal.strIngredient11, meal.strMeasure11),
        Pair(meal.strIngredient12, meal.strMeasure12),
        Pair(meal.strIngredient13, meal.strMeasure13),
        Pair(meal.strIngredient14, meal.strMeasure14),
        Pair(meal.strIngredient15, meal.strMeasure15),
        Pair(meal.strIngredient16, meal.strMeasure16),
        Pair(meal.strIngredient17, meal.strMeasure17),
        Pair(meal.strIngredient18, meal.strMeasure18),
        Pair(meal.strIngredient19, meal.strMeasure19),
        Pair(meal.strIngredient20, meal.strMeasure20),
    ).filter { !it.first.isNullOrBlank() }
        .map {
            Ingredient(
                name = it.first!!.trim(),
                measure = it.second?.trim().orEmpty()
            )
        }

    return RecipeDetails(
        id = meal.idMeal,
        name = meal.strMeal,
        area = meal.strArea,
        instructions = meal.strInstructions,
        imageUrl = meal.strMealThumb,
        ingredients = ingredients,
        sourceUrl = meal.strSource?.takeIf { it.isNotBlank() },
        youtubeUrl = meal.strYoutube?.takeIf { it.isNotBlank() }
    )
}
