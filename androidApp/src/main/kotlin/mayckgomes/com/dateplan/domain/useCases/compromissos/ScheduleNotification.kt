package mayckgomes.com.dateplan.domain.useCases.compromissos

import android.Manifest
import android.annotation.SuppressLint
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import androidx.annotation.RequiresPermission

@SuppressLint("ScheduleExactAlarm")
@RequiresPermission(Manifest.permission.SCHEDULE_EXACT_ALARM)
fun scheduleNotification(context: Context, pendingIntent: PendingIntent, timeInMillis: Long) {

    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    alarmManager.setExactAndAllowWhileIdle(
        AlarmManager.RTC_WAKEUP,
        timeInMillis,
        pendingIntent
    )


}