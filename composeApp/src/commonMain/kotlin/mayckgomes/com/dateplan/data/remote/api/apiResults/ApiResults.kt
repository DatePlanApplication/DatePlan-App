package mayckgomes.com.dateplan.data.remote.api.apiResults

sealed interface ApiResult<out T> {

    data class Success<T>(
        val data: T
    ) : ApiResult<T>

    data object NotFound : ApiResult<Nothing>

    data object Unauthorized : ApiResult<Nothing>

    data object Conflit : ApiResult<Nothing>

    data object NetworkError : ApiResult<Nothing>

    data object UnknownError : ApiResult<Nothing>

}