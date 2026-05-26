package mayckgomes.com.dateplan.domain.useCases.login

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.remote.api.auth.login.ApiLoginUser
import mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginApiResults
import mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults
import mayckgomes.com.dateplan.domain.models.login.UserLoginRequest
import mayckgomes.com.dateplan.domain.models.login.UserLoginResponse
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.useCases.user.SaveUser
import mayckgomes.com.dateplan.notifications.CreateNotificationToken
import mayckgomes.com.dateplan.core.session.SessionManager

class LoginUser(
    private val api: mayckgomes.com.dateplan.data.remote.api.auth.login.ApiLoginUser,
    private val userRepository: SaveUser,
    private val userClass: SessionManager
){

    suspend fun login(email: String, senha: String): mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults<UserLoginResponse> {

        val request = api.login(UserLoginRequest(email,senha))

        return when(request){

            is mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginApiResults.Sucess -> {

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

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults.Sucess(request.data)

            }

            is mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginApiResults.NotFound ->{
                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults.NotFound

            }

            else -> {
                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults.Offline


            }

        }

    }
}