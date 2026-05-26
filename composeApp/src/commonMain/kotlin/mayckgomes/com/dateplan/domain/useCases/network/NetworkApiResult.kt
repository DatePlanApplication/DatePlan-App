package mayckgomes.com.dateplan.domain.useCases.network

sealed class NetworkApiResult {
    object Sucess : NetworkApiResult()
    object Fail : NetworkApiResult()
    object Maintenance : NetworkApiResult()
    object NoServiceAvailable : NetworkApiResult()
}