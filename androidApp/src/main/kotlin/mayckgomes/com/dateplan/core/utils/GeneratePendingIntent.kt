package mayckgomes.com.dateplan.core.utils

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import mayckgomes.com.dateplan.R
import mayckgomes.com.dateplan.presentation.components.notifications.NotificationReceiver

fun generatePendingIntent(
    context: Context,
    id: Int,
    titulo: String,
    isAnteciped: Boolean = false,
    timeForAlarm: String = ""
): PendingIntent {


    val intent = Intent(context, NotificationReceiver::class.java).apply {
        this.putExtra(
            "NOTIFICATION_TEXT",
            if (isAnteciped) "${context.getString(R.string.reminder_date_msg1)} $timeForAlarm ${
                context.getString(R.string.reminder_date_msg2)
            } $titulo" else "${context.getString(R.string.start_date_msg1)} ${titulo.trim()}, ${
                context.getString(
                    R.string.start_date_msg2
                )
            }"
        )
        this.putExtra("ID_ALARM", id.toString())
    }

    return PendingIntent.getBroadcast(
        context,
        id,
        intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

}