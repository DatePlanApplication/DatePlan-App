package mayckgomes.com.dateplan.data.api.auth.refresh.resultsTypes

sealed class AutoLoginResults<out T> {
    object Sucess : AutoLoginResults<Nothing>()
    object Fail : AutoLoginResults<Nothing>()
    object Offline : AutoLoginResults<Nothing>()
}