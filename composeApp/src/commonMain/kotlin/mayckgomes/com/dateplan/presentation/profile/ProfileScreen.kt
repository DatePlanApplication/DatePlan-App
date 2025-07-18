package mayckgomes.com.dateplan.presentation.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.components.styledComponents.StyledOutlinedButton
import mayckgomes.com.dateplan.components.styledComponents.StyledTextfield
import mayckgomes.com.dateplan.navgation.welcomeNavgation.WelcomeRoute
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.user.UserClass
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController) {

    val userClass: UserClass = koinInject()
    val viewModel: ProfileViewmodel = koinViewModel()

    val user = userClass.actualUser.collectAsStateWithLifecycle()

    AppTheme {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 24.dp, end = 24.dp, top = 40.dp )
        ) {
            Text(
                text = "Relacionamento",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(Modifier.height(25.dp))

            Surface(
                color = MaterialTheme.colorScheme.background,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(2.dp, color = MaterialTheme.colorScheme.onBackground),
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.2f)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ){

                    if (user.value.idRelacionamento == null){

                        Text(
                            text = "Você ainda não esta em um relacionamento,\n" +
                                    "clique em + para iniciar um.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                    }

                }

            }

            Spacer(Modifier.height(80.dp))

            Text(
                text = "Perfil",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(Modifier.height(25.dp))

            Text(
                text = "Olá, ${user.value.nome!!}" ,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(25.dp))

            Text(
                text = "Nome",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(Modifier.height(15.dp))

            StyledTextfield(
                value = "",
                onValueChange = {""},
                label = "Digite seu novo nome..."
            )

            Spacer(Modifier.height(25.dp))

            StyledButton(
                onClick = {},
                conteinerColor = MaterialTheme.colorScheme.primary,
                text = {
                    Text(
                        text = "Salvar",
                        color = MaterialTheme.colorScheme.background
                    )
                }
            )

            Spacer(Modifier.height(15.dp))

            StyledOutlinedButton(
                onClick = {

                    navController.popBackStack(route = WelcomeRoute, inclusive = true)
                    navController.navigate(WelcomeRoute)

                    CoroutineScope(Dispatchers.IO).launch{

                        viewModel.logout()
                    }

                },
                conteinerColor = MaterialTheme.colorScheme.background,
                borderColor = MaterialTheme.colorScheme.primary,
                text = {
                    Text(
                        text = "Sair da conta",
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            )

        }

    }

}