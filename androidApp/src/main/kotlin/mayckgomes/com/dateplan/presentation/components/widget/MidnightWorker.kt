package mayckgomes.com.dateplan.presentation.components.widget

import android.content.Context
import android.util.Log
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.updateAll
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class MidnightWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params), KoinComponent {

    override suspend fun doWork(): Result {
        Log.d("widget", "MidnightWorker: executando atualização da meia-noite")

        return try {

            val relationshipWidget by inject<GlanceAppWidget>()
            // 1. Atualiza o widget com os dados mais recentes
            relationshipWidget.updateAll(applicationContext)
            Log.d("widget", "MidnightWorker: widget atualizado com sucesso")

            // 2. Agenda a próxima execução para a meia-noite seguinte
            MidnightScheduler.schedule(applicationContext)

            Result.success()
        } catch (e: Exception) {
            Log.e("widget", "MidnightWorker: erro ao atualizar widget", e)

            // Reagenda mesmo em caso de falha, para não perder o ciclo
            MidnightScheduler.schedule(applicationContext)

            Result.retry()
        }
    }
}