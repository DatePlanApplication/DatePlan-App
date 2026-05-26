package mayckgomes.com.dateplan.data.remote.api.auth.refresh.resultsTypes

sealed class AutoLoginApiResults<Nothing> {
    object Sucess : AutoLoginApiResults<Nothing>()
    object Fail : AutoLoginApiResults<Nothing>()
    object Offline : AutoLoginApiResults<Nothing>()
}