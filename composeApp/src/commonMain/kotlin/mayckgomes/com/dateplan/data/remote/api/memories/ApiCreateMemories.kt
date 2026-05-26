package mayckgomes.com.dateplan.data.remote.api.memories

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryCreateRequest

class ApiCreateMemories : Api() {

    suspend fun createMemory(memory: MemoryCreateRequest): MemoriesApiResults<Unit> {

        try {
            val request = authClient.post("/memories/create") {
                setBody(memory)
            }

            when (request.status) {

                HttpStatusCode.Created -> {

                    return MemoriesApiResults.Success(request.body<Unit>())

                }

                HttpStatusCode.NotFound -> {

                    return MemoriesApiResults.NotFound

                }

                else -> {

                    return MemoriesApiResults.Offline

                }

            }

        } catch (_: Exception) {


            return MemoriesApiResults.Offline

        }

    }

}