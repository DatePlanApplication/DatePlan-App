package mayckgomes.com.dateplan.data.api.dates

import io.ktor.client.request.delete
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.domain.models.date.compromissoDeleteRequest

class ApiDeleteDate: Api() {

    suspend fun deleteDate(date: compromissoDeleteRequest): DateApiResults<Unit> {

        try {

            val request = client.delete(url + "/compromissos") {
                contentType(ContentType.Application.Json)
                setBody(date)
            }

            return when{

                request.status == HttpStatusCode.OK -> {

                    DateApiResults.Success(Unit)

                }

                else -> {

                    DateApiResults.Offline

                }

            }

        } catch (_: Exception){

            return DateApiResults.Offline

        }
    }

}