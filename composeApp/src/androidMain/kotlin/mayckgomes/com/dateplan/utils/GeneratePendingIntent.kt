package mayckgomes.com.dateplan.utils

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import mayckgomes.com.dateplan.R
import mayckgomes.com.dateplan.components.notifications.NotificationReceiver

fun generatePendingIntent(
    context: Context,
    id: Int,
    titulo: String,
    isAnteciped: Boolean = false,
    timeForAlarm: String = ""
): PendingIntent {



    val intent = Intent(context, NotificationReceiver::class.java).apply {
        putExtra("NOTIFICATION_TEXT", if(isAnteciped) "${context.getString(R.string.reminder_date_msg1)} $timeForAlarm ${context.getString(R.string.reminder_date_msg2)} $titulo" else "${context.getString(R.string.start_date_msg1)} $titulo, ${context.getString(R.string.start_date_msg2)}")
    }

    return PendingIntent.getBroadcast(
        context,
        if(isAnteciped)id else id + 1000,
        intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

}