package mayckgomes.com.dateplan.data.remote.api.user

import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.domain.models.user.UserPasswordUpdate

class ApiPasswordUpdate : mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun updatePassword(newPassword: String): mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults<Unit> {

        try {
            val request = authClient.patch("/users/changePassword") {
                setBody(
                    UserPasswordUpdate(
                        newPassword = newPassword,
                        refreshToken = loginRepository.getRefreshToken()
                    )
                )

            }

            return when (request.status) {

                HttpStatusCode.OK -> {

                    mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults.Success(
                        Unit
                    )

                }

                else -> {

                    mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults.Offline

                }


            }
        } catch (_: Exception) {

            return mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults.Offline

        }

    }

}