package mayckgomes.com.dateplan.data.remote.api.user.resultsTypes

sealed class UserApiResults<out T> {
    data class Success<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults<T>()
    object Offline: mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults<Nothing>()
}