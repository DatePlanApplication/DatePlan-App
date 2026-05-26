package mayckgomes.com.dateplan.data.api.memories

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesApiResults
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest

class ApiGetMemories: Api() {

    suspend fun getMemories(): MemoriesApiResults<List<MemoryRequest>> {

        try {

            val request = authClient.get("/memories")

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