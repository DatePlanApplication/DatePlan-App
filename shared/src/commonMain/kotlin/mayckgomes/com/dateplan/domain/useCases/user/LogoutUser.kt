package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.user.ApiLogoutUser
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults
import mayckgomes.com.dateplan.domain.useCases.notifications.NotificationsManager

class LogoutUser(
    private val api: ApiLogoutUser,
    private val notificationsUseCase: NotificationsManager
) {

    suspend fun logout(): UserResults<Unit>{

        val result = api.logout()

        return when(result){

            is ApiResult.Success -> {

                notificationsUseCase.clearNotifications()

                UserResults.Success(Unit)

            }

            else -> UserResults.Error

        }

    }

}