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

open class ApiRegisterUser: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun registerUser(user: UserRegisterRequest): mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterApiResults<UserRegisterResponse> {

        try {

            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.client.post("/auth/register") {
                contentType(ContentType.Application.Json)
                setBody(user)
            }

            return when (request.status) {

                HttpStatusCode.Created -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterApiResults.Sucess(request.body<UserRegisterResponse>())

                }

                HttpStatusCode.Conflict -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterApiResults.Conflit


                }

                else -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterApiResults.Offline



                }

            }
        } catch (_: Exception){

            return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes.RegisterApiResults.Offline

        }

    }

}