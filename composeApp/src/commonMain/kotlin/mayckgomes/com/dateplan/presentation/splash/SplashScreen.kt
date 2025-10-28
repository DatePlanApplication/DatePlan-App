package mayckgomes.com.dateplan.presentation.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.error_msg
import dateplan.composeapp.generated.resources.error_network_msg
import mayckgomes.com.dateplan.components.LogoImage
import mayckgomes.com.dateplan.domain.models.login.isFail
import mayckgomes.com.dateplan.domain.models.login.isNotFound
import mayckgomes.com.dateplan.domain.models.login.isSucess
import mayckgomes.com.dateplan.theme.theme.AppTheme
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SplashScreen(
    main: () -> Unit,
    welcome: () -> Unit
){

    val viewmodel: SplashViewmodel = koinViewModel()

    val haveData by viewmodel.haveData.collectAsStateWithLifecycle()
    val haveNetwork by viewmodel.network.collectAsStateWithLifecycle()

    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()

    val resultado by viewmodel.resultado.collectAsStateWithLifecycle()

    AppTheme{
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .safeContentPadding(),
        ) {

            LogoImage(modifier = Modifier.align(Alignment.Center))

            if (!isLoading){


                when{

                    haveNetwork && haveData && resultado.isSucess() -> main()
                    haveNetwork && haveData && resultado.isNotFound() -> welcome()
                    haveNetwork && haveData && resultado.isFail() -> {

                        Text(
                            text = stringResource(Res.string.error_msg),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.align(Alignment.BottomCenter)
                        )

                    }

                    haveNetwork && !haveData -> welcome()

                    !haveNetwork && haveData -> {

                        viewmodel.setNetworkFalse()

                        viewmodel.loginOffline()

                        main()

                    }

                    !haveNetwork && !haveData -> {
                        Text(
                            text = stringResource(Res.string.error_network_msg),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.align(Alignment.BottomCenter)
                        )
                    }

                }
            }

        }
    }

}