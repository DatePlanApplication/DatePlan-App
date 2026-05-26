package mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes

sealed class LoginResults<out T> {
    data class Sucess<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults<T>()
    object NotFound : mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults<Nothing>()
    object Offline : mayckgomes.com.dateplan.data.remote.api.auth.login.resultsTypes.LoginResults<Nothing>()
}