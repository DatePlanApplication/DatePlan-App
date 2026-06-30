package mayckgomes.com.dateplan.domain.useCases.compromissos

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlinx.io.IOException
import mayckgomes.com.dateplan.domain.repository.UserDataBase
import mayckgomes.com.dateplan.domain.useCases.dates.GetDates
import mayckgomes.com.dateplan.domain.useCases.notifications.NotificationsManager
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class ScheduleDatesWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params), KoinComponent {

    private val getDates by inject<GetDates>()
    private val userDb by inject<UserDataBase>()
    private val notificationManager by inject<NotificationsManager>()

    override suspend fun doWork(): Result {
        // Verificação de permissão de notificação em runtime
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val hasPermission = ContextCompat.checkSelfPermission(
                applicationContext,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED

            if (!hasPermission) return Result.success() // sem permissão, não há o que fazer
        }

        return try {
            val user = userDb.getUser()
                ?: return Result.success() // usuário não logado — não é erro, não faz nada

            if (user.relationshipId == null) return Result.success() // sem relacionamento ativo

            val list = getDates.getDatesOffline()

            notificationManager.scheduleNotifications(list) //  reagenda

            Result.success()
        } catch (_: IOException) {
            Result.retry() // erro de I/O — vale tentar de novo
        } catch (_: Exception) {
            Result.failure() // erro inesperado — não adianta tentar de novo
        }
    }
}
