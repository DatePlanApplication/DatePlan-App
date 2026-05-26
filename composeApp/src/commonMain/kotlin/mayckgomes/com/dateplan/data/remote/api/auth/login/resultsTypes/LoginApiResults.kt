package mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes

sealed class LoginApiResults<out T> {
    data class Sucess<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginApiResults<T>()
    object NotFound : mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginApiResults<Nothing>()
    object Offline : mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginApiResults<Nothing>()
}