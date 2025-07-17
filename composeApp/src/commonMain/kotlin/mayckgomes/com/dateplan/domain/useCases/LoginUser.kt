package mayckgomes.com.dateplan.domain.useCases

import mayckgomes.com.dateplan.data.api.ApiLoginUser
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.model.UserLoginRequest
import mayckgomes.com.dateplan.user.model.UserModel

class LoginUser(
    private val api: ApiLoginUser,
    private val userClass: UserClass
){

    val resultado = api.resultado

    suspend fun login(email: String, senha: String){

        val request = api.login(UserLoginRequest(email,senha))

        if (request != null){

            userClass.loginUser(
                UserModel(
                    id = request.id,
                    nome = request.nome,
                    token = request.token,
                    idRelacionamento = request.idRelacionamento
                )
            )
        }

    }

    fun clearResult(){
        api.resultadoNone()
    }

}