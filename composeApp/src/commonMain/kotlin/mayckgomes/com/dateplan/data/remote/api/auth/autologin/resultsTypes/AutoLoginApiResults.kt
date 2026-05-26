package mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes

sealed class AutoLoginApiResults<out T> {
    data class Sucess<T>(val data: T) : AutoLoginApiResults<T>()
    object NotFound : AutoLoginApiResults<Nothing>()
    object Unauthorized : AutoLoginApiResults<Nothing>()
    object Offline : AutoLoginApiResults<Nothing>()
}