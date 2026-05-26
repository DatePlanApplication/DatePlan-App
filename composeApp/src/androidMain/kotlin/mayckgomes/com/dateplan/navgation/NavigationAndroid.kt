package mayckgomes.com.dateplan.navgation

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import mayckgomes.com.dateplan.App
import mayckgomes.com.dateplan.core.utils.verifyAlarmPermission
import mayckgomes.com.dateplan.core.utils.verifyNotificationPermission
import mayckgomes.com.dateplan.presentation.AskPermitionsScreen
import org.koin.compose.koinInject

@Serializable
object MainScreenRoute

@Serializable
object AskPermitionsRoute

@Composable
fun NavigationAndroid() {

    val context: Context = koinInject()

    val navController = rememberNavController()

    val canScheduleAlarms = verifyAlarmPermission(context)
    val canCreateNotifications = verifyNotificationPermission(context)

    val start = if (canCreateNotifications && canScheduleAlarms) {

        MainScreenRoute


    } else {

        AskPermitionsRoute

    }

    NavHost(navController, startDestination = start) {

        composable<MainScreenRoute> {

            App()

        }

        composable<AskPermitionsRoute> {

            AskPermitionsScreen({ navController.navigate(MainScreenRoute) })

        }

    }

}