package mayckgomes.com.dateplan.data.remote.api.user.resultsTypes

sealed class UserResults<out T> {
    data class Success<T>(val data: T) : UserResults<T>()
    object Conflit : UserResults<Nothing>()
    object Offline : UserResults<Nothing>()
    object Error : UserResults<Nothing>()
}