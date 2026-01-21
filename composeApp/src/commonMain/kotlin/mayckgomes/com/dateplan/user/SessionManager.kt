package mayckgomes.com.dateplan.user

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.repository.CompromissosDataBase
import mayckgomes.com.dateplan.domain.repository.MemoriesDatabase
import mayckgomes.com.dateplan.domain.repository.RelacionamentoDataBase
import mayckgomes.com.dateplan.domain.repository.UserDataBase
import mayckgomes.com.dateplan.domain.repository.UserLoginRepository
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

open class SessionManager: KoinComponent {

    private val loginRepository by inject<UserLoginRepository>()
    private val userRepository by inject<UserDataBase>()
    private val relationshipRepository by inject<RelacionamentoDataBase>()
    private val datesRepository by inject<CompromissosDataBase>()
    private val memoriesRepository by inject<MemoriesDatabase>()

    val _actualUser = MutableStateFlow<UserSession>(UserSession.Unauthenticated)
    val actualUser = _actualUser.asStateFlow()


    fun loginOnlineUser(
        user: User,
        email: String,
        senha: String
    ){
        _actualUser.value = UserSession.Authenticated(user)

        CoroutineScope(Dispatchers.IO).launch {

            loginRepository.saveLoginData(email,senha)

        }
    }

    fun loginOfflineUser(){

        val user = userRepository.getUser()

        _actualUser.value = UserSession.AuthenticatedOffline(user)

    }

    fun logoutUser(){

        loginRepository.clearLoginData()

        userRepository.clearUser()

        datesRepository.clear()

        relationshipRepository.clear()

        memoriesRepository.clear()

        _actualUser.value = UserSession.Unauthenticated
    }

}
