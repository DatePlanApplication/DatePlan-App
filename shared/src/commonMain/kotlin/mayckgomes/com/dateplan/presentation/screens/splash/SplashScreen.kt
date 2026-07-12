package mayckgomes.com.dateplan.presentation.screens.splash

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.shared.generated.resources.Res
import dateplan.shared.generated.resources.error_network_login_msg
import dateplan.shared.generated.resources.maintenance_msg
import dateplan.shared.generated.resources.no_service
import dateplan.shared.generated.resources.wait_msg
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.core.utils.GifPlayer
import mayckgomes.com.dateplan.presentation.components.LogoImage
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SplashScreen(
    main: () -> Unit,
    login: () -> Unit,
    welcome: () -> Unit
) {

    val viewmodel: SplashViewmodel = koinViewModel()

    val splashState by viewmodel.splashState.collectAsStateWithLifecycle()
    val showWaitMsg by viewmodel.showWaitMsg.collectAsStateWithLifecycle()

    // Efeitos colaterais (chamadas de rede / navegação) ficam isolados aqui,
    // fora do `when` de renderização abaixo. LaunchedEffect(splashState) só
    // executa a lambda quando o valor de `splashState` muda — não a cada
    // recomposição — evitando autoLogin/loginOffline serem disparados mais
    // de uma vez enquanto a tela permanece no mesmo estado.
    LaunchedEffect(splashState) {
        when (splashState) {

            SplashNavgationManager.Welcome -> welcome()

            SplashNavgationManager.Main -> {
                viewmodel.autoLogin(
                    main = main,
                    welcome = welcome,
                    login = login
                )
            }

            SplashNavgationManager.LoginOffline -> {
                viewmodel.loginOffline(main)
            }

            SplashNavgationManager.Maintenance,
            SplashNavgationManager.NoServiceAvailable -> {
                viewmodel.setshowWaitMsg(false)
            }

            SplashNavgationManager.Loading -> Unit

            SplashNavgationManager.NetworkError -> {
                viewmodel.setshowWaitMsg(false)
            }
        }
    }

    AppTheme {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .safeContentPadding(),
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth()
            ) {

                LogoImage()

                // Este `when` agora só decide O QUE RENDERIZAR.
                // Nenhuma chamada de rede ou navegação acontece aqui dentro —
                // isso já foi resolvido pelo LaunchedEffect acima.
                when (splashState) {

                    SplashNavgationManager.Loading -> {

                        Spacer(Modifier.size(40.dp))

                        GifPlayer(modifier = Modifier.size(70.dp))

                        AnimatedVisibility(showWaitMsg) {

                            Spacer(Modifier.size(40.dp))

                            Text(
                                text = stringResource(Res.string.wait_msg),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center
                            )
                        }

                    }

                    // Welcome, Main e LoginOffline não renderizam nada nesta tela:
                    // a navegação/login acontece no LaunchedEffect acima, então aqui
                    // mantemos o loading visível até a troca de tela se completar.
                    SplashNavgationManager.Welcome,
                    SplashNavgationManager.Main,
                    SplashNavgationManager.LoginOffline -> {

                        Spacer(Modifier.size(40.dp))

                        GifPlayer(modifier = Modifier.size(70.dp))

                    }

                    SplashNavgationManager.Maintenance -> {

                        Spacer(Modifier.size(40.dp))

                        Text(
                            text = stringResource(Res.string.maintenance_msg),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.size(15.dp))

                    }

                    SplashNavgationManager.NoServiceAvailable -> {

                        Spacer(Modifier.size(40.dp))

                        Text(
                            text = stringResource(Res.string.no_service),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.size(15.dp))
                    }

                    SplashNavgationManager.NetworkError -> {

                        Spacer(Modifier.size(40.dp))

                        IconButton(onClick = { viewmodel.loadData() }) {

                            Icon(
                                imageVector = Icons.Refresh,
                                contentDescription = "login refresh",
                                tint = MaterialTheme.colorScheme.primary
                            )

                        }

                        Spacer(Modifier.size(15.dp))

                        Text(
                            text = stringResource(Res.string.error_network_login_msg),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.size(15.dp))
                    }
                }

            }

        }
    }

}