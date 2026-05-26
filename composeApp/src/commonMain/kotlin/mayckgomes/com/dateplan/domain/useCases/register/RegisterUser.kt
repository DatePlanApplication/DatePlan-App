package mayckgomes.com.dateplan.domain.useCases.register

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.remote.api.auth.register.ApiRegisterUser
import mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterApiResults
import mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterResults
import mayckgomes.com.dateplan.domain.models.register.UserRegisterRequest
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.useCases.user.SaveUser
import mayckgomes.com.dateplan.notifications.CreateNotificationToken
import mayckgomes.com.dateplan.core.session.SessionManager

class RegisterUser(
    private val api: mayckgomes.com.dateplan.data.remote.api.auth.register.ApiRegisterUser,
    private val userClass: SessionManager,
    private val userRepository: SaveUser,
) {

    suspend fun register(nome:String,email: String, senha: String): mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterResults<Unit> {

        val request = api.registerUser(UserRegisterRequest(nome, email, senha))

        return when (request){

            is mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterApiResults.Sucess -> {

                val relationshipId = if (request.data.user.relationshipId == "null") null else request.data.user.relationshipId.toLong()

                userClass.setUser(
                    user = User(
                        id = request.data.user.id,
                        publicId = request.data.user.publicId,
                        name = request.data.user.name,
                        relationshipId = relationshipId,
                        plan = request.data.user.plan
                    ),
                    accessToken = request.data.tokens.accessToken,
                    refreshToken = request.data.tokens.refreshToken
                )

                CoroutineScope(Dispatchers.IO).launch {

                    launch{ CreateNotificationToken(request.data.user.id) }

                    launch{
                        userRepository.saveUser(
                            id = request.data.user.id,
                            publicId = request.data.user.publicId,
                            name = request.data.user.name,
                            relationshipId = relationshipId,
                            plan = request.data.user.plan
                        )
                    }
                }

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterResults.Sucess(Unit)

            }

            is mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterApiResults.Conflit -> {
                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterResults.Conflit
            }
            is mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterApiResults.Offline -> {
                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterResults.Offline
            }

        }

    }

}