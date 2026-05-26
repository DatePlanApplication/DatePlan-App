package mayckgomes.com.dateplan.core.utils

import kotlinx.datetime.LocalTime

fun TimeFormat(time: LocalTime): String {

    val is24Hrs = is24HourFormat()

    return if (is24Hrs) {

        val hour = time.hour.toString().padStart(2, '0')
        val minute = time.minute.toString().padStart(2, '0')

        "$hour:$minute"

    } else {

        val hour12 = when (val h = time.hour % 12) {
            0 -> 12
            else -> h
        }
        val minute = time.minute.toString().padStart(2, '0')
        val period = if (time.hour < 12) "AM" else "PM"

        "$hour12:$minute $period"
    }

}