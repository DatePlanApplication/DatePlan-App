package mayckgomes.com.dateplan.navgation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable
import mayckgomes.com.dateplan.presentation.compromissos.Compromissos
import mayckgomes.com.dateplan.presentation.login.LoginScreen
import mayckgomes.com.dateplan.presentation.main.MainScreen
import mayckgomes.com.dateplan.presentation.register.RegisterScreen
import mayckgomes.com.dateplan.presentation.splash.SplashScreen
import mayckgomes.com.dateplan.presentation.welcome.WelcomeScreen

@Serializable
object WelcomeRoute

@Serializable
object LoginRoute

@Serializable
object RegisterRoute

@Serializable
object MainRoute

@Serializable
object SplashRoute

@Serializable
data class EditAddRoute(
    val isEdit: Boolean
)


@Composable
fun Navgation() {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = SplashRoute){

        composable<WelcomeRoute>{ WelcomeScreen(
            proximaTela = { navController.navigate(LoginRoute) }
        ) }

        composable<LoginRoute>{ LoginScreen(
            cadastro = { navController.navigate(RegisterRoute) },
            login = { navController.navigate(MainRoute) }
        ) }

        composable<RegisterRoute>{ RegisterScreen(
            voltar = {navController.navigateUp()},
            menu = {navController.navigate(MainRoute)}
        ) }

        composable<MainRoute> {
            MainScreen(navController)
        }

        composable<SplashRoute>{
            SplashScreen(
                main = {
                    navController.navigate(MainRoute)
                },
                welcome = {
                    navController.navigate(WelcomeRoute)
                }
            )

        }

        composable<EditAddRoute>{

            Compromissos(
                isEdit = it.toRoute<EditAddRoute>().isEdit,
                navController = navController
            )

        }

    }

}