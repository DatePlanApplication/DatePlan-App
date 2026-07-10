package mayckgomes.com.dateplan.presentation.components.widget

import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.updateAll
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import kotlin.getValue

class RelationshipWidgetReceiver : GlanceAppWidgetReceiver(), KoinComponent {

    private val relationshipWidget by inject<GlanceAppWidget>()

    override val glanceAppWidget: GlanceAppWidget = relationshipWidget

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        Log.d("widget", "onEnabled: agendando midnight scheduler")
        MidnightScheduler.schedule(context)
    }

    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        // Cancela o worker quando o último widget é removido
        MidnightScheduler.cancel(context)
    }

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        super.onUpdate(context, appWidgetManager, appWidgetIds)
        // Chamado pelo sistema quando o widget é adicionado ou no updatePeriodMillis
        Log.d("widget", "onUpdate chamado pelo sistema")
        CoroutineScope(Dispatchers.IO).launch {
            glanceAppWidget.updateAll(context)
            // Garante que o scheduler está ativo
            MidnightScheduler.schedule(context)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent) // <-- importante: deixa o Glance processar intents internas

        // Só reage a broadcasts externos relevantes (ex: ACTION_DATE_CHANGED do sistema)
        when (intent.action) {

            Intent.ACTION_DATE_CHANGED,
            AppWidgetManager.ACTION_APPWIDGET_UPDATE -> {
                Log.d("widget", "onReceive: ${intent.action} — atualizando widget")
                CoroutineScope(Dispatchers.IO).launch {
                    glanceAppWidget.updateAll(context)
                }
            }

            Intent.ACTION_BOOT_COMPLETED, Intent.ACTION_MY_PACKAGE_REPLACED -> {

                Log.d("widget", "RelationshipWidgetReceiver: reagendando MidnightScheduler após boot")
                MidnightScheduler.schedule(context)

            }

            else -> {
                Log.d("widget", "onReceive ignorado: ${intent.action}")
            }
        }
    }
}