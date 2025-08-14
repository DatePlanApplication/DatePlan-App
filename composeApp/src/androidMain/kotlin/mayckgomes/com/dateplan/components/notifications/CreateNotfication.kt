package mayckgomes.com.dateplan.components.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import mayckgomes.com.dateplan.R

@RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
@RequiresApi(Build.VERSION_CODES.O)
fun CreateNotification(context: Context, titulo: String, text: String){

    val channelId = "fcm_canal"

    val channel = NotificationChannel(
        channelId,
        "Notificações FCM",
        NotificationManager.IMPORTANCE_HIGH
    )
    val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    manager.createNotificationChannel(channel)

    val notificacao = NotificationCompat.Builder(context.applicationContext, channelId)
        .setSmallIcon(R.drawable.logo_imagem)
        .setContentTitle(titulo)
        .setContentText(text)
        .setPriority(NotificationCompat.PRIORITY_HIGH)
        .build()

    NotificationManagerCompat.from(context.applicationContext).notify(1, notificacao)
}