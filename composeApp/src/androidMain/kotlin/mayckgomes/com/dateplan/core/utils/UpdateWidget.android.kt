package mayckgomes.com.dateplan.core.utils

import android.content.Context
import android.util.Log
import androidx.glance.appwidget.updateAll
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.presentation.components.widget.RelationshipWidget
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

actual class UpdateWidget : KoinComponent {

    actual fun update() {

        Log.d("widget", "update: ")

        val context by inject<Context>()

        CoroutineScope(Dispatchers.Default).launch {
            RelationshipWidget().updateAll(context)
        }
    }
}