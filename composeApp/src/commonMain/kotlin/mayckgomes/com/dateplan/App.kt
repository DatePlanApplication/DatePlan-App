package mayckgomes.com.dateplan

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.di.koinConfig
import mayckgomes.com.dateplan.navgation.welcomeNavgation.WelcomeNavgation
import mayckgomes.com.dateplan.presentation.main.MainScreen
import mayckgomes.com.dateplan.presentation.splash.SplashScreen
import mayckgomes.com.dateplan.user.repository.UserLoginRepository
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinMultiplatformApplication
import org.koin.compose.koinInject
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(KoinExperimentalAPI::class)
@Composable
@Preview
fun App() {
    MaterialTheme {

        KoinMultiplatformApplication(
            config = koinConfig()
        ){

            SplashScreen()

        }

    }
}