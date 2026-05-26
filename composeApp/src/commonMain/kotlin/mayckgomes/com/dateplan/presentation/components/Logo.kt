package mayckgomes.com.dateplan.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.logo_imagem
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.core.theme.typography.Alexandria
import org.jetbrains.compose.resources.vectorResource

@Composable
fun LogoImage(
    modifier: Modifier = Modifier
) {

    AppTheme {
        Row(
            modifier = modifier.height(25.dp)
        ) {
            Text(
                text = "DatePlan",
                fontFamily = Alexandria,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Image(
                imageVector = vectorResource(Res.drawable.logo_imagem),
                contentDescription = null,
                contentScale = ContentScale.Inside
            )
        }
    }

}
