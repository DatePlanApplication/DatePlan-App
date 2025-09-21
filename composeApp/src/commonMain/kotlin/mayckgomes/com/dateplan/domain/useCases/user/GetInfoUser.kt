package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.domain.repository.UserDataBase
import mayckgomes.com.dateplan.user.UserClass

class GetInfoUser(
    private val repository: UserDataBase,
    private val user: UserClass
) {

    fun getUser() = repository.getUser()

    fun loginUser(){

        val userOffline = getUser()

        user.loginOfflineUser(userOffline)

    }
}