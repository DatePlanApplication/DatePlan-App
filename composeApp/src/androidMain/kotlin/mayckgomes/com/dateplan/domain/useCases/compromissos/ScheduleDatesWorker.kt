package mayckgomes.com.dateplan.domain.useCases.compromissos

import android.Manifest
import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import mayckgomes.com.dateplan.domain.repository.UserDataBase
import mayckgomes.com.dateplan.domain.useCases.dates.GetDates
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class ScheduleDatesWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params), KoinComponent {

    private val getDates by inject<GetDates>()
    private val userDb by inject<UserDataBase>()

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    @RequiresApi(Build.VERSION_CODES.O)

    override suspend fun doWork(): Result {
        return try {
            val user = userDb.getUser()

            if (user.relationshipId != null) {

                getDates.getDatesOffline()
            }

            Result.success()
        } catch (_: Exception) {
            Result.retry()
        }
    }
}
