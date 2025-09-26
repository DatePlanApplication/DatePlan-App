package mayckgomes.com.dateplan.utils

import androidx.compose.runtime.Composable

@Composable
actual fun BackAction(
    back: () -> Unit
) {

    back()

}