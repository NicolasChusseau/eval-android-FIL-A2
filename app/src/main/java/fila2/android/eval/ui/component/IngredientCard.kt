package fila2.android.eval.ui.component

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import fila2.android.eval.R
import fila2.android.eval.domain.model.Ingredient

@Composable
fun IngredientCard(
    ingredient: Ingredient,
    modifier: Modifier = Modifier
) {
    var prefix = "";
    if (ingredient.measure.isNotEmpty()) {
        prefix = stringResource(R.string.of, ingredient.measure)
    }
    Text(text = stringResource(R.string.dash) + prefix + ingredient.name, modifier = modifier)
}