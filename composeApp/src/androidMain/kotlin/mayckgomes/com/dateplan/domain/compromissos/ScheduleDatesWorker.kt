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
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.domain.repository.UserDataBase
import mayckgomes.com.dateplan.domain.useCases.dates.GetDates
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class ScheduleDatesWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params), KoinComponent {

    private val getDates by inject<GetDates>()
    private val userDb by inject<UserDataBase>()

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    @RequiresApi(Build.VERSION_CODES.O)

    override suspend fun doWork(): Result {
        return try {
            val user = userDb.getUser()

            if (user.idRelacionamento != null) {
                val list = getDates.getDates(
                    user.idRelacionamento,
                    user.token
                )

                if (list is DateResults.Success) {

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
