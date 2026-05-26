package mayckgomes.com.dateplan.data.remote.api.dates

import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.remote.api.Api
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.domain.models.date.CreateDateRequest

class ApiCreateDate : Api() {

    suspend fun createDate(date: CreateDateRequest): DateApiResults<Unit> {

        try {

            val request = authClient.post("/dates/create") {
                setBody(date)
            }

            return when (request.status) {

                HttpStatusCode.Created -> {

                    DateApiResults.Success(Unit)

                }

                HttpStatusCode.NotFound -> {

                    DateApiResults.NotFound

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