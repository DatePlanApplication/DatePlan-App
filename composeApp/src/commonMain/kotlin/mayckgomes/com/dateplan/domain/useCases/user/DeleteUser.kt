package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.api.user.ApiDeleteUser
import mayckgomes.com.dateplan.data.api.user.UserApiResults
import mayckgomes.com.dateplan.data.api.user.UserResults
import mayckgomes.com.dateplan.user.UserClass

class DeleteUser(
    private val api: ApiDeleteUser,
    private val user: UserClass
) {

    suspend fun deleteUser(): UserResults<Unit>{

        val request = api.deleteUser(user.actualUser.value.id!!, user.actualUser.value.token!!)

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