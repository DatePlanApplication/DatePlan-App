package mayckgomes.com.dateplan.data.remote.api.user

import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults
import mayckgomes.com.dateplan.domain.models.user.UserNameUpdate

class ApiNameUpdate: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun updateName(newName: String): mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults<Unit> {

        try {

            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.patch("/users/changeName") {
                setBody(
                    UserNameUpdate(
                        newName = newName
                    )
                )

            }

            return when (request.status) {

                HttpStatusCode.OK -> {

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
