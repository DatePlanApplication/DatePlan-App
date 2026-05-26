package mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes

sealed class AutoLoginResults<out T> {
    object Sucess : mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes.AutoLoginResults<Nothing>()
    object Fail : mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes.AutoLoginResults<Nothing>()
    object Offline : mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes.AutoLoginResults<Nothing>()
}