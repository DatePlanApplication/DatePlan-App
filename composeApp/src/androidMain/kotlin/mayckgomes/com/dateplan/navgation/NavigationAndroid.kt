package mayckgomes.com.dateplan.navgation

import android.content.Context
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import mayckgomes.com.dateplan.App
import mayckgomes.com.dateplan.presentation.NotificationAlarmScreen
import mayckgomes.com.dateplan.utils.verifyAlarmPermission

@Serializable
object MainScreenAndroid

@Serializable
object AlarmAlertScreen

@Composable
fun NavigationAndroid(context: Context) {

    val navController = rememberNavController()

    val start = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S){

        val canScheduleAlarms = verifyAlarmPermission(context)

        if (!canScheduleAlarms){

            AlarmAlertScreen

        } else {

            MainScreenAndroid

        }

    } else {

        MainScreenAndroid

    }

    NavHost(navController, startDestination = start){

        composable<MainScreenAndroid> {

            App()

        }

        composable<AlarmAlertScreen>{

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                NotificationAlarmScreen({ navController.navigate(MainScreenAndroid) })
            }

        }

    }

}