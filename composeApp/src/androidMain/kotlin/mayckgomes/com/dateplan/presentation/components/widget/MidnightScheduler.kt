package mayckgomes.com.dateplan.presentation.components.widget

import android.content.Context
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import mayckgomes.com.dateplan.core.utils.millisUntilNextMidnight
import java.util.concurrent.TimeUnit

object MidnightScheduler {

    fun schedule(context: Context) {

        val delay = millisUntilNextMidnight()

        val request =
            OneTimeWorkRequestBuilder<MidnightWorker>()
                .setInitialDelay(delay, TimeUnit.MILLISECONDS)
                .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            "midnight_update",
            ExistingWorkPolicy.REPLACE,
            request
        )
    }
}