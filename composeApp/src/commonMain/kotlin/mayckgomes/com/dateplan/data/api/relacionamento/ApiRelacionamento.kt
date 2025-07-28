package mayckgomes.com.dateplan.data.api.relacionamento

import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.http.HttpHeaders
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.domain.models.relacionamento.RelacionamentoResponse

class ApiRelacionamento: Api() {

    suspend fun getRelacionamento(idRelacionamento:Int, token:String): RelacionamentoResponse {

        return client.get(url+"/relacionamento"){
            headers {

                append(HttpHeaders.Authorization, "Bearer $token")

            }

            url {
                parameters.append("idRelacionamento",idRelacionamento.toString())
            }
        }.body<RelacionamentoResponse>()

    }

    suspend fun deleteRelacionamento(idRelacionamento: Int, token: String){

        client.delete(url+"/relacionamento"){
            headers {

                append(HttpHeaders.Authorization, "Bearer $token")

            }

            url {
                parameters.append("idRelacionamento",idRelacionamento.toString())
            }
        }

    }

    suspend fun verifyRelacionamento(idUser: Int, token: String): String {

        return client.get(url+"/userRelacionamento"){
            headers {

                append(HttpHeaders.Authorization, "Bearer $token")

            }

            url {
                parameters.append("idUser",idUser.toString())
            }

        }
            .body<String>()

    }
}