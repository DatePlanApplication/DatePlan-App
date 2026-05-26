package mayckgomes.com.dateplan.core.utils

import kotlinx.datetime.LocalDate
import kotlinx.datetime.format.char

fun DateParse(date: String): LocalDate {

    return if (date[2] == '/'){

        val dateFormat = LocalDate.Format {
            day()
            char('/')
            monthNumber()
            char('/')
            year()
        }

        dateFormat.parse(date)

    } else {

        val dateFormat = LocalDate.Format {
            year()
            char('-')
            monthNumber()
            char('-')
            day()
        }

        dateFormat.parse(date)

    }




}