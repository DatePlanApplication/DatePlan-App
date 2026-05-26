package mayckgomes.com.dateplan.presentation.components.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import mayckgomes.com.dateplan.MainActivity
import mayckgomes.com.dateplan.R
import mayckgomes.com.dateplan.domain.repository.ScheduledDateDataBase
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class NotificationReceiver : BroadcastReceiver(), KoinComponent {

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onReceive(context: Context, intent: Intent) {

        Log.d("AlarmTest", "Alarme disparou! ID = ${intent.getStringExtra("ID_ALARM")}")

        val alarmsRepository by inject<ScheduledDateDataBase>()

        val message = intent.getStringExtra("NOTIFICATION_TEXT") ?: "Lembrete!"

        val alarmId = intent.getStringExtra("ID_ALARM")

        val channelId = "alarm_channel"

        val channel = NotificationChannel(
            channelId,
            "Date Alarm",
            NotificationManager.IMPORTANCE_HIGH
        )
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.createNotificationChannel(channel)

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            System.currentTimeMillis().toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val notificacao = NotificationCompat.Builder(context.applicationContext, channelId)
            .setSmallIcon(R.drawable.logo_imagem)
            .setColor(0xff0000)
            .setContentTitle(context.getString(R.string.notifications_title))
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context.applicationContext)
            .notify(System.currentTimeMillis().toInt(), notificacao)

        if (alarmId != null) {

            alarmsRepository.deleteById(alarmId.toInt())

        }

    }
}