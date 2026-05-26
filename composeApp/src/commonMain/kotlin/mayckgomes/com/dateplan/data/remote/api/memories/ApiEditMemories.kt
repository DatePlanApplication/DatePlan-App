package mayckgomes.com.dateplan.data.remote.api.memories

import io.ktor.client.call.body
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryEditRequest

class ApiEditMemories : Api() {

    suspend fun editMemory(memory: MemoryEditRequest): MemoriesApiResults<Unit> {

        try {
            val request = authClient.put("/memories/edit") {
                setBody(memory)
            }

            when (request.status) {

                HttpStatusCode.OK -> {

                    return MemoriesApiResults.Success(request.body<Unit>())

                }

                HttpStatusCode.NotFound -> {

                    return MemoriesApiResults.NotFound

                }

                HttpStatusCode.Conflict -> {

                    return MemoriesApiResults.Conflit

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