package mayckgomes.com.dateplan.core.utils

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import mayckgomes.com.dateplan.presentation.components.notifications.NotificationReceiver

fun verifyIfAlarmExists(
    context: Context,
    id: Int
): Boolean {

    val intent = Intent(context, NotificationReceiver::class.java)

    return PendingIntent.getBroadcast(
        context,
        id,
        intent,
        PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
    ) != null

}