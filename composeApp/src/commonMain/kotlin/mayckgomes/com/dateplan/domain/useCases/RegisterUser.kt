package mayckgomes.com.dateplan.domain.useCases

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.data.api.ApiRegisterUser
import mayckgomes.com.dateplan.domain.models.LoginResult
import mayckgomes.com.dateplan.domain.models.RegisterResult
import mayckgomes.com.dateplan.presentation.register.RegisterScreen
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.model.UserModel
import mayckgomes.com.dateplan.user.model.UserRegisterRequest

class RegisterUser(
    private val api: ApiRegisterUser,
    private val userClass: UserClass
) {

    private val _resultado = MutableStateFlow(RegisterResult.None)
    val resultado = _resultado.asStateFlow()

    fun resultadoNone(){ _resultado.value = RegisterResult.None }
    fun resultadoFail(){ _resultado.value = RegisterResult.Fail }
    fun resultadoSucess(){ _resultado.value = RegisterResult.Sucess }


    suspend fun register(nome:String,email: String, senha: String){

        resultadoNone()

        val request = api.registerUser(UserRegisterRequest(nome,email,senha))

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