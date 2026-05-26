package mayckgomes.com.dateplan.presentation.components.navBarList

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.dates
import dateplan.composeapp.generated.resources.profile
import dateplan.composeapp.generated.resources.relationship
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import org.jetbrains.compose.resources.stringResource

data class NavBarList(
    val icon: ImageVector,
    val text: String,
)

@Composable
fun navBarItens() = listOf(
    _root_ide_package_.mayckgomes.com.dateplan.presentation.components.navBarList.NavBarList(
        icon = _root_ide_package_.mayckgomes.com.dateplan.presentation.components.icons.Icons.Logo,
        text = stringResource(Res.string.dates)
    ),
    _root_ide_package_.mayckgomes.com.dateplan.presentation.components.navBarList.NavBarList(
        icon = _root_ide_package_.mayckgomes.com.dateplan.presentation.components.icons.Icons.Heart,
        text = stringResource(Res.string.relationship)
    ),
    _root_ide_package_.mayckgomes.com.dateplan.presentation.components.navBarList.NavBarList(
        icon = _root_ide_package_.mayckgomes.com.dateplan.presentation.components.icons.Icons.Person,
        text = stringResource(Res.string.profile)
    )
)