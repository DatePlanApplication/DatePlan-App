package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.remote.api.user.ApiDeleteUser
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults

class DeleteUser(
    private val api: ApiDeleteUser
) {

    suspend fun deleteUser(
        userId: Long
    ): UserResults<Unit> {

        val request = api.deleteUser(userId)

        return when (request) {

            is UserApiResults.Success -> {

                UserResults.Success(Unit)

            }

            else -> {

                UserResults.Offline

            }
        }

    }

}