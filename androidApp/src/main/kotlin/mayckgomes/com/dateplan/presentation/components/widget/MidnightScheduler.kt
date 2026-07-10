package mayckgomes.com.dateplan.presentation.components.widget

import android.content.Context
import android.util.Log
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import mayckgomes.com.dateplan.core.utils.millisUntilNextMidnight
import java.util.concurrent.TimeUnit

object MidnightScheduler {

    private const val WORK_NAME = "midnight_widget_update"

    fun schedule(context: Context) {
        val delay = millisUntilNextMidnight()
        Log.d("widget", "MidnightScheduler: próxima atualização em ${delay / 1000 / 60} minutos")

        val request = OneTimeWorkRequestBuilder<MidnightWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            // Garante execução mesmo após reboot (requer RECEIVE_BOOT_COMPLETED no manifest)
            .addTag(WORK_NAME)
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            WORK_NAME,
            ExistingWorkPolicy.REPLACE, // substitui se já existe
            request
        )
    }

    fun cancel(context: Context) {
        WorkManager.getInstance(context).cancelUniqueWork(WORK_NAME)
    }
}