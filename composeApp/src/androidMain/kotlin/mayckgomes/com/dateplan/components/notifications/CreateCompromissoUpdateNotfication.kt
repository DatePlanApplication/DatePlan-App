package mayckgomes.com.dateplan.components.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import mayckgomes.com.dateplan.MainActivity
import mayckgomes.com.dateplan.R

@RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
@RequiresApi(Build.VERSION_CODES.O)
fun CreateCompromissoUpdateNotification(context: Context, titulo: String, text: String){

    val channelId = "fcm_canal"

    val channel = NotificationChannel(
        channelId,
        "Atualizações dos compromissos",
        NotificationManager.IMPORTANCE_HIGH
    )
    val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    manager.createNotificationChannel(channel)

    val intent = Intent(context, MainActivity::class.java).apply {
        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
    }

    val pendingIntent = PendingIntent.getActivity(
        context,
        0,
        intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

    val notificacao = NotificationCompat.Builder(context.applicationContext, channelId)
        .setSmallIcon(R.drawable.logo_imagem)
        .setContentTitle(titulo)
        .setContentText(text)
        .setPriority(NotificationCompat.PRIORITY_HIGH)
        .setContentIntent(pendingIntent)
        .setAutoCancel(true)
        .build()

    NotificationManagerCompat.from(context.applicationContext).notify(1, notificacao)
}