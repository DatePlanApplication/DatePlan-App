package mayckgomes.com.dateplan.core.utils

import androidx.compose.runtime.Composable

@Composable
actual fun BackAction(
    back: () -> Unit
) {

    back()

}