package mayckgomes.com.dateplan.presentation.components.navBarList

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import dateplan.shared.generated.resources.Res
import dateplan.shared.generated.resources.dates
import dateplan.shared.generated.resources.profile
import dateplan.shared.generated.resources.relationship
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import org.jetbrains.compose.resources.stringResource

data class NavBarList(
    val icon: ImageVector,
    val text: String,
)

@Composable
fun navBarItens() = listOf(
    NavBarList(
        icon = Icons.Logo,
        text = stringResource(Res.string.dates)
    ),
    NavBarList(
        icon = Icons.Heart,
        text = stringResource(Res.string.relationship)
    ),
    NavBarList(
        icon = Icons.Person,
        text = stringResource(Res.string.profile)
    )
)