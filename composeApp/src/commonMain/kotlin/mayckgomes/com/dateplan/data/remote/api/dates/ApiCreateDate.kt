package mayckgomes.com.dateplan.data.remote.api.dates

import io.ktor.client.request.post
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.date.CreateDateRequest

class ApiCreateDate : Api() {

    suspend fun createDate(date: CreateDateRequest): ApiResult<Unit> {

        return safeRequest {

            authClient.post("/dates/create") {
                setBody(date)
            }

        }

    }

}