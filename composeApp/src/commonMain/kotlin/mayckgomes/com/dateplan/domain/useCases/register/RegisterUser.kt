package mayckgomes.com.dateplan.domain.useCases.register

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.register.ApiRegisterUser
import mayckgomes.com.dateplan.domain.models.register.UserRegisterRequest
import mayckgomes.com.dateplan.domain.models.register.isSucess
import mayckgomes.com.dateplan.domain.models.user.UserModel
import mayckgomes.com.dateplan.domain.useCases.user.SaveInfoUser
import mayckgomes.com.dateplan.notifications.CreateNotificationToken
import mayckgomes.com.dateplan.user.UserClass

class RegisterUser(
    private val api: ApiRegisterUser,
    private val userClass: UserClass,
    private val userRepository: SaveInfoUser,
) {

    val resultado = api.resultado

    suspend fun register(nome:String,email: String, senha: String){

        val request = api.registerUser(UserRegisterRequest(nome, email, senha))

        if (resultado.value.isSucess()){

            userClass.loginOnlineUser(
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

            CoroutineScope(Dispatchers.IO).launch {

                CreateNotificationToken(request.id)

                userRepository.saveUser(
                    id = request.id,
                    publicId = request.publicId,
                    nome = request.nome,
                    token = request.token,
                    idRelacionamento = request.idRelacionamento,
                    plano = request.plano
                )
            }

        }

    }

    fun clearResults(){
        api.resultadoNone()
    }

}