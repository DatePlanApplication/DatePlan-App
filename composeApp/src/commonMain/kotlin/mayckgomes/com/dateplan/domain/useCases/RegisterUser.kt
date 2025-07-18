package mayckgomes.com.dateplan.domain.useCases

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.data.api.ApiRegisterUser
import mayckgomes.com.dateplan.domain.models.LoginResult
import mayckgomes.com.dateplan.domain.models.RegisterRequestResult
import mayckgomes.com.dateplan.domain.models.RegisterResult
import mayckgomes.com.dateplan.domain.models.isSucess
import mayckgomes.com.dateplan.presentation.register.RegisterScreen
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.model.UserModel
import mayckgomes.com.dateplan.user.model.UserRegisterRequest

class RegisterUser(
    private val api: ApiRegisterUser,
    private val userClass: UserClass
) {

    val resultado = api.resultado

    suspend fun register(nome:String,email: String, senha: String){

        val request = api.registerUser(UserRegisterRequest(nome,email,senha))

        if (resultado.value.isSucess()){

            userClass.loginUser(
                UserModel(
                    id = request!!.id,
                    nome = request.nome,
                    token = request.token,
                    idRelacionamento = request.idRelacionamento
                )
            )

        }

    }

    fun clearResults(){
        api.resultadoNone()
    }

}