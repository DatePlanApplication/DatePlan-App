package mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes

sealed class DateApiResults<out T> {
    data class Success<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults<T>()
    object Conflit: mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults<Nothing>()
    object NotFound: mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults<Nothing>()
    object Offline: mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateApiResults<Nothing>()

}