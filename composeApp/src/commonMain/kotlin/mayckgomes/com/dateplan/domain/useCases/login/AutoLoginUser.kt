package mayckgomes.com.dateplan.domain.useCases.login

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.login.ApiAutoLogin
import mayckgomes.com.dateplan.data.api.login.resultsTypes.LoginApiResults
import mayckgomes.com.dateplan.data.api.login.resultsTypes.LoginResults
import mayckgomes.com.dateplan.domain.models.login.UserLoginRequest
import mayckgomes.com.dateplan.domain.models.login.UserLoginResponse
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.useCases.user.SaveUser
import mayckgomes.com.dateplan.notifications.CreateNotificationToken
import mayckgomes.com.dateplan.user.SessionManager

class AutoLoginUser(
    private val apiLogin: ApiAutoLogin,
    private val userRepository: SaveUser,
    private val userClass: SessionManager
){

    suspend fun login(email: String, senha: String): LoginResults<UserLoginResponse> {

        val request = apiLogin.login(UserLoginRequest(email,senha))

        return when(request){

            is LoginApiResults.Sucess -> {

                CoroutineScope(Dispatchers.IO).launch {

                    launch{ CreateNotificationToken(request.data.id) }

                    launch{
                        userRepository.saveUser(
                            id = request.data.id,
                            publicId = request.data.publicId,
                            nome = request.data.nome,
                            token = request.data.token,
                            idRelacionamento = request.data.idRelacionamento,
                            plano = request.data.plano
                        )
                    }
                }

                userClass.setUser(

                    user = User(
                        id = request.data.id,
                        publicId = request.data.publicId,
                        nome = request.data.nome,
                        token = request.data.token,
                        idRelacionamento = request.data.idRelacionamento,
                        plano = request.data.plano
                    ),
                    email = email,
                    senha = senha
                )

                LoginResults.Sucess(request.data)

            }

            is LoginApiResults.NotFound -> {

                LoginResults.NotFound

            }

            is LoginApiResults.Offline -> {

                LoginResults.Offline

            }

        }
    }

}