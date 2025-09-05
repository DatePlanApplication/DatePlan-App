package mayckgomes.com.dateplan.data.api.network

import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import mayckgomes.com.dateplan.data.api.Api

class ApiVerifyNetwork: Api() {

    suspend fun verifyNetwork(): Boolean {

        try {

            val request = client.get("https://clients3.google.com/generate_204")

            return request.status.value == 204

        } catch (_: Exception){

            return false

        }

    }

}