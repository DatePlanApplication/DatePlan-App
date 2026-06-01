package mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes

sealed class RelationshipResult<out T> {
    data class Sucess<T>(val data: T) : RelationshipResult<T>()
    object NotFound : RelationshipResult<Nothing>()
    object Offline : RelationshipResult<Nothing>()
    object Error : RelationshipResult<Nothing>()
}