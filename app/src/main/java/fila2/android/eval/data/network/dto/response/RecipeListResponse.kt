package fila2.android.eval.data.network.dto.response

import com.google.gson.annotations.SerializedName

data class RecipeListResponse(
    @SerializedName("meals")
    val meals: List<Meals>
)

data class Meals(
    @SerializedName("strMeal")
    val strMeal: String,

    @SerializedName("strMealThumb")
    val strMealThumb: String,

    @SerializedName("idMeal")
    val idMeal: Int
)
