package mayckgomes.com.dateplan.utils

import android.app.NotificationManager
import android.content.Context

fun verifyNotificationPermission(context: Context): Boolean {

    val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    return notificationManager.areNotificationsEnabled()


}