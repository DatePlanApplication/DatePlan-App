package mayckgomes.com.dateplan.navgation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable
import mayckgomes.com.dateplan.presentation.config.ConfigScreen
import mayckgomes.com.dateplan.presentation.dates.DatesScreen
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
object SettingsRoute

@Serializable
data class EditAddRoute(
    val isEdit: Boolean
)


@Composable
fun Navgation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = SplashRoute,
        enterTransition = {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Left, // entra da direita para a esquerda
                animationSpec = tween(300)
            )
        },
        exitTransition = {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Left, // sai para a esquerda
                animationSpec = tween(300)
            )
        },
        popEnterTransition = {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Right, // volta da esquerda para a direita
                animationSpec = tween(300)
            )
        },
        popExitTransition = {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Right, // sai para a direita
                animationSpec = tween(300)
            )
        }

    ){

        composable<WelcomeRoute>{ WelcomeScreen(
            proximaTela = { navController.navigate(LoginRoute) }
        ) }

        composable<LoginRoute>{ LoginScreen(
            cadastro = { navController.navigate(RegisterRoute) },
            login = { navController.navigate(MainRoute) }
        ) }

        composable<RegisterRoute>{ RegisterScreen(
            voltar = { navController.navigateUp() },
            menu = { navController.navigate(MainRoute) }
        ) }

        composable<MainRoute> {
            MainScreen(
                logout = {

                    navController.popBackStack(route = WelcomeRoute, inclusive = true)
                    navController.navigate(WelcomeRoute)

                         },
                settings = {

                    navController.navigate(SettingsRoute)

                },
                editOrAdd = {

                    navController.navigate(EditAddRoute(it))

                }
            )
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

            DatesScreen(
                isEdit = it.toRoute<EditAddRoute>().isEdit,
                back = { navController.navigateUp() }
            )

        }

        composable<SettingsRoute> {
            ConfigScreen(
                back = {navController.navigateUp()}
            )
        }

    }

}