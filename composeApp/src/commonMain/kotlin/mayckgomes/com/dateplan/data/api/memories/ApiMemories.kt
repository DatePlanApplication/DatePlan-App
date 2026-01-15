package mayckgomes.com.dateplan.data.api.memories

import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import mayckgomes.com.dateplan.data.api.Api
import mayckgomes.com.dateplan.domain.models.memories.MemoryCreateRequest
import mayckgomes.com.dateplan.domain.models.memories.MemoryEditRequest
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest

class ApiMemories: Api() {

    suspend fun getMemories(token: String, idRelacionamento: Int): MemoriesApiResults<List<MemoryRequest>> {

        try {

            val request = client.get(url + "/memories") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
                url{
                    parameters.append("idRelacionamento", idRelacionamento.toString())
                }
            }

            when(request.status){

                HttpStatusCode.OK -> {

                    return MemoriesApiResults.Success(request.body<List<MemoryRequest>>())

                }

                HttpStatusCode.NotFound -> {

                    return  MemoriesApiResults.NotFound

                }

                else -> {

                    return MemoriesApiResults.Offline

                }

            }

        } catch (_: Exception){

            return MemoriesApiResults.Offline

        }

    }

    suspend fun addMemory(token: String, memory: MemoryCreateRequest): MemoriesApiResults<Unit> {

        try {
            val request = client.post(url + "/memories") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                    contentType(ContentType.Application.Json)
                }
                setBody(memory)
            }

            when(request.status){

                HttpStatusCode.Created -> {

                    return MemoriesApiResults.Success(request.body<Unit>())

                }

                HttpStatusCode.NotFound -> {

                    return  MemoriesApiResults.NotFound

                }

                else -> {

                    return MemoriesApiResults.Offline

                }

            }

        } catch (_: Exception){


            return MemoriesApiResults.Offline

        }

    }

    suspend fun editMemory(token: String, memory: MemoryEditRequest): MemoriesApiResults<Unit> {

        try {
            val request = client.put(url + "/memories") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
                contentType(ContentType.Application.Json)
                setBody(memory)
            }

            when(request.status){

                HttpStatusCode.OK -> {

                    return MemoriesApiResults.Success(request.body<Unit>())

                }

                HttpStatusCode.NotFound -> {

                    return  MemoriesApiResults.NotFound

                }

                HttpStatusCode.Conflict -> {

                    return  MemoriesApiResults.Conflit

                }

                else -> {

                    return MemoriesApiResults.Offline

                }

            }

        } catch (_: Exception){

            return MemoriesApiResults.Offline

        }
    }

    suspend fun deleteMemory(token: String, idMemory: Int): MemoriesApiResults<Unit> {

        try {
            val request = client.delete(url + "/memories") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
                url {
                    parameters.append("idMemory", idMemory.toString())
                }
            }

            when(request.status){

                HttpStatusCode.OK -> {

                    return MemoriesApiResults.Success(request.body<Unit>())

                }

                HttpStatusCode.NotFound -> {

                    return  MemoriesApiResults.NotFound

                }

                else -> {

                    return MemoriesApiResults.Offline

                }

            }

        } catch (_: Exception){

            return MemoriesApiResults.Offline

        }

    }
}