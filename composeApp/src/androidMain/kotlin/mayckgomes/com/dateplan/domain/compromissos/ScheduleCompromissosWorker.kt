package mayckgomes.com.dateplan.domain.compromissos

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import mayckgomes.com.dateplan.domain.repository.UserDataBase
import mayckgomes.com.dateplan.domain.useCases.compromissos.GetCompromissos
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class ScheduleCompromissosWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params), KoinComponent {

    private val getCompromissos by inject<GetCompromissos>()
    private val userDb by inject<UserDataBase>()

    override suspend fun doWork(): Result {
        return try {
            val user = userDb.getUser()

            if (user.idRelacionamento != null && user.token != null) {
                getCompromissos.getCompromissos(
                    user.idRelacionamento,
                    user.token
                )
            }

            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
