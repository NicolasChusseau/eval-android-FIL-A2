package fila2.android.eval.data.network.dto.response

import com.google.gson.annotations.SerializedName

data class RecipeCategoryResponse(
    @SerializedName("categories")
    val categories: List<Categories>
)

data class Categories(
    @SerializedName("strCategory")
    val strCategory: String,

    @SerializedName("strCategoryThumb")
    val strCategoryThumb: String
)
