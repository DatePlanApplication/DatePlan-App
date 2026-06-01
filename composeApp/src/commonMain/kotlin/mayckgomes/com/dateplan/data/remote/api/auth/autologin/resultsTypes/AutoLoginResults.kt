package mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes

sealed class AutoLoginResults<out T> {
    data class Sucess<T>(val data: T) : AutoLoginResults<T>()
    object NotFound : AutoLoginResults<Nothing>()
    object Unauthorized : AutoLoginResults<Nothing>()
    object Offline : AutoLoginResults<Nothing>()
    object Fail : AutoLoginResults<Nothing>()
}