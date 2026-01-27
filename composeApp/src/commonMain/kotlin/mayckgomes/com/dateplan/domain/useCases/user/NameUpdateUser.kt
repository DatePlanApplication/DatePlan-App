package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.api.user.ApiNameUpdate
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserResults
import mayckgomes.com.dateplan.user.SessionManager

class NameUpdateUser(
    private val api: ApiNameUpdate,
    private val userClass: SessionManager
) {

    suspend fun updateName(newName: String, token: String, userId: Int): UserResults<Unit> {

        val request = api.updateName(
            id = userId,
            newName = newName,
            token = token
        )


        return when(request){

            is UserApiResults.Success -> {

                userClass.changeName(newName)

                UserResults.Success(Unit)

            }

            else -> {

                UserResults.Offline

            }

        }
    }

}