package mayckgomes.com.dateplan.domain.useCases.login

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.auth.login.ApiLoginUser
import mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults
import mayckgomes.com.dateplan.domain.models.auth.login.UserLoginRequest
import mayckgomes.com.dateplan.domain.models.auth.UserAuthResponse
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.useCases.user.SaveUser
import mayckgomes.com.dateplan.notifications.CreateNotificationToken

class LoginUser(
    private val api: ApiLoginUser,
    private val userRepository: SaveUser,
    private val userClass: SessionManager
) {

    suspend fun login(email: String, password: String): LoginResults<UserAuthResponse> {

        return when (val request = api.login(UserLoginRequest(email, password))) {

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

                LoginResults.Sucess(request.data)

            }

            is ApiResult.NotFound -> {
                LoginResults.NotFound

            }

            is ApiResult.NetworkError -> {
                LoginResults.Offline
            }

            else -> {
                LoginResults.Error
            }

        }

    }
}