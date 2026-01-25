package fila2.android.eval.ui.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import fila2.android.eval.R
import fila2.android.eval.domain.model.RecipeDetails

@Composable
fun RecipeDetailsCard(
    recipeDetails: RecipeDetails?,
    modifier: Modifier = Modifier
) {

    if (recipeDetails == null) return

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp),
    ) {

        item {
            Text(stringResource(R.string.name, recipeDetails.name))
            Spacer(modifier = Modifier.height(8.dp))
            Text(stringResource(R.string.from, recipeDetails.area))
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = recipeDetails.imageUrl,
                    contentDescription = stringResource(
                        R.string.image_description,
                        recipeDetails.name
                    )
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = stringResource(R.string.ingrdient_header_text))

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(8.dp)) {
                    recipeDetails.ingredients.forEach { ingredient ->
                        IngredientCard(
                            ingredient,
                            modifier = Modifier.padding(2.dp)
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
            Text(stringResource(R.string.instructions_header))

            Card {
                Text(
                    text = recipeDetails.instructions,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            LinkComponent(stringResource(R.string.see_source), recipeDetails.sourceUrl)
            LinkComponent(stringResource(R.string.show_yt_demonstration), recipeDetails.youtubeUrl)
        }
    }
}
