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
import mayckgomes.com.dateplan.domain.models.auth.login.UserLoginResponse
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.useCases.user.SaveUser
import mayckgomes.com.dateplan.notifications.CreateNotificationToken

class LoginUser(
    private val api: ApiLoginUser,
    private val userRepository: SaveUser,
    private val userClass: SessionManager
) {

    suspend fun login(email: String, password: String): LoginResults<UserLoginResponse> {

        return when (val request = api.login(UserLoginRequest(email, password))) {

            is ApiResult.Success -> {

                val relationshipId =
                    if (request.data.user.relationshipId == "null") null else request.data.user.relationshipId.toLong()

                userClass.setUser(
                    user = User(
                        id = request.data.user.id,
                        publicId = request.data.user.publicId,
                        name = request.data.user.name,
                        relationshipId = relationshipId,
                        plan = request.data.user.plan,
                        acceptPolicyPrivacyVersion = request.data.user.acceptPolicyPrivacyVersion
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
                            plan = request.data.user.plan,
                            acceptPolicyPrivacyVersion = request.data.user.acceptPolicyPrivacyVersion
                        )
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