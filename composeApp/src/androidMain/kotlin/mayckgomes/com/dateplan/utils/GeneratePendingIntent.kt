package mayckgomes.com.dateplan.utils

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import mayckgomes.com.dateplan.components.notifications.NotificationReceiver

fun generatePendingIntent(
    context: Context,
    id: Int,
    titulo: String,
    isAnteciped: Boolean = false
): PendingIntent {

    val intent = Intent(context, NotificationReceiver::class.java).apply {
        putExtra("NOTIFICATION_TEXT", if(isAnteciped) "Olá, hoje é o dia do compromisso: ${titulo}" else "Seu compromisso: ${titulo}, começa agora!")
    }

    return PendingIntent.getBroadcast(
        context,
        if(isAnteciped)id else id + 1000,
        intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

}