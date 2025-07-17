package mayckgomes.com.dateplan.domain.useCases

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.data.api.ApiLoginUser
import mayckgomes.com.dateplan.domain.models.LoginResult
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.model.UserLoginRequest
import mayckgomes.com.dateplan.user.model.UserModel

class LoginUser(
    private val api: ApiLoginUser,
    private val userClass: UserClass
){

    private val _resultado = MutableStateFlow(LoginResult.None)
    val resultado = _resultado.asStateFlow()

    fun resultadoNone(){ _resultado.value = LoginResult.None }
    fun resultadoFail(){ _resultado.value = LoginResult.Fail }
    fun resultadoSucess(){ _resultado.value = LoginResult.Sucess }


    suspend fun login(email: String, senha: String){

        resultadoNone()

        val request = api.login(UserLoginRequest(email,senha))

        if (request == null){

            resultadoFail()

        } else {

            resultadoSucess()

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

}