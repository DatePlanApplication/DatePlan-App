package mayckgomes.com.dateplan.domain.compromissos

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import mayckgomes.com.dateplan.R
import mayckgomes.com.dateplan.domain.repository.UserDataBase
import mayckgomes.com.dateplan.domain.useCases.compromissos.GetCompromissos
import mayckgomes.com.dateplan.domain.useCases.compromissos.ScheduleCompromissosInterface
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class ScheduleCompromissosWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params), KoinComponent {

    private val getCompromissos by inject<GetCompromissos>()
    private val userDb by inject<UserDataBase>()
    private val scheduleCompromissos = inject<ScheduleCompromissosInterface>().value

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun doWork(): Result {
        return try {
            val user = userDb.getUser()

            print(user)

            if (user.idRelacionamento != null) {
                val list = getCompromissos.getCompromissos(
                    user.idRelacionamento,
                    user.token
                )

                if (list is mayckgomes.com.dateplan.data.api.compromisso.DateResults.Success) {

                    scheduleCompromissos.setCompromissoAlarm(list.data)

                    val channelId = "alarme_canal"

                    val channel = NotificationChannel(
                        channelId,
                        "Date alarm",
                        NotificationManager.IMPORTANCE_HIGH
                    )
                    val manager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                    manager.createNotificationChannel(channel)


                    val notificacao = NotificationCompat.Builder(applicationContext, channelId)
                        .setSmallIcon(R.drawable.logo_imagem)
                        .setContentTitle("reagendado")
                        .setContentText("reagendado")
                        .setPriority(NotificationCompat.PRIORITY_HIGH)
                        .setAutoCancel(true)
                        .build()

                    NotificationManagerCompat.from(applicationContext).notify(1, notificacao)

                }
            }

            Result.success()
        } catch (_: Exception) {
            Result.retry()
        }
    }
}
