package fila2.android.eval.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import fila2.android.eval.R
import fila2.android.eval.domain.model.RecipeCategory

@Composable
fun RecipeCategoryCard(
    recipeCategory: RecipeCategory,
    onClick: (recipeCategory: RecipeCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .padding(8.dp)
            .background(Color.LightGray, shape = RoundedCornerShape(8.dp))
            .padding(16.dp)
            .clickable { onClick.invoke(recipeCategory) }
    ) {
        AsyncImage(
            model = recipeCategory.imageUrl,
            contentDescription = stringResource(R.string.image_description, recipeCategory.name),
        )
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = recipeCategory.name,
            style = MaterialTheme.typography.titleMedium
        )
    }

}

@Preview(showBackground = true)
@Composable
fun PreviewRecipeCategoryCard() {
    RecipeCategoryCard(
        recipeCategory = RecipeCategory(
            "test",
            "https://www.themealdb.com/images/category/chicken.png"
        ),
        onClick = {}
    )
}
