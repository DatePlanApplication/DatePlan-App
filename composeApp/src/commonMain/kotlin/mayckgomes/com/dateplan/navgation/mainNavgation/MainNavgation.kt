package mayckgomes.com.dateplan.navgation.mainNavgation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import mayckgomes.com.dateplan.navgation.welcomeNavgation.WelcomeNavgation
import mayckgomes.com.dateplan.presentation.main.MainScreen

@Serializable
object MainRoute

@Serializable
object WelcomeNavRoute

@Composable
fun MainNavgation(
    haveData: Boolean
){

    val navController = rememberNavController()


    NavHost(navController, startDestination = if (haveData) MainRoute else WelcomeNavRoute ){

        composable<MainRoute>{
            MainScreen(navController)
        }

        composable<WelcomeNavRoute>{
            WelcomeNavgation()
        }


    }

}