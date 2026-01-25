package fila2.android.eval.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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

    if (recipeDetails == null) {
        return
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(stringResource(R.string.name, recipeDetails.name))
        Text(stringResource(R.string.from, recipeDetails.area))
        AsyncImage(
            model = recipeDetails.imageUrl,
            contentDescription = stringResource(R.string.image_description, recipeDetails.name),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = stringResource(R.string.ingrdient_header_text))
        Card(modifier = Modifier.fillMaxWidth()) {
            LazyColumn(modifier = Modifier.padding(8.dp)) {
                items(recipeDetails.ingredients) { ingredient ->
                    IngredientCard(ingredient, modifier = Modifier.padding(2.dp))
                }
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(stringResource(R.string.instructions_header))
        Card {
            Text(text = recipeDetails.instructions, modifier = Modifier.padding(8.dp))
        }
    }

}