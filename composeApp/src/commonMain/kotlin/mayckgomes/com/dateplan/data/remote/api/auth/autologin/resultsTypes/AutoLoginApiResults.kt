package mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes

sealed class AutoLoginApiResults<out T> {
    data class Sucess<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginApiResults<T>()
    object NotFound : mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginApiResults<Nothing>()
    object Unauthorized : mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginApiResults<Nothing>()
    object Offline : mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginApiResults<Nothing>()
}