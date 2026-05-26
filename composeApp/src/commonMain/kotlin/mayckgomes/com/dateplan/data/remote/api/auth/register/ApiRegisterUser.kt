package mayckgomes.com.dateplan.data.remote.api.auth.register

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterApiResults
import mayckgomes.com.dateplan.domain.models.register.UserRegisterRequest
import mayckgomes.com.dateplan.domain.models.register.UserRegisterResponse

open class ApiRegisterUser : Api() {

    suspend fun registerUser(user: UserRegisterRequest): RegisterApiResults<UserRegisterResponse> {

        try {

            val request = client.post("/auth/register") {
                contentType(ContentType.Application.Json)
                setBody(user)
            }

            return when (request.status) {

                HttpStatusCode.Created -> {

                    RegisterApiResults.Sucess(request.body<UserRegisterResponse>())

                }

                HttpStatusCode.Conflict -> {

                    RegisterApiResults.Conflit


                }

                else -> {

                    RegisterApiResults.Offline


                }

            }
        } catch (_: Exception) {

            return RegisterApiResults.Offline

        }

    }

}