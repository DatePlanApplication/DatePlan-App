package mayckgomes.com.dateplan.data.api.user

import io.ktor.client.request.delete
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.domain.models.user.UserDeleteRequest

class ApiDeleteUser: Api() {

    suspend fun deleteUser(id: Int, token: String): UserApiResults<Unit> {

        try {

            val response = client.delete(url + "/user"){

                contentType(ContentType.Application.Json)
                setBody(UserDeleteRequest(id, token))

            }

            return when(response.status){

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