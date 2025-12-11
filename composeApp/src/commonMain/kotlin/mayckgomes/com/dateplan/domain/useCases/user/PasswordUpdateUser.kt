package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.api.user.ApiPasswordUpdate
import mayckgomes.com.dateplan.data.api.user.UserApiResults
import mayckgomes.com.dateplan.data.api.user.UserResults
import mayckgomes.com.dateplan.user.UserClass

class PasswordUpdateUser(
    private val api: ApiPasswordUpdate,
    private val user: UserClass
) {

    suspend fun updatePassword(newPassword: String): UserResults<Unit> {

        val request = api.updatePassword(
            id = user.actualUser.value.id!!,
            newPassword = newPassword,
            token = user.actualUser.value.token!!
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