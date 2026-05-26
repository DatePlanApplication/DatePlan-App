package mayckgomes.com.dateplan.core.utils

import android.os.Build
import androidx.annotation.RequiresApi
import kotlinx.datetime.LocalDate
import kotlinx.datetime.toJavaLocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
actual fun DateFormat(date: LocalDate): String {
    val formatter = DateTimeFormatter
        .ofLocalizedDate(FormatStyle.SHORT) // estilo abreviado
        .withLocale(Locale.getDefault())    // respeita idioma e região do sistema
    return date.toJavaLocalDate().format(formatter)
}