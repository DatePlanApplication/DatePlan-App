package mayckgomes.com.dateplan.presentation.components.ads

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun AdsBanner(
    idAndroid: String?,
    idIos: String?,
    modifier: Modifier = Modifier
)
