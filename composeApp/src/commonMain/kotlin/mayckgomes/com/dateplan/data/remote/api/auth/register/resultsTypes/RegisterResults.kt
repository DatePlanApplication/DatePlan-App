package mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes

sealed class RegisterResults<out T> {
    data class Sucess<T>(val data: T) : RegisterResults<T>()
    object Conflit : RegisterResults<Nothing>()
    object Offline : RegisterResults<Nothing>()
    object Error : RegisterResults<Nothing>()
}