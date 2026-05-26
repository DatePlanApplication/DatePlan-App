package mayckgomes.com.dateplan.data.remote.api.auth.register.resultsTypes

sealed class RegisterApiResults<out T> {
    data class Sucess<T>(val data: T) : RegisterApiResults<T>()
    object Conflit : RegisterApiResults<Nothing>()
    object Offline : RegisterApiResults<Nothing>()
}