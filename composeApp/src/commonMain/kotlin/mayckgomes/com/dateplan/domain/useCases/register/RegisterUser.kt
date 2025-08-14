package mayckgomes.com.dateplan.domain.useCases.register

import mayckgomes.com.dateplan.data.api.register.ApiRegisterUser
import mayckgomes.com.dateplan.data.api.user.ApiNotificationToken
import mayckgomes.com.dateplan.domain.models.login.isSucess
import mayckgomes.com.dateplan.domain.models.register.isSucess
import mayckgomes.com.dateplan.notifications.CreateNotificationToken
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.model.UserModel
import mayckgomes.com.dateplan.user.model.UserRegisterRequest

class RegisterUser(
    private val api: ApiRegisterUser,
    private val userClass: UserClass
) {

    val resultado = api.resultado

    suspend fun register(nome:String,email: String, senha: String){

        val request = api.registerUser(UserRegisterRequest(nome, email, senha))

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
                email = request.email,
                senha = request.senha
            )


            CreateNotificationToken(request.id)

        }

    }

    fun clearResults(){
        api.resultadoNone()
    }

}