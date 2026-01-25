package fila2.android.eval.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import fila2.android.eval.R
import fila2.android.eval.domain.model.Recipe

@Composable
fun RecipeCard(
    modifier: Modifier = Modifier,
    recipe: Recipe,
    onClick: (recipe: Recipe) -> Unit
) {
    Column(
        modifier = modifier
            .padding(8.dp)
            .background(Color.Transparent, shape = RoundedCornerShape(8.dp))
            .border(width = 1.dp, color = Color.Magenta, shape = RoundedCornerShape(16.dp))
            .padding(16.dp)
            .clickable { onClick.invoke(recipe) },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AsyncImage(
            model = recipe.imageUrl,
            contentDescription = stringResource(R.string.image_description, recipe.name),
        )
        Text(
            modifier = Modifier.fillMaxWidth(),
            fontStyle = FontStyle.Italic,
            text = recipe.name,
            style = MaterialTheme.typography.titleMedium
        )
    }
}
