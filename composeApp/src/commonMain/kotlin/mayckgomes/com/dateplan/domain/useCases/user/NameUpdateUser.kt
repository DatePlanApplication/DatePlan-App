package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.data.api.user.ApiNameUpdate
import mayckgomes.com.dateplan.data.api.user.UserApiResults
import mayckgomes.com.dateplan.data.api.user.UserResults
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.UserInfo

class NameUpdateUser(
    private val api: ApiNameUpdate,
    private val updateNameUser: UserInfo,
    private val user: UserClass
) {

    suspend fun updateName(newName: String): UserResults<Unit> {

        val request = api.updateName(
            id = user.actualUser.value.id!!,
            newName = newName,
            token = user.actualUser.value.token!!
        )


        return when(request){

            is UserApiResults.Success -> {

                updateNameUser.changeName(newName)

                UserResults.Success(Unit)

            }

            else -> {

                UserResults.Offline

            }

        }
    }

}