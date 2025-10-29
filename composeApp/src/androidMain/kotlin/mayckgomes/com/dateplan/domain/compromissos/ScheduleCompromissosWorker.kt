package mayckgomes.com.dateplan.domain.compromissos

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.repository.UserDataBase
import mayckgomes.com.dateplan.domain.useCases.compromissos.GetCompromissos
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class ScheduleCompromissosWorker(
    context: Context,
    params: WorkerParameters
): Worker(context, params), KoinComponent {

    override fun doWork(): Result {

        val getCompromissos by inject<GetCompromissos>()

        val userDb by inject<UserDataBase>()

        val user = userDb.getUser()

        if (user.idRelacionamento != null){

            CoroutineScope(Dispatchers.IO).launch {

                getCompromissos.getCompromissos(user.idRelacionamento,user.token!!)

            }
        }

        return Result.success()
    }

}