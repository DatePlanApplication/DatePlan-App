package mayckgomes.com.dateplan.utils

import kotlinx.datetime.LocalDate
import kotlinx.datetime.format.char

fun DateParse(date: String): LocalDate {

    val dateFormat = LocalDate.Format {
        day()
        char('/')
        monthNumber()
        char('/')
        year()
    }

    return dateFormat.parse(date)

}