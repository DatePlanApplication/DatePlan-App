package mayckgomes.com.dateplan.data.api

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.HttpHeaders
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
            requestTimeoutMillis = 100000
        }

        install(Logging) {
            logger = object : Logger {
                override fun log(message: String) {
                    print(message)
                }
            }
            level = LogLevel.ALL
        }
    }
    val url = "https://api.example.com/v1"
//    val url = "http://192.168.0.1:8080/v1"
}