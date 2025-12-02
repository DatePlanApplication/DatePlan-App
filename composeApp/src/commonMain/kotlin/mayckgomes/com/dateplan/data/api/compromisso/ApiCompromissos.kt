package mayckgomes.com.dateplan.data.api.compromisso

import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.domain.models.date.CompromissoEditRequest
import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse
import mayckgomes.com.dateplan.domain.models.date.comprimissosCreateRequest
import mayckgomes.com.dateplan.domain.models.date.compromissoDeleteRequest

class ApiCompromissos: Api() {

    suspend fun getCompromissos(idRelacionamento: Int,token: String): DateApiResults<List<CompromissoResponse>> {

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



    suspend fun createCompromisso(compromissos: comprimissosCreateRequest): DateApiResults<Unit> {

        try {

            val request = client.post(url + "/compromissos") {
                contentType(ContentType.Application.Json)
                setBody(compromissos)

            }


            return when {

                request.status == HttpStatusCode.Created -> {

                    DateApiResults.Success(Unit)

                }

                request.status == HttpStatusCode.NotFound -> {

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



    suspend fun editCompromisso(compromisso: CompromissoEditRequest): DateApiResults<Unit> {

        try {

            val request = client.patch(url + "/compromissos") {
                contentType(ContentType.Application.Json)
                setBody(compromisso)

            }


            return when {

                request.status == HttpStatusCode.OK -> {

                    DateApiResults.Success(Unit)


                }

                request.status == HttpStatusCode.NotFound -> {

                    DateApiResults.NotFound

                }

                request.status == HttpStatusCode.Conflict -> {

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



    suspend fun deleteCompromisso(compromisso: compromissoDeleteRequest): DateApiResults<Unit> {

        try {

            val request = client.delete(url + "/compromissos") {
                contentType(ContentType.Application.Json)
                setBody(compromisso)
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