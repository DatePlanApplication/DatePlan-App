package mayckgomes.com.dateplan.data.remote.api.relationship

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult
import mayckgomes.com.dateplan.domain.models.relationship.RelationshipResponse

class ApiGetRelationship: mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun getRelationship(): mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult<RelationshipResponse> {

        try {

            val request = _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.Api.authClient.get("/relationship/")

            return when{

                request.status == HttpStatusCode.OK -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Success(request.body<RelationshipResponse>())

                }

                request.status == HttpStatusCode.NotFound -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.NotFound

                }

                else -> {

                    _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Error

                }
            }

        } catch (_: Exception){

            return _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult.Offline

        }

    }

}