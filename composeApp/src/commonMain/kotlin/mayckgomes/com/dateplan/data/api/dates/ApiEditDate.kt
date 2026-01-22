package mayckgomes.com.dateplan.data.api.dates

import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.domain.models.date.CompromissoEditRequest

class ApiEditDate: Api() {

    suspend fun editDate(date: CompromissoEditRequest): DateApiResults<Unit> {

        try {

            val request = client.patch(url + "/compromissos") {
                contentType(ContentType.Application.Json)
                setBody(date)

            }


            return when (request.status) {

                HttpStatusCode.OK -> {

                    DateApiResults.Success(Unit)


                }
                HttpStatusCode.NotFound -> {

                    DateApiResults.NotFound

                }
                HttpStatusCode.Conflict -> {

                    DateApiResults.Conflit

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