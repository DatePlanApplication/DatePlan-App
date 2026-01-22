package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.api.user.ApiNameUpdate
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserResults
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.user.SessionManager
import mayckgomes.com.dateplan.user.UserName

class NameUpdateUser(
    private val api: ApiNameUpdate,
    private val updateNameUser: UserName,
    private val user: SessionManager
) {

    suspend fun updateName(newName: String): UserResults<Unit> {

        val user = user.actualUser.value as UserSession.Authenticated

        val request = api.updateName(
            id = user.user.id,
            newName = newName,
            token = user.user.token
        )


        return when(request){

            is UserApiResults.Success -> {

                updateNameUser.changeName(newName)

                UserResults.Success(Unit)

            }

            else -> {

                UserResults.Offline

            }

        }
    }

}