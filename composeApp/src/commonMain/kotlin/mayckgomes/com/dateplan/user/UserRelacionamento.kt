package mayckgomes.com.dateplan.user

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.repository.sqldelight.UserDataBase
import mayckgomes.com.dateplan.domain.models.user.UserModel

class UserRelacionamento(
    private val userRelacionamento: UserDataBase,
    private val userClass: UserClass
) {

    fun changeRelacionamentoState(state: Int? = null){

        userClass.setActualUser(
            UserModel(
                id = userClass._actualUser.value.id,
                publicId = userClass._actualUser.value.publicId,
                nome = userClass._actualUser.value.nome,
                token = userClass._actualUser.value.token,
                idRelacionamento = state,
                plano = userClass._actualUser.value.plano
            )
        )

        CoroutineScope(Dispatchers.IO).launch {

           userRelacionamento.updateRelacionamento(state)

        }

    }

}