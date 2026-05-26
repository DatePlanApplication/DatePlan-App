package mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes

sealed class AutoLoginApiResults<Nothing> {
    object Sucess : mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes.AutoLoginApiResults<Nothing>()
    object Fail : mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes.AutoLoginApiResults<Nothing>()
    object Offline : mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes.AutoLoginApiResults<Nothing>()
}