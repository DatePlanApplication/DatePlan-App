package mayckgomes.com.dateplan.components.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import mayckgomes.com.dateplan.R

class NotificationReceiver : BroadcastReceiver() {

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onReceive(context: Context, intent: Intent) {

        val message = intent.getStringExtra("NOTIFICATION_TEXT") ?: "Lembrete!"

        val channelId = "alarme_canal"

        val channel = NotificationChannel(
            channelId,
            "Date alarm",
            NotificationManager.IMPORTANCE_HIGH
        )
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.createNotificationChannel(channel)


        val notificacao = NotificationCompat.Builder(context.applicationContext, channelId)
            .setSmallIcon(R.drawable.logo_imagem)
            .setContentTitle(context.getString(R.string.notifications_title))
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context.applicationContext).notify(1, notificacao)
    }
}