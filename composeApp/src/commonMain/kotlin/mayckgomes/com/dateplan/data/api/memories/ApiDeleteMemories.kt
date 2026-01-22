package mayckgomes.com.dateplan.data.api.memories

import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.headers
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesApiResults

class ApiDeleteMemories: Api() {

    suspend fun deleteMemory(token: String, idMemory: Int): MemoriesApiResults<Unit> {

        try {
            val request = client.delete(url + "/memories") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
                url {
                    parameters.append("idMemory", idMemory.toString())
                }
            }

            when(request.status){

                HttpStatusCode.OK -> {

                    return MemoriesApiResults.Success(request.body<Unit>())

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