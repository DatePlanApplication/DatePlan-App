package mayckgomes.com.dateplan.core.utils

import kotlinx.datetime.LocalDate
import platform.Foundation.NSCalendar
import platform.Foundation.NSDate
import platform.Foundation.NSDateComponents
import platform.Foundation.NSDateFormatter
import platform.Foundation.NSDateFormatterNoStyle
import platform.Foundation.NSDateFormatterShortStyle
import platform.Foundation.NSLocale
import platform.Foundation.currentLocale

actual fun DateFormat(date: LocalDate): String {
    val formatter = NSDateFormatter().apply {
        dateStyle = NSDateFormatterShortStyle // estilo abreviado
        timeStyle = NSDateFormatterNoStyle
        locale = NSLocale.currentLocale // idioma/região do sistema
    }

    val components = NSDateComponents().apply {
        year = date.year.toLong()
        month = date.monthNumber.toLong()
        day = date.dayOfMonth.toLong()
    }

    val calendar = NSCalendar.currentCalendar
    val nsDate = calendar.dateFromComponents(components) ?: NSDate()

    return formatter.stringFromDate(nsDate)
}