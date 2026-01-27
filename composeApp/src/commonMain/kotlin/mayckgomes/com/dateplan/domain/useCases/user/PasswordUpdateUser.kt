package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.api.user.ApiPasswordUpdate
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserResults

class PasswordUpdateUser(
    private val api: ApiPasswordUpdate
) {

    suspend fun updatePassword(newPassword: String, token: String, userId: Int): UserResults<Unit> {

        val request = api.updatePassword(
            id = userId,
            newPassword = newPassword,
            token = token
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