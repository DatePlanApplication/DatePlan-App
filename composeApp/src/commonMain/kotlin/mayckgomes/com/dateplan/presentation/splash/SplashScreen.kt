package mayckgomes.com.dateplan.presentation.splash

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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.error_network_msg
import dateplan.composeapp.generated.resources.maintenance_msg
import dateplan.composeapp.generated.resources.no_service
import dateplan.composeapp.generated.resources.wait_msg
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

    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()
    val showWaitMsg by viewmodel.showWaitMsg.collectAsStateWithLifecycle()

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

                if (isLoading) {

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

            }

            if (!isLoading) {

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

                        viewmodel.setNetworkFalse()

                        viewmodel.loginOffline(
                            main
                        )
                    }

                    SplashNavgationManager.Maintenance -> {

                        viewmodel.setshowWaitMsg(false)

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.BottomCenter)
                        ) {

                            Text(
                                text = stringResource(Res.string.maintenance_msg),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center
                            )

                            Spacer(Modifier.size(15.dp))

                        }

                    }

                    SplashNavgationManager.NoServiceAvailable -> {
                        viewmodel.setshowWaitMsg(false)

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.BottomCenter)
                        ) {

                            Text(
                                text = stringResource(Res.string.no_service),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center
                            )

                            Spacer(Modifier.size(15.dp))

                        }
                    }

                    else -> {

                        viewmodel.setshowWaitMsg(false)

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.BottomCenter)
                        ) {

                            IconButton(onClick = { viewmodel.loadData() }) {

                                Icon(
                                    imageVector = Icons.Refresh,
                                    contentDescription = "login refresh",
                                    tint = MaterialTheme.colorScheme.primary
                                )

                            }

                            Spacer(Modifier.size(15.dp))

                            Text(
                                text = stringResource(Res.string.error_network_msg),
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

}