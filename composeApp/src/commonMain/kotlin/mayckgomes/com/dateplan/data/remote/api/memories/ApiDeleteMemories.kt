package mayckgomes.com.dateplan.data.remote.api.memories

import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryDeleteRequest

class ApiDeleteMemories : Api() {

    suspend fun deleteMemory(idMemory: Long): MemoriesApiResults<Unit> {

        try {
            val request = authClient.delete("/memories/delete") {
                setBody(MemoryDeleteRequest(idMemory))
            }

            when (request.status) {

                HttpStatusCode.NoContent -> {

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