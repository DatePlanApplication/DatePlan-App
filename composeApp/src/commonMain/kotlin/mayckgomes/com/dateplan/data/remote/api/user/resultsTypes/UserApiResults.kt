package mayckgomes.com.dateplan.data.remote.api.user.resultsTypes

sealed class UserApiResults<out T> {
    data class Success<T>(val data: T) : UserApiResults<T>()
    object Offline : UserApiResults<Nothing>()
}