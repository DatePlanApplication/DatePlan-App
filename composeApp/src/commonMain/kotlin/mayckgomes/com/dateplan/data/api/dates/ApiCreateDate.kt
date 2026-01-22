package mayckgomes.com.dateplan.data.api.dates

import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.domain.models.date.comprimissosCreateRequest

class ApiCreateDate: Api() {

    suspend fun createDate(date: comprimissosCreateRequest): DateApiResults<Unit> {

        try {

            val request = client.post(url + "/compromissos") {
                contentType(ContentType.Application.Json)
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