package mayckgomes.com.dateplan.data.api.auth.login.resultsTypes

sealed class LoginApiResults<out T> {
    data class Sucess<T>(val data: T) : LoginApiResults<T>()
    object NotFound : LoginApiResults<Nothing>()
    object Offline : LoginApiResults<Nothing>()
}