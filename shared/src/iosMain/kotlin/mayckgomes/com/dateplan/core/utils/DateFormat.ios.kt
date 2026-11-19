package mayckgomes.com.dateplan.core.utils

import kotlinx.datetime.LocalDate
import platform.Foundation.NSCalendar
import platform.Foundation.NSCalendarIdentifierGregorian
import platform.Foundation.NSDate
import platform.Foundation.NSDateComponents
import platform.Foundation.NSDateFormatter
import platform.Foundation.NSDateFormatterNoStyle
import platform.Foundation.NSDateFormatterShortStyle
import platform.Foundation.NSLocale
import platform.Foundation.currentLocale

actual fun DateFormat(date: LocalDate): String {
    // Calendário gregoriano (igual ao ISO usado no Android), mesmo que o
    // sistema use outro (budista, japonês...), para a data não "andar".
    val calendar = NSCalendar.calendarWithIdentifier(NSCalendarIdentifierGregorian)
        ?: NSCalendar.currentCalendar

    val formatter = NSDateFormatter().apply {
        dateStyle = NSDateFormatterShortStyle // estilo abreviado
        timeStyle = NSDateFormatterNoStyle
        locale = NSLocale.currentLocale // idioma/região do sistema
        this.calendar = calendar
    }

    val components = NSDateComponents().apply {
        year = date.year.toLong()
        month = (date.month.ordinal + 1).toLong() // ordinal é 0-based; NSDateComponents é 1-based
        day = date.day.toLong()
        hour = 12 // meio-dia evita virar o dia por fuso/horário de verão
    }

    val nsDate = calendar.dateFromComponents(components) ?: NSDate()

    return formatter.stringFromDate(nsDate)
}
