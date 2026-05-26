package mayckgomes.com.dateplan.presentation.components.widget

import android.content.Context
import androidx.glance.appwidget.updateAll
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class MidnightWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {

        // garante próxima execução mesmo se travar
        MidnightScheduler.schedule(applicationContext)

        RelationshipWidget().updateAll(applicationContext)

        return Result.success()
    }
}
