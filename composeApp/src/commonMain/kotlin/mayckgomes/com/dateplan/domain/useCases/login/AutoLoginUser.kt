package mayckgomes.com.dateplan.domain.useCases.login

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.login.ApiAutoLogin
import mayckgomes.com.dateplan.data.api.user.ApiNotificationToken
import mayckgomes.com.dateplan.domain.models.login.isSucess
import mayckgomes.com.dateplan.domain.useCases.user.SaveInfoUser
import mayckgomes.com.dateplan.notifications.CreateNotificationToken
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.model.UserLoginRequest
import mayckgomes.com.dateplan.user.model.UserModel

class AutoLoginUser(
    private val apiLogin: ApiAutoLogin,
    private val userRepository: SaveInfoUser,
    private val userClass: UserClass
){

    val resultado = apiLogin.resultado

    suspend fun login(email: String, senha: String){

        val request = apiLogin.login(UserLoginRequest(email,senha))

        if (resultado.value.isSucess()){

            CoroutineScope(Dispatchers.IO).launch {

                CreateNotificationToken(request!!.id)

                userRepository.saveUser(
                    id = request.id,
                    publicId = request.publicId,
                    nome = request.nome,
                    idRelacionamento = request.idRelacionamento!!,
                    plano = request.plano
                )
            }



            userClass.loginUser(

                user = UserModel(
                    id = request!!.id,
                    publicId = request!!.publicId,
                    nome = request!!.nome,
                    token = request!!.token,
                    idRelacionamento = request!!.idRelacionamento,
                    plano = request!!.plano
                ),
                email = email,
                senha = senha
            )
        }
    }

    fun clearResult(){
        apiLogin.resultadoNone()
    }

}