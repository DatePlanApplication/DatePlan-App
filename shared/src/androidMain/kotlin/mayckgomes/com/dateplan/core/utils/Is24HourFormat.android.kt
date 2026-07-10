package mayckgomes.com.dateplan.core.utils

import android.content.Context
import android.text.format.DateFormat
import org.koin.java.KoinJavaComponent.get

actual fun is24HourFormat(): Boolean {

    val context: Context = get(Context::class.java)

    return DateFormat.is24HourFormat(context)
}