package mayckgomes.com.dateplan.data.api.network

import io.ktor.client.request.get
import mayckgomes.com.dateplan.data.api.Api

class ApiVerifyNetwork: Api() {

    suspend fun verifyNetwork(): Boolean {

        try {

            val request = client.get("https://clients3.google.com/generate_204")

            if (request.status.value == 204){

                return true

            } else {

                return false

            }
        } catch (e: Exception){

            return false

        }

    }

}