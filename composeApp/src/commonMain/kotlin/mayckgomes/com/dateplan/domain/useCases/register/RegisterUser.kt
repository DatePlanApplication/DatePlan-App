package mayckgomes.com.dateplan.domain.useCases.register

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.data.remote.api.auth.register.ApiRegisterUser
import mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterResults
import mayckgomes.com.dateplan.domain.models.auth.register.UserRegisterRequest
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.useCases.user.SaveUser
import mayckgomes.com.dateplan.notifications.CreateNotificationToken

class RegisterUser(
    private val api: ApiRegisterUser,
    private val userClass: SessionManager,
    private val userRepository: SaveUser,
) {

    suspend fun register(name: String, email: String, password: String): RegisterResults<Unit> {

        return when (val request = api.registerUser(UserRegisterRequest(name, email, password))) {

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

                RegisterResults.Sucess(Unit)

            }

            is ApiResult.Conflit -> {
                RegisterResults.Conflit
            }

            is ApiResult.NetworkError -> {
                RegisterResults.Offline
            }

            else -> {
                RegisterResults.Error
            }

        }

    }

}