package mayckgomes.com.dateplan.data.remote.api

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException
import kotlinx.io.IOException
import mayckgomes.com.dateplan.core.error.errorHandler.ErrorHandler
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.data.remote.api.apiResults.ApiResult
import mayckgomes.com.dateplan.domain.repository.UserLoginRepository
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

const val baseUrl = "https://api.example.com"
//const val baseUrl = "http://192.168.0.1:8080"

open class Api : KoinComponent {

    val loginRepository by inject<UserLoginRepository>()

    val errorReport by inject<ErrorHandler>()

    val networkStatus by inject<NetworkStatusUseCase>()

    val client = inject<ApiClient>().value.client

    val authClient = inject<ApiAuthClient>().value.authClient

    protected suspend inline fun <T> safeRequest(
        crossinline block: suspend () -> T
    ): ApiResult<T> {

        return try {

            networkStatus.setStatusOnline()

            ApiResult.Success(block())

        } catch (e: ClientRequestException) {

            networkStatus.setStatusOnline()

            when (e.response.status.value) {

                401 -> ApiResult.Unauthorized

                404 -> ApiResult.NotFound

                409 -> ApiResult.Conflit

                else -> ApiResult.UnknownError
            }

        } catch (_: ServerResponseException){

            networkStatus.setStatusMaintenance()

            return ApiResult.UnknownError

        } catch (_: IOException) {

            networkStatus.setStatusOffline()

            ApiResult.NetworkError

        } catch (e: Exception) {

            errorReport.handle(e)

            println("===========================")
            println(e.stackTraceToString())
            println("===========================")

            ApiResult.UnknownError
        }
    }
}