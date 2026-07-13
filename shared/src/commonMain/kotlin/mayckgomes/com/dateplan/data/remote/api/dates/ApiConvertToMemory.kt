package mayckgomes.com.dateplan.data.remote.api.dates

import io.ktor.client.call.body
import io.ktor.client.request.post
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult

class ApiConvertToMemory: Api() {

    suspend fun convert(dateId: Long): ApiResult<Unit> {

        return safeRequest {
            authClient.post("dates/${dateId}/convert-to-memory"){}.body()
        }

    }

}