package mayckgomes.com.dateplan.core.utils

import kotlinx.datetime.LocalTime
import kotlinx.datetime.format.char

fun TimeParse(time: String): LocalTime {

    val timeFormat = LocalTime.Format {

        if (time.length > 5) {

            hour()
            char(':')
            minute()
            char(':')
            second()

        } else {

            hour()
            char(':')
            minute()

        }

    }

    return timeFormat.parse(time)

}