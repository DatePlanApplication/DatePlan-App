package mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes

sealed class AutoLoginResults<out T> {
    data class Sucess<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginResults<T>()
    object NotFound : mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginResults<Nothing>()
    object Unauthorized : mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginResults<Nothing>()
    object Offline : mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginResults<Nothing>()
}