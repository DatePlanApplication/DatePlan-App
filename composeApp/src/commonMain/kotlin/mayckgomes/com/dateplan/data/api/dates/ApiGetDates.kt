package mayckgomes.com.dateplan.data.api.dates

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateApiResults
import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse

class ApiGetDates: Api() {

    suspend fun getDates(idRelacionamento: Int,token: String): DateApiResults<List<CompromissoResponse>> {

        try {

            val request = client.get(url + "/compromissos") {

                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }

                url {
                    parameters.append("idRelacionamento", idRelacionamento.toString())
                }

            }


            return when {

                request.status == HttpStatusCode.OK -> {

                    DateApiResults.Success(request.body<List<CompromissoResponse>>())
                }

                request.status == HttpStatusCode.NotFound -> {

                    DateApiResults.NotFound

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