package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.user.ApiNameUpdate
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults

class NameUpdateUser(
    private val api: ApiNameUpdate,
    private val userClass: SessionManager
) {

    suspend fun updateName(newName: String): UserResults<Unit> {

        val request = api.updateName(
            newName = newName
        )


        return when (request) {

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