package mayckgomes.com.dateplan.data.remote.api.user

import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.user.UserPasswordUpdate

class ApiPasswordUpdate: Api() {

    suspend fun updatePassword(newPassword: String): ApiResult<Unit> {

        return safeRequest {

            authClient.patch("/users/changePassword") {
                setBody(
                    UserPasswordUpdate(
                        newPassword = newPassword,
                        refreshToken = loginRepository.getRefreshToken()
                    )

                )

            }

        }

    }

}