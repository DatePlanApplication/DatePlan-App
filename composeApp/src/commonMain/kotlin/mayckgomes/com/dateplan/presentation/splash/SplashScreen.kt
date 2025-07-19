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
import mayckgomes.com.dateplan.components.LogoImage
import mayckgomes.com.dateplan.domain.models.LoginRequestResult
import mayckgomes.com.dateplan.domain.models.isSucess
import mayckgomes.com.dateplan.theme.theme.AppTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SplashScreen(
    main: () -> Unit,
    welcome: () -> Unit
){

    val viewmodel: SplashViewmodel = koinViewModel()

    val haveData by viewmodel.haveData.collectAsStateWithLifecycle()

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

                if (haveData && resultado.isSucess()){

                    main()

                } else {

                    when(resultado){

                        LoginRequestResult.NotFound -> welcome()
                        else -> {
                            Text(
                                text = "Ocorreu um Erro, Porfavor tente mais tarde.",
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

}