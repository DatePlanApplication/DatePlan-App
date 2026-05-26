package mayckgomes.com.dateplan.core.utils

import android.app.AlarmManager
import android.content.Context
import android.os.Build


fun verifyAlarmPermission(context: Context): Boolean {

    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {

        alarmManager.canScheduleExactAlarms()

    } else {

        true

    }
}