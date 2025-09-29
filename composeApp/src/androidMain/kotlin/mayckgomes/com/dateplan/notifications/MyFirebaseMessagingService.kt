package mayckgomes.com.dateplan.notifications

import android.Manifest
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import kotlinx.serialization.json.Json
import mayckgomes.com.dateplan.components.notifications.CreateCompromissoUpdateNotification
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResponse
import mayckgomes.com.dateplan.domain.repository.PendingRequestsRepository
import mayckgomes.com.dateplan.domain.useCases.compromissos.ScheduleCompromissosInterface
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class MyFirebaseMessagingService() : FirebaseMessagingService(), KoinComponent {

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)

        val alarmManager by inject<ScheduleCompromissosInterface>()
        val syncScreens by inject<SyncScreens>()

        remoteMessage.data.let {
            val title = it["title"]
            val body = it["body"]

            when{

                title?.contains("new: ") == true  -> {

                    val compromissoTitle = title.removePrefix("new: ").trim()
                    val compromisso = Json.decodeFromString<CompromissoResponse>(body!!)

                    CreateCompromissoUpdateNotification(applicationContext,
                        "Novo compromisso!",
                        "o compromisso $compromissoTitle foi criado!")

                    alarmManager.setSingleCompromissoAlarm(compromisso)

                }

                title?.contains("edit: ") == true  -> {

                    val compromissoTitle = title.removePrefix("edit: ").trim()
                    val compromisso = Json.decodeFromString<CompromissoResponse>(body!!)

                    CreateCompromissoUpdateNotification(applicationContext,
                        "Compromisso editado!",
                        "o compromisso $compromissoTitle foi editado!")

                    alarmManager.setSingleCompromissoAlarm(compromisso)

                }

                title?.contains("delete: ") == true  -> {

                    val compromissoTitle = title.removePrefix("delete: ").trim()
                    val compromisso = Json.decodeFromString<CompromissoResponse>(body!!)

                    CreateCompromissoUpdateNotification(applicationContext,
                        "Compromisso finalizado!",
                        "o compromisso $compromissoTitle foi finalizado!")

                    alarmManager.deleteSingleCompromissoAlarm(compromisso.id,compromisso.titulo)

                }

                title?.contains("request: ") == true  -> {

                    Log.d("alarm", "onMessageReceived: request: ")

                    CreateCompromissoUpdateNotification(applicationContext,
                        "Pedido recebido!",
                        "Você recebeu um novo pedido de relacionamento!")

                    val requestRepository = PendingRequestsRepository()

                    requestRepository.setPendingRequests(true)

                }

                title?.contains("refresh") == true  -> {

                    syncScreens.updateAllTrue()

                }

            }
        }
    }

}