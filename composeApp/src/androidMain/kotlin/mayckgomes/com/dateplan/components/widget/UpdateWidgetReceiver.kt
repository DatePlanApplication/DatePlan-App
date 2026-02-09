package mayckgomes.com.dateplan.components.widget

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.glance.appwidget.updateAll
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class UpdateWidgetReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        val pendingResult = goAsync()

        CoroutineScope(Dispatchers.IO).launch {
            try {

                if (intent.action == Intent.ACTION_BOOT_COMPLETED){

                    CoroutineScope(Dispatchers.Default).launch {
                        RelationshipWidget().updateAll(context)
                        scheduleNextNight(context)
                    }

                }

                if (intent.action == Intent.ACTION_CONFIGURATION_CHANGED || intent.action == Intent.ACTION_LOCALE_CHANGED){
                    CoroutineScope(Dispatchers.Default).launch {
                        RelationshipWidget().updateAll(context)
                    }

                }

            } finally {
                pendingResult.finish()
            }
        }
    }
}