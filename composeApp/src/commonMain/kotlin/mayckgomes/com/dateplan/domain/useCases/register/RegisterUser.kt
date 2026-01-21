package mayckgomes.com.dateplan.domain.useCases.register

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.register.ApiRegisterUser
import mayckgomes.com.dateplan.domain.models.register.UserRegisterRequest
import mayckgomes.com.dateplan.domain.models.register.isSucess
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.useCases.user.SaveUser
import mayckgomes.com.dateplan.notifications.CreateNotificationToken
import mayckgomes.com.dateplan.user.SessionManager

class RegisterUser(
    private val api: ApiRegisterUser,
    private val userClass: SessionManager,
    private val userRepository: SaveUser,
) {

    val resultado = api.resultado

    suspend fun register(nome:String,email: String, senha: String){

        val request = api.registerUser(UserRegisterRequest(nome, email, senha))

        if (resultado.value.isSucess()){

            userClass.loginOnlineUser(
                user = User(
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