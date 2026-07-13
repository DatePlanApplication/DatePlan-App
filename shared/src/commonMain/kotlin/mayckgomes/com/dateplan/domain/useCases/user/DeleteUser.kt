package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.user.ApiDeleteUser
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults
import mayckgomes.com.dateplan.domain.useCases.notifications.NotificationsManager

class DeleteUser(
    private val api: ApiDeleteUser,
    private val notificationsUseCase: NotificationsManager
) {

    suspend fun deleteUser(
        userId: Long
    ): UserResults<Unit> {

        val request = api.deleteUser(userId)

        return when (request) {

            is ApiResult.Success -> {

                notificationsUseCase.clearNotifications()

                UserResults.Success(Unit)

            }

            is ApiResult.NetworkError -> {

                UserResults.Offline

            }

            is ApiResult.Conflit -> {
                UserResults.Conflit
            }

            else -> {
                UserResults.Error

            }
        }

    }

}