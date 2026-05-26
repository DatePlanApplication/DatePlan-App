package mayckgomes.com.dateplan.data.remote.api.user

import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.domain.models.user.UserNameUpdate

class ApiNameUpdate : Api() {

    suspend fun updateName(newName: String): UserApiResults<Unit> {

        try {

            val request = authClient.patch("/users/changeName") {
                setBody(
                    UserNameUpdate(
                        newName = newName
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
