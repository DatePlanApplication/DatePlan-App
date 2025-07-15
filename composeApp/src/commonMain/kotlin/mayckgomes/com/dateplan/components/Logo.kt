package mayckgomes.com.dateplan.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.logo
import org.jetbrains.compose.resources.imageResource

@Composable
fun LogoImage(
    modifier: Modifier = Modifier
){

    Image(
        bitmap = imageResource(Res.drawable.logo),
        contentDescription = "Logo",
        modifier = modifier
            .width(150.dp)
            .height(50.dp)
    )

}
