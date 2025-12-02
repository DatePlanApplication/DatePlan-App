package mayckgomes.com.dateplan.data.api.compromisso

sealed class DateApiResults<out T> {
    data class Success<T>(val data: T) : DateApiResults<T>()
    object Conflit: DateApiResults<Nothing>()
    object NotFound: DateApiResults<Nothing>()
    object Error: DateApiResults<Nothing>()
    object Offline: DateApiResults<Nothing>()

}