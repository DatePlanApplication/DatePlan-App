package mayckgomes.com.dateplan.data.api.login.resultsTypes

sealed class LoginResults<out T> {
    data class Sucess<T>(val data: T) : LoginResults<T>()
    object NotFound : LoginResults<Nothing>()
    object Offline : LoginResults<Nothing>()
}