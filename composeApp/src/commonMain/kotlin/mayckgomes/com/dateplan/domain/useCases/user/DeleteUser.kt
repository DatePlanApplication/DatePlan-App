package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.api.user.ApiDeleteUser
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserResults

class DeleteUser(
    private val api: ApiDeleteUser
) {

    suspend fun deleteUser(
        token: String,
        userId: Int
    ): UserResults<Unit>{

        val request = api.deleteUser(userId, token)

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