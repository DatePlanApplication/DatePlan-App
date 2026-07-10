package mayckgomes.com.dateplan.notifications

import android.Manifest
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import mayckgomes.com.dateplan.R
import mayckgomes.com.dateplan.domain.models.date.DateResponse
import mayckgomes.com.dateplan.domain.useCases.dates.ScheduleDatesInterface
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.presentation.components.notifications.CreateNotificationByFCM
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class MyFirebaseMessagingService() : FirebaseMessagingService(), KoinComponent {


    private val serviceScope =
        CoroutineScope(SupervisorJob() + Dispatchers.IO)


    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)

        serviceScope.launch {

            val alarmManager by inject<ScheduleDatesInterface>()
            val syncScreens by inject<SyncScreens>()

            remoteMessage.data.let {
                val title = it["title"]
                val body = it["body"]

                Log.d("notification", "title: $title")
                Log.d("notification", "body: $body")

                when {

                    title?.contains("new: ") == true -> {

                        val compromissoTitle = title.removePrefix("new: ").trim()
                        val compromisso = Json.decodeFromString<DateResponse>(body!!)

                        CreateNotificationByFCM(
                            applicationContext,
                            getString(R.string.new_date_title),
                            "${getString(R.string.notifications_text1)} $compromissoTitle ${
                                getString(
                                    R.string.new_date_text2
                                )
                            }"
                        )

                        alarmManager.setSingleDateAlarm(compromisso)

                    }

                    title?.contains("edit: ") == true -> {

                        val compromissoTitle = title.removePrefix("edit: ").trim()
                        val compromisso = Json.decodeFromString<DateResponse>(body!!)

                        CreateNotificationByFCM(
                            applicationContext,
                            getString(R.string.edit_date_title),
                            "${getString(R.string.notifications_text1)} $compromissoTitle ${
                                getString(
                                    R.string.edit_date_text2
                                )
                            }"
                        )

                        alarmManager.setSingleDateAlarm(compromisso)

                    }

                    title?.contains("delete: ") == true -> {

                        val compromissoTitle = title.removePrefix("delete: ").trim()
                        val compromisso = Json.decodeFromString<DateResponse>(body!!)

                        CreateNotificationByFCM(
                            applicationContext,
                            getString(R.string.delete_date_title),
                            "${getString(R.string.notifications_text1)} $compromissoTitle ${
                                getString(
                                    R.string.delete_date_text2
                                )
                            }"
                        )

                        alarmManager.deleteSingleDateAlarm(compromisso.id, compromisso.title)

                    }

                    title?.contains("request: ") == true -> {

                        Log.d("Alarm", "onMessageReceived: request: ")

                        CreateNotificationByFCM(
                            applicationContext,
                            getString(R.string.new_request_title),
                            getString(R.string.new_request_text)
                        )

                    }

                    title?.contains("refresh") == true -> {

                        syncScreens.updateAll()

                    }

                    title?.contains("update") == true -> {

                        CreateNotificationByFCM(
                            applicationContext,
                            getString(R.string.update_title),
                            getString(R.string.update_msg)
                        )

                    }

                }
            }

        }

    }

}