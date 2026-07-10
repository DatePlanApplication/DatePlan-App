package mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes

sealed class LoginResults<out T> {
    data class Sucess<T>(val data: T) : LoginResults<T>()
    object NotFound : LoginResults<Nothing>()
    object Conflict : LoginResults<Nothing>()
    object Offline : LoginResults<Nothing>()
    object Error : LoginResults<Nothing>()
}