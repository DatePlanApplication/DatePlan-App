package mayckgomes.com.dateplan.data.remote.api.user

import io.ktor.client.request.delete
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.domain.models.user.UserDeleteRequest

class ApiDeleteUser : Api() {

    suspend fun deleteUser(id: Long): UserApiResults<Unit> {

        val token = loginRepository.getRefreshToken()

        try {

            val response = authClient.delete("/users/") {
                setBody(UserDeleteRequest(id, token))

            }

            return when (response.status) {

                HttpStatusCode.NoContent -> {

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