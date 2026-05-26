package mayckgomes.com.dateplan.domain.useCases.login

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.auth.autologin.ApiAutoLogin
import mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginApiResults
import mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginResults
import mayckgomes.com.dateplan.domain.models.login.UserAutoLoginRequest
import mayckgomes.com.dateplan.domain.models.login.UserAutoLoginResponse
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.useCases.user.SaveUser
import mayckgomes.com.dateplan.notifications.CreateNotificationToken

class AutoLoginUser(
    private val apiLogin: ApiAutoLogin,
    private val userRepository: SaveUser,
    private val userClass: SessionManager
) {

    suspend fun login(
        accessToken: String,
        refreshToken: String
    ): AutoLoginResults<UserAutoLoginResponse> {

        return when (val request =
            apiLogin.login(UserAutoLoginRequest(accessToken, refreshToken))) {

            is AutoLoginApiResults.Sucess -> {

                val relationshipId =
                    if (request.data.user.relationshipId == "null") null else request.data.user.relationshipId.toLong()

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

                    launch { CreateNotificationToken(request.data.user.id) }

                    launch {
                        userRepository.saveUser(
                            id = request.data.user.id,
                            publicId = request.data.user.publicId,
                            name = request.data.user.name,
                            relationshipId = relationshipId,
                            plan = request.data.user.plan
                        )
                    }
                }

                AutoLoginResults.Sucess(request.data)

            }

            is AutoLoginApiResults.Unauthorized -> {

                AutoLoginResults.Unauthorized

            }

            is AutoLoginApiResults.NotFound -> {

                AutoLoginResults.NotFound

            }

            is AutoLoginApiResults.Offline -> {

                AutoLoginResults.Offline

            }

        }
    }

}