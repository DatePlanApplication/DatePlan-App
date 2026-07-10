package mayckgomes.com.dateplan.core.utils

import android.content.Context
import android.util.Log
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.updateAll
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

actual class UpdateWidget : KoinComponent {

    actual fun update() {

        Log.d("widget", "update: ")

        val context by inject<Context>()
        val relationshipWidget by inject<GlanceAppWidget>()

        CoroutineScope(Dispatchers.Default).launch {
            relationshipWidget.updateAll(context)
        }
    }
}