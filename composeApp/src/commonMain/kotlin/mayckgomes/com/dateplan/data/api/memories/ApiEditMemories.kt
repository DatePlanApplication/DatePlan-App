package mayckgomes.com.dateplan.data.api.memories

import io.ktor.client.call.body
import io.ktor.client.request.headers
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryEditRequest

class ApiEditMemories: Api() {

    suspend fun editMemory(token: String, memory: MemoryEditRequest): MemoriesApiResults<Unit> {

        try {
            val request = client.put(url + "/memories") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
                contentType(ContentType.Application.Json)
                setBody(memory)
            }

            when(request.status){

                HttpStatusCode.OK -> {

                    return MemoriesApiResults.Success(request.body<Unit>())

                }

                HttpStatusCode.NotFound -> {

                    return  MemoriesApiResults.NotFound

                }

                HttpStatusCode.Conflict -> {

                    return  MemoriesApiResults.Conflit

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