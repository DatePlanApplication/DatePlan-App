package mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes

sealed class RelationshipApiResult<out T> {
    data class Success<T>(val data: T) : RelationshipApiResult<T>()
    object NotFound : RelationshipApiResult<Nothing>()
    object Error : RelationshipApiResult<Nothing>()
    object Offline : RelationshipApiResult<Nothing>()
}
