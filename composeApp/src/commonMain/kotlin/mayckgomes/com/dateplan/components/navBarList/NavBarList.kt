package mayckgomes.com.dateplan.components.navBarList

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import mayckgomes.com.dateplan.components.Icons.Icons

data class NavBarList(

    val icon: ImageVector,
    val text: String,

)

@Composable
fun navBarItens() = listOf(
    NavBarList(
        icon = Icons.Heart,
        text = "Home"
    ),
    NavBarList(
        icon = Icons.Person,
        text = "Perfil"
    )
)