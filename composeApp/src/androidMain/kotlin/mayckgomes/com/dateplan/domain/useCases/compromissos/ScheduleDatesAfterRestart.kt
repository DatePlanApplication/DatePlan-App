package mayckgomes.com.dateplan.domain.useCases.compromissos

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager

class ScheduleDatesAfterRestart : BroadcastReceiver() {

    override fun onReceive(context: Context?, intent: Intent?) {
        // Early return seguro — evita force unwrap
        context ?: return
        if (intent?.action != Intent.ACTION_BOOT_COMPLETED) return

        val workRequest = OneTimeWorkRequestBuilder<ScheduleDatesWorker>()
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            "schedule_compromissos_after_boot",
            ExistingWorkPolicy.KEEP,
            workRequest
        )
    }
}