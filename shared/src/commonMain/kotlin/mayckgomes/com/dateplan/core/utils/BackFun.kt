package mayckgomes.com.dateplan.core.utils

import androidx.compose.runtime.Composable

@Composable
expect fun BackAction(
    back: () -> Unit
)