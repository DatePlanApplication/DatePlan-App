package mayckgomes.com.dateplan.data.remote.api.user

import io.ktor.client.request.delete
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.domain.models.user.UserDeleteRequest

class ApiDeleteUser: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun deleteUser(id: Long): mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults<Unit> {

        val token = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.loginRepository.getRefreshToken()

        try {

            val response = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.delete("/users/"){
                setBody(UserDeleteRequest(id, token))

            }

            return when(response.status){

                HttpStatusCode.NoContent -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults.Success(Unit)

                }

                else -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults.Offline

                }

            }

        } catch (_: Exception){

            return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults.Offline

        }

    }

}