package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.user.ApiDeleteUser
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults

class DeleteUser(
    private val api: ApiDeleteUser
) {

    suspend fun deleteUser(
        userId: Long
    ): UserResults<Unit> {

        val request = api.deleteUser(userId)

        return when (request) {

            is ApiResult.Success -> {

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