package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.api.user.ApiPasswordUpdate
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserResults
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.user.SessionManager

class PasswordUpdateUser(
    private val api: ApiPasswordUpdate,
    private val user: SessionManager
) {

    suspend fun updatePassword(newPassword: String): UserResults<Unit> {

        val user = user.actualUser.value as UserSession.Authenticated

        val request = api.updatePassword(
            id = user.user.id,
            newPassword = newPassword,
            token = user.user.token
        )

        return when(request){

            is UserApiResults.Success -> {

                UserResults.Success(Unit)

            }

            else -> {

                UserResults.Offline

            }

        }

    }

}