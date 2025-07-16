package mayckgomes.com.dateplan

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import mayckgomes.com.dateplan.di.koinConfig
import mayckgomes.com.dateplan.navgation.welcomeNavgation.WelcomeNavgation
import mayckgomes.com.dateplan.presentation.main.MainScreen
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinMultiplatformApplication
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(KoinExperimentalAPI::class)
@Composable
@Preview
fun App() {
    MaterialTheme {

        KoinMultiplatformApplication(
            config = koinConfig()
        ){


            WelcomeNavgation()

        }

    }
}