package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.remote.api.user.ApiPasswordUpdate
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults

class PasswordUpdateUser(
    private val api: ApiPasswordUpdate
) {

    suspend fun updatePassword(newPassword: String): UserResults<Unit> {

        val request = api.updatePassword(
            newPassword = newPassword
        )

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