package mayckgomes.com.dateplan.utils

import android.content.Context
import org.koin.java.KoinJavaComponent.get

actual fun is24HourFormat(): Boolean {

    val context: Context = get(Context::class.java)

    return android.text.format.DateFormat.is24HourFormat(context)
}