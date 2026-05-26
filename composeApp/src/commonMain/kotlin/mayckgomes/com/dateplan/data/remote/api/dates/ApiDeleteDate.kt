package mayckgomes.com.dateplan.data.remote.api.dates

import io.ktor.client.request.delete
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.domain.models.date.DeleteDateRequest

class ApiDeleteDate : Api() {

    suspend fun deleteDate(date: DeleteDateRequest): DateApiResults<Unit> {

        try {

            val request = authClient.delete("/dates/delete") {
                setBody(date)
            }

            return when {

                request.status == HttpStatusCode.NoContent -> {

                    DateApiResults.Success(Unit)

                }

                else -> {

                    DateApiResults.Offline

                }

            }

        } catch (_: Exception) {

            return DateApiResults.Offline

        }
    }

}