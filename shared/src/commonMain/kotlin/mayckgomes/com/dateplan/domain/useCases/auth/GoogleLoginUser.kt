package mayckgomes.com.dateplan.domain.useCases.auth

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.core.utils.ContractsVersions
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.auth.googleLogin.ApiGoogleLogin
import mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults
import mayckgomes.com.dateplan.domain.models.auth.UserAuthResponse
import mayckgomes.com.dateplan.domain.models.auth.googleLogin.GoogleCredentials
import mayckgomes.com.dateplan.domain.models.auth.googleLogin.GoogleLoginRequest
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.useCases.user.SaveUser
import mayckgomes.com.dateplan.notifications.CreateNotificationToken

class GoogleLoginUser(
    private val api: ApiGoogleLogin,
    private val userRepository: SaveUser,
    private val userClass: SessionManager
) {

    val versions = ContractsVersions

    suspend fun login(credentials: GoogleCredentials): LoginResults<UserAuthResponse> {

        val request = api.login(
            GoogleLoginRequest(
                id = credentials.id,
                name = credentials.name,
                email = credentials.email,
                token = credentials.token
            )
        )

        return when(request){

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

            is ApiResult.Conflit -> {
                LoginResults.Conflict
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