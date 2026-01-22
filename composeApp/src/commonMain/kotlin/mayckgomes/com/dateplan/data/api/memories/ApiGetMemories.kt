package mayckgomes.com.dateplan.data.api.memories

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest

class ApiGetMemories: Api() {

    suspend fun getMemories(token: String, idRelacionamento: Int): MemoriesApiResults<List<MemoryRequest>> {

        try {

            val request = client.get(url + "/memories") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
                url{
                    parameters.append("idRelacionamento", idRelacionamento.toString())
                }
            }

            when(request.status){

                HttpStatusCode.OK -> {

                    return MemoriesApiResults.Success(request.body<List<MemoryRequest>>())

                }

                HttpStatusCode.NotFound -> {

                    return  MemoriesApiResults.NotFound

                }

                else -> {

                    return MemoriesApiResults.Offline

                }

            }

        } catch (_: Exception){

            return MemoriesApiResults.Offline

        }

    }

}