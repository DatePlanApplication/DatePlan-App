package mayckgomes.com.dateplan.components.widget

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver

class RelationshipWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = RelationshipWidget()

    override fun onEnabled(context: Context?) {
        super.onEnabled(context)

        MidnightScheduler.schedule(context!!)

    }
}