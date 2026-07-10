package mayckgomes.com.dateplan.core.utils

import java.util.Calendar

fun millisUntilNextMidnight(): Long {

    val now = Calendar.getInstance()

    val nextMidnight = Calendar.getInstance().apply {
        timeInMillis = now.timeInMillis
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
        add(Calendar.DAY_OF_MONTH, 1)
    }

    return nextMidnight.timeInMillis - now.timeInMillis
}