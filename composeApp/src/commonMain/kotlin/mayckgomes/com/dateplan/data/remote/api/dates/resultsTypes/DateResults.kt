package mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes

sealed class DateResults<out T> {

    data class Success<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults<T>()
    object Conflit: mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults<Nothing>()
    object NotFound: mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults<Nothing>()
    object Offline: mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults<Nothing>()

}