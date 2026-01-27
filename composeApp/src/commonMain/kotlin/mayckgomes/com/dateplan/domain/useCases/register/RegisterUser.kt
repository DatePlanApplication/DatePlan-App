package mayckgomes.com.dateplan.domain.useCases.register

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.register.ApiRegisterUser
import mayckgomes.com.dateplan.data.api.register.resultsTypes.RegisterApiResults
import mayckgomes.com.dateplan.data.api.register.resultsTypes.RegisterResults
import mayckgomes.com.dateplan.domain.models.register.UserRegisterRequest
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.useCases.user.SaveUser
import mayckgomes.com.dateplan.notifications.CreateNotificationToken
import mayckgomes.com.dateplan.user.SessionManager

class RegisterUser(
    private val api: ApiRegisterUser,
    private val userClass: SessionManager,
    private val userRepository: SaveUser,
) {

    suspend fun register(nome:String,email: String, senha: String): RegisterResults<Unit> {

        val request = api.registerUser(UserRegisterRequest(nome, email, senha))

        return when (request){

            is RegisterApiResults.Sucess -> {

                userClass.setUser(
                    user = User(
                        id = request.data.id,
                        publicId = request.data.publicId,
                        nome = request.data.nome,
                        token = request.data.token,
                        idRelacionamento = request.data.idRelacionamento,
                        plano = request.data.plano
                    ),
                    email = request.data.email,
                    senha = request.data.senha
                )

                CoroutineScope(Dispatchers.IO).launch {

                    CreateNotificationToken(request.data.id)

                    userRepository.saveUser(
                        id = request.data.id,
                        publicId = request.data.publicId,
                        nome = request.data.nome,
                        token = request.data.token,
                        idRelacionamento = request.data.idRelacionamento,
                        plano = request.data.plano
                    )
                }

                RegisterResults.Sucess(Unit)

            }

            is RegisterApiResults.Conflit -> {
                RegisterResults.Conflit
            }
            is RegisterApiResults.Offline -> {
                RegisterResults.Offline
            }

        }

    }

}