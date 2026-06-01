package mayckgomes.com.dateplan.data.remote.api.dates

import io.ktor.client.call.body
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.models.date.EditDateRequest

class ApiEditDate : Api() {

    suspend fun editDate(date: EditDateRequest): ApiResult<Unit> {

        return safeRequest {

            authClient.put("/dates/edit") {
                setBody(date)

            }.body<Unit>()

        }

    }

}