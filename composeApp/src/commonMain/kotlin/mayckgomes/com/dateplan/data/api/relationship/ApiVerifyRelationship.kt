package mayckgomes.com.dateplan.data.api.relationship

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.http.HttpHeaders
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipApiResult

class ApiVerifyRelationship: Api() {

    suspend fun verifyRelationship(idUser: Int, token: String): RelationshipApiResult<String> {

        try{

            val request = client.get(url + "/userRelacionamento") {
                headers {

                    append(HttpHeaders.Authorization, "Bearer $token")

                }

                url {
                    parameters.append("idUser", idUser.toString())
                }

            }

            return RelationshipApiResult.Success(request.body<String>())


        } catch (_: Exception){

            return RelationshipApiResult.Offline

        }

    }

}