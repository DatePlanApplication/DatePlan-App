package mayckgomes.com.dateplan.domain.useCases.login

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.auth.autologin.ApiAutoLogin
import mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginResults
import mayckgomes.com.dateplan.domain.models.auth.UserAuthResponse
import mayckgomes.com.dateplan.domain.models.auth.login.UserAutoLoginRequest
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
    ): AutoLoginResults<UserAuthResponse> {

        return when (val request =
            apiLogin.login(UserAutoLoginRequest(accessToken, refreshToken))) {

            is ApiResult.Success -> {

                userClass.setUser(
                    user = User(
                        id = request.data.user.id,
                        publicId = request.data.user.publicId,
                        name = request.data.user.name,
                        relationshipId = request.data.user.relationshipId,
                        plan = request.data.user.plan,
                        acceptPolicyPrivacyVersion = request.data.user.acceptPolicyPrivacyVersion,
                        acceptTermsOfUseVersion = request.data.user.acceptTermsOfUseVersion
                    ),
                    accessToken = request.data.tokens.accessToken,
                    refreshToken = request.data.tokens.refreshToken
                )

                CoroutineScope(Dispatchers.IO).launch {

                    launch { CreateNotificationToken(request.data.user.id) }

                    launch {
                        userRepository.saveUser(user = request.data.user)
                    }
                }

                AutoLoginResults.Sucess(request.data)

            }

            is ApiResult.Unauthorized -> {

                AutoLoginResults.Unauthorized

            }

            is ApiResult.NotFound -> {

                AutoLoginResults.NotFound

            }

            is ApiResult.NetworkError -> {

                AutoLoginResults.Offline

            }

            else -> {
                AutoLoginResults.Fail
            }

        }
    }

}