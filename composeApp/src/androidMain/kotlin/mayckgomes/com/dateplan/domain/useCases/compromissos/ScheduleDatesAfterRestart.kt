package mayckgomes.com.dateplan.domain.useCases.compromissos

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager

class ScheduleDatesAfterRestart : BroadcastReceiver() {

    override fun onReceive(p0: Context?, p1: Intent?) {
        if (p1?.action == Intent.ACTION_BOOT_COMPLETED) {

            val workRequest = OneTimeWorkRequest.Builder(ScheduleDatesWorker::class.java).build()

            WorkManager.getInstance(p0!!).enqueueUniqueWork(
                "schedule_compromissos_after_boot",
                ExistingWorkPolicy.KEEP,
                workRequest
            )
        }
    }

}