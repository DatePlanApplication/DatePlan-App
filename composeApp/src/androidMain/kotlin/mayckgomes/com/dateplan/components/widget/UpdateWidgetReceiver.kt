package mayckgomes.com.dateplan.components.widget

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.glance.appwidget.updateAll
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class UpdateWidgetReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        val pendingResult = goAsync()

        val widget = RelationshipWidget()

        CoroutineScope(Dispatchers.IO).launch {
            try {

                MidnightScheduler.schedule(context)

                Log.d("widget", "Action: ${intent.action}")

                when (intent.action) {

                    Intent.ACTION_BOOT_COMPLETED -> {
                        widget.updateAll(context)
                    }

                    Intent.ACTION_LOCALE_CHANGED -> {
                        widget.updateAll(context)
                    }
                }

            } finally {
                pendingResult.finish()
            }
        }
    }
}