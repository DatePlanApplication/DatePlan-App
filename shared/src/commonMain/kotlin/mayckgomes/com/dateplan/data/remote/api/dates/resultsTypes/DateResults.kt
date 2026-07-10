package mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes

sealed class DateResults<out T> {

    data class Success<T>(val data: T) : DateResults<T>()
    object Conflit : DateResults<Nothing>()
    object NotFound : DateResults<Nothing>()
    object Offline : DateResults<Nothing>()
    object Fail : DateResults<Nothing>()

}