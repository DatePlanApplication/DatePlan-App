package mayckgomes.com.dateplan.user

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.repository.UserDataBase

class UserRelacionamento(
    private val userRelacionamento: UserDataBase,
    private val userClass: SessionManager
) {

    fun changeRelacionamentoState(state: Int? = null){

        val user = userClass._actualUser.value as UserSession.Authenticated

        userClass._actualUser.value = UserSession.Authenticated(
            user.user.copy(idRelacionamento = state)
        )

        CoroutineScope(Dispatchers.IO).launch {

           userRelacionamento.updateRelacionamento(state)

        }

    }

}