package fila2.android.eval.ui.component

import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri

@Composable
fun LinkComponent(
    text: String,
    url: String?
) {
    if (url == null) return

    Spacer(modifier = Modifier.height(8.dp))
    val context = LocalContext.current
    Text(
        text = text,
        color = Color.Blue,
        modifier = Modifier.clickable {
            val intent = Intent(
                Intent.ACTION_VIEW,
                url.toUri()
            )
            context.startActivity(intent)
        }
    )
}
