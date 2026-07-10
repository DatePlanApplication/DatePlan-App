package mayckgomes.com.dateplan.data.remote.api.dates

import io.ktor.client.call.body
import io.ktor.client.request.get
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.date.DateResponse

class ApiGetDates : Api() {

    suspend fun getDates(): ApiResult<List<DateResponse>> {

        return safeRequest {
            authClient.get("/dates").body<List<DateResponse>>()
        }

    }

}