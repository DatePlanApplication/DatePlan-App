package mayckgomes.com.dateplan.utils

import kotlinx.datetime.LocalTime
import kotlinx.datetime.format.char

fun TimeParse(time: String): LocalTime {

    val timeFormat = LocalTime.Format {

        hour()
        char(':')
        minute()

    }

    return timeFormat.parse(time)

}