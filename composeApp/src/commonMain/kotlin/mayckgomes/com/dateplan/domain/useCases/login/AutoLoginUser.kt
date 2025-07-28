package mayckgomes.com.dateplan.domain.useCases.login

import mayckgomes.com.dateplan.data.api.login.ApiAutoLogin
import mayckgomes.com.dateplan.domain.models.login.isSucess
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.model.UserLoginRequest
import mayckgomes.com.dateplan.user.model.UserModel

class AutoLoginUser(
    private val api: ApiAutoLogin,
    private val userClass: UserClass
){

    val resultado = api.resultado

    suspend fun login(email: String, senha: String){

        val request = api.login(UserLoginRequest(email,senha))

        if (resultado.value.isSucess()){

            userClass.loginUser(

                user = UserModel(
                    id = request!!.id,
                    publicId = request.publicId,
                    nome = request.nome,
                    token = request.token,
                    idRelacionamento = request.idRelacionamento,
                    plano = request.plano
                ),
                email = email,
                senha = senha
            )
        }

    }

    fun clearResult(){
        api.resultadoNone()
    }

}