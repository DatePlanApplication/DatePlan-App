package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.api.user.ApiDeleteUser
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserResults
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.user.SessionManager

class DeleteUser(
    private val api: ApiDeleteUser,
    private val user: SessionManager
) {

    suspend fun deleteUser(): UserResults<Unit>{

        val user = user.actualUser.value as UserSession.Authenticated

        val request = api.deleteUser(user.user.id, user.user.token)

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