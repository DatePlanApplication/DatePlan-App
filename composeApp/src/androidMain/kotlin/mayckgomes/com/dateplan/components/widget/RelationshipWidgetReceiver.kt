    package mayckgomes.com.dateplan.components.widget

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

    class RelationshipWidgetReceiver : GlanceAppWidgetReceiver() {
        override val glanceAppWidget: GlanceAppWidget = RelationshipWidget()

        override fun onEnabled(context: Context?) {
            super.onEnabled(context)

            MidnightScheduler.schedule(context!!)

        }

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

                        AppWidgetManager.ACTION_APPWIDGET_UPDATE -> {
                            widget.updateAll(context)
                        }
                    }

                } finally {
                    pendingResult.finish()
                }
            }
        }
    }