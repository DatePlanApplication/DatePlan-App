package mayckgomes.com.dateplan.data.remote.api.relationship

import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.relationship.DeleteRelationshipResponse

class ApiDeleteRelationship: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun deleteRelationship(): mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult<Unit> {

        try {

            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.delete("/relationship/")

            return when(request.status){

                HttpStatusCode.OK -> {

                    val token = request.body<DeleteRelationshipResponse>().accessToken

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.loginRepository.setAccessToken(token)

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Success(Unit)

                }

                else -> _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Offline

            }

        } catch (_: Exception){

            return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Offline

        }

    }

}