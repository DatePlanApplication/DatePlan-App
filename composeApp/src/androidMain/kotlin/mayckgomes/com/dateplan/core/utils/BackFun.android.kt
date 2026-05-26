package mayckgomes.com.dateplan.core.utils

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable

@Composable
actual fun BackAction(
    back: () -> Unit
) {

    BackHandler {

        back()

    }

}