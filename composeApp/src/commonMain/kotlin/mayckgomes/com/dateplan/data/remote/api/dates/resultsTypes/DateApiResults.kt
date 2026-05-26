package mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes

sealed class DateApiResults<out T> {
    data class Success<T>(val data: T) : DateApiResults<T>()
    object Conflit : DateApiResults<Nothing>()
    object NotFound : DateApiResults<Nothing>()
    object Offline : DateApiResults<Nothing>()

}