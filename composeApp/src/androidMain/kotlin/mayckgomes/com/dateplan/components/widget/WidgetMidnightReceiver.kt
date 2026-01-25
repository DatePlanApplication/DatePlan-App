package mayckgomes.com.dateplan.components.widget

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.glance.appwidget.updateAll
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class WidgetMidnightReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        // Atualiza TODOS os widgets
        val pendingResult = goAsync()

        CoroutineScope(Dispatchers.IO).launch {
            try {
                RelationshipWidget().updateAll(context)
            } finally {
                pendingResult.finish()
            }
        }

        // Agenda o próximo dia
        scheduleNextMidnight(context)
    }
}