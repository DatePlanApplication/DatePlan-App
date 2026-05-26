package mayckgomes.com.dateplan.data.remote.api.user.resultsTypes

sealed class UserResults<out T> {
    data class Success<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults<T>()
    object Offline: mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults<Nothing>()
}