package mayckgomes.com.dateplan.navgation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable
import mayckgomes.com.dateplan.presentation.screens.auth.login.LoginScreen
import mayckgomes.com.dateplan.presentation.screens.auth.register.RegisterScreen
import mayckgomes.com.dateplan.presentation.screens.auth.welcome.WelcomeScreen
import mayckgomes.com.dateplan.presentation.screens.dates.DatesScreen
import mayckgomes.com.dateplan.presentation.screens.main.main.MainScreen
import mayckgomes.com.dateplan.presentation.screens.main.profile.aboutApp.AboutAppScreen
import mayckgomes.com.dateplan.presentation.screens.memories.MemoriesScreen
import mayckgomes.com.dateplan.presentation.screens.splash.SplashScreen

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
object AboutAppRoute

@Serializable
data class EditAddDateRoute(
    val isEdit: Boolean
)

@Serializable
data class EditAddMemoryRoute(
    val isEdit: Boolean
)

@Composable
fun Navgation() {

    val navController = rememberNavController()

    NavgationCallback.callback = {
        navController.navigate(LoginRoute) {
            popUpTo(SplashRoute) {
                inclusive = true
            }
        }
    }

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

    ) {

        composable<WelcomeRoute> {
            WelcomeScreen(
                nextScreen = { navController.navigate(LoginRoute) }
            )
        }

        composable<LoginRoute> {
            LoginScreen(
                register = { navController.navigate(RegisterRoute) },
                main = { navController.navigate(MainRoute) }
            )
        }

        composable<RegisterRoute> {
            RegisterScreen(
                back = { navController.navigateUp() },
                menu = { navController.navigate(MainRoute) }
            )
        }

        composable<AboutAppRoute> {
            AboutAppScreen(
                back = { navController.navigateUp() }
            )
        }

        composable<MainRoute> {
            MainScreen(
                logout = {

                    navController.popBackStack(route = LoginRoute, inclusive = true)
                    navController.navigate(LoginRoute)

                },

                date = {

                    navController.navigate(EditAddDateRoute(it))

                },

                memory = {

                    navController.navigate(EditAddMemoryRoute(it))
                },

                aboutApp = {

                    navController.navigate(AboutAppRoute)

                }
            )
        }

        composable<SplashRoute> {
            SplashScreen(
                main = {
                    navController.navigate(MainRoute) {
                        popUpTo(SplashRoute) {
                            inclusive = true
                        }
                    }
                },
                welcome = {
                    navController.navigate(WelcomeRoute) {
                        popUpTo(SplashRoute) {
                            inclusive = true
                        }
                    }
                },
                login = {
                    navController.navigate(LoginRoute) {
                        popUpTo(SplashRoute) {
                            inclusive = true
                        }
                    }
                }
            )

        }

        composable<EditAddDateRoute> {

            DatesScreen(
                isEdit = it.toRoute<EditAddDateRoute>().isEdit,
                back = { navController.navigateUp() }
            )

        }

        composable<EditAddMemoryRoute> {

            MemoriesScreen(
                isEdit = it.toRoute<EditAddDateRoute>().isEdit,
                back = { navController.navigateUp() }
            )

        }
    }

}