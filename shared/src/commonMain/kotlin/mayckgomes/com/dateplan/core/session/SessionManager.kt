package mayckgomes.com.dateplan.core.session

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.utils.UpdateWidget
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.repository.DatesDataBase
import mayckgomes.com.dateplan.domain.repository.MemoriesDatabase
import mayckgomes.com.dateplan.domain.repository.RelationshipDataBase
import mayckgomes.com.dateplan.domain.repository.UserDataBase
import mayckgomes.com.dateplan.domain.repository.UserLoginRepository
import mayckgomes.com.dateplan.domain.repository.WidgetRepository
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

open class SessionManager() : KoinComponent {

    private val loginRepository by inject<UserLoginRepository>()
    private val userRepository by inject<UserDataBase>()
    private val relationshipRepository by inject<RelationshipDataBase>()
    private val datesRepository by inject<DatesDataBase>()
    private val memoriesRepository by inject<MemoriesDatabase>()
    private val widgetRepository by inject<WidgetRepository>()
    private val widget by inject<UpdateWidget>()

    private val _actualUser = MutableStateFlow<UserSession>(UserSession.Unauthenticated)
    val actualUser = _actualUser.asStateFlow()

    fun setUser(
        user: User,
        accessToken: String,
        refreshToken: String
    ) {
        _actualUser.value = UserSession.Authenticated(user)

        CoroutineScope(Dispatchers.IO).launch {

            loginRepository.saveLoginData(
                accessToken = accessToken,
                refreshToken = refreshToken
            )

        }
    }

    fun setUserByDb() {

        val user = userRepository.getUser()!!

        _actualUser.value = UserSession.Authenticated(user)

    }

    fun cleanActualUser() {

        loginRepository.clearLoginData()

        userRepository.clearUser()

        datesRepository.clear()

        relationshipRepository.clear()

        memoriesRepository.clear()

        _actualUser.value = UserSession.Unauthenticated

        widgetRepository.clear()

        widget.update()

    }

    fun changeName(newName: String) {

        val user = _actualUser.value as UserSession.Authenticated

        _actualUser.value = UserSession.Authenticated(
            user.user.copy(name = newName)
        )

        widgetRepository.setUserName(newName)

        widget.update()

    }

    fun changeRelationshipState(state: Long? = null) {

        val user = _actualUser.value as UserSession.Authenticated

        _actualUser.value = UserSession.Authenticated(
            user.user.copy(relationshipId = state)
        )

        CoroutineScope(Dispatchers.IO).launch {

            userRepository.updateRelacionamento(state)

        }

    }

}