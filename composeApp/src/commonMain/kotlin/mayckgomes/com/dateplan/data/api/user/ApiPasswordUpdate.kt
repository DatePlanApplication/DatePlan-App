package mayckgomes.com.dateplan.data.api.user

import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.domain.models.user.UserPasswordUpdate

class ApiPasswordUpdate: Api() {

    suspend fun updatePassword(newPassword: String): UserApiResults<Unit> {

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

                    UserApiResults.Success(Unit)

                }

                else -> {

                    UserApiResults.Offline

                }


            }
        } catch (_: Exception) {

            return UserApiResults.Offline

        }

    }

}