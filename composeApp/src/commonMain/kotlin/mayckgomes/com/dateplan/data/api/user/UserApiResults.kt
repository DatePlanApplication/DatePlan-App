package mayckgomes.com.dateplan.data.api.user

sealed class UserApiResults<out T> {
    data class Success<T>(val data: T) : UserApiResults<T>()
    object Offline: UserApiResults<Nothing>()
}