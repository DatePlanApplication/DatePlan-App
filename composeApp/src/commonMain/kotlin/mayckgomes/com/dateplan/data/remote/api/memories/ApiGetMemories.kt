package mayckgomes.com.dateplan.data.remote.api.memories

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest

class ApiGetMemories : mayckgomes.com.dateplan.data.remote.api.Api() {

    suspend fun getMemories(): mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults<List<MemoryRequest>> {

        try {

            val request = authClient.get("/memories")

            when (request.status) {

                HttpStatusCode.OK -> {

                    return mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.Success(
                        request.body<List<MemoryRequest>>()
                    )

                }

                HttpStatusCode.NotFound -> {

                    return mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.NotFound

                }

                else -> {

                    return mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.Offline

                }

            }

        } catch (_: Exception) {

            return mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults.Offline

        }

    }

}