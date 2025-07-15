package mayckgomes.com.dateplan.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.arrow_left
import dateplan.composeapp.generated.resources.arrow_right
import dateplan.composeapp.generated.resources.eye
import org.jetbrains.compose.resources.vectorResource

object Icons {

    val BackArrow: ImageVector
        @Composable get() = vectorResource(Res.drawable.arrow_left)

    val FowardArrow: ImageVector
        @Composable get() = vectorResource(Res.drawable.arrow_right)

    val Eye : ImageVector
        @Composable get() = vectorResource(Res.drawable.eye)
}