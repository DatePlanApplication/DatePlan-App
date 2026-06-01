package mayckgomes.com.dateplan.data.remote.api.memories

import io.ktor.client.call.body
import io.ktor.client.request.get
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest

class ApiGetMemories : Api() {

    suspend fun getMemories(): ApiResult<List<MemoryRequest>> {

        return safeRequest {
            authClient.get("/memories").body<List<MemoryRequest>>()
        }

    }

}