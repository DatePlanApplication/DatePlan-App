package mayckgomes.com.dateplan.domain.useCases.user

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import mayckgomes.com.dateplan.data.repository.sqldelight.UserDataBase
import mayckgomes.com.dateplan.user.UserClass

class GetInfoUser(
    private val repository: UserDataBase,
    private val user: UserClass
) {

    val scope = CoroutineScope(Dispatchers.IO)

    fun getUser() = repository.getUser()

    fun loginUser(){

        val userOffline = getUser()

        user.loginOfflineUser(userOffline)

    }
}