package mayckgomes.com.dateplan.data.api

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

open class Api {

    val client = HttpClient(CIO){

        expectSuccess = false

        install(ContentNegotiation){
            json(Json {
                isLenient = true
                ignoreUnknownKeys = true
            })
        }

        install(HttpTimeout) {
            requestTimeoutMillis = 30000 // 30 segundos
        }
    }

    val url = "https://api.example.com/v1"
    //val url = "http://192.168.0.1:8080/v1"
}