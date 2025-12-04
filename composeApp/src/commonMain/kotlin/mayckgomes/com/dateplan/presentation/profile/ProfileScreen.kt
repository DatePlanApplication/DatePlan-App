package mayckgomes.com.dateplan.presentation.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.hello
import dateplan.composeapp.generated.resources.id
import dateplan.composeapp.generated.resources.logout
import dateplan.composeapp.generated.resources.profile
import dateplan.composeapp.generated.resources.settings
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.components.ads.AdsBanner
import mayckgomes.com.dateplan.components.icons.Icons
import mayckgomes.com.dateplan.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.components.styledComponents.StyledOutlinedButton
import mayckgomes.com.dateplan.theme.theme.AppTheme
import mayckgomes.com.dateplan.utils.CopyFun
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    logout: ()-> Unit,
    settings: ()-> Unit,
) {

    val viewModel: ProfileViewmodel = koinInject()

    val user by viewModel.user.collectAsStateWithLifecycle()

    val isConnected by viewModel.isConnected.collectAsStateWithLifecycle()

    val needCopy by viewModel.needCopy.collectAsStateWithLifecycle()

    AppTheme {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 24.dp, end = 24.dp, top = if (user.plano == "gratis") 0.dp else 40.dp  )
                .verticalScroll(rememberScrollState())
        ) {

            if (user.plano == "gratis" && isConnected){
                AdsBanner(
                    idAndroid = "ca-app-pub-3940256099942544/6300978111",
                    idIos = null
                )
                Spacer(Modifier.height(10.dp))
            }

            Text(
                text = stringResource(Res.string.profile),
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(Modifier.height(20.dp))

            Text(
                text = "${stringResource(Res.string.hello)} ${user.nome!!} 👋" ,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)

            )

            Spacer(Modifier.height(25.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ){
                Text(
                    text = "${stringResource(Res.string.id)} ${user.publicId}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )


                IconButton(
                    onClick = {
                        viewModel.needCopyTrue()
                    }
                ) {

                    Icon(
                        imageVector = Icons.Copy,
                        contentDescription = "copy Id",
                        tint = MaterialTheme.colorScheme.primary
                    )

                }

            }

            Spacer(Modifier.height(40.dp))


            if(isConnected){

                StyledButton(
                    onClick = { settings() },
                    conteinerColor = MaterialTheme.colorScheme.primary,
                    text = {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(15.dp)
                        ){

                            Icon(
                                imageVector = Icons.Settings,
                                contentDescription = "settings",
                                tint = MaterialTheme.colorScheme.background
                            )

                            Text(
                                text = stringResource(Res.string.settings),
                                color = MaterialTheme.colorScheme.background
                            )
                        }
                    }
                )
            }

            Spacer(Modifier.height(15.dp))

            StyledOutlinedButton(
                onClick = {

                    logout()

                    CoroutineScope(Dispatchers.IO).launch{

                        viewModel.logout()
                    }

                },
                conteinerColor = MaterialTheme.colorScheme.background,
                borderColor = MaterialTheme.colorScheme.primary,
                enable = isConnected,
                text = {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(15.dp)
                    ){

                        Icon(
                            imageVector = Icons.Logout,
                            contentDescription = "logout",
                            tint = MaterialTheme.colorScheme.primary
                        )

                        Text(
                            text = stringResource(Res.string.logout),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )

        }

        if (needCopy){

            CopyFun(user.publicId!!)

            viewModel.needCopyFalse()

        }

    }

}