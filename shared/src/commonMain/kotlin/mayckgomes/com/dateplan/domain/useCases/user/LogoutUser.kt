package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.user.ApiLogoutUser
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults

class LogoutUser(
    private val api: ApiLogoutUser
) {

    suspend fun logout(): UserResults<Unit>{

        val result = api.logout()

        return when(result){

            is ApiResult.Success -> {

                UserResults.Success(Unit)

            }

            else -> UserResults.Error

        }

    }

}