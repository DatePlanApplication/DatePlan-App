package mayckgomes.com.dateplan.utils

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