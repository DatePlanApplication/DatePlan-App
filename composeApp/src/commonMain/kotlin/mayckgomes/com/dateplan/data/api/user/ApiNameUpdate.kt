package mayckgomes.com.dateplan.data.api.user

import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.domain.models.user.UserNameUpdate

class ApiNameUpdate: Api(){

    suspend fun updateName(id: Int, newName: String, token: String): UserApiResults<Unit> {

        try {

            val request = client.post(url + "/novoNome") {

                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }

                contentType(ContentType.Application.Json)
                setBody(
                    UserNameUpdate(
                        id = id,
                        nome = newName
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
        } catch (_: Exception){

            return UserApiResults.Offline

        }

    }

}
