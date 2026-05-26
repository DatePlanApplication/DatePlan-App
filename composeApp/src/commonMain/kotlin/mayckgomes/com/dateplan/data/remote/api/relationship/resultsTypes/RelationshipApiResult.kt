package mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes

sealed class RelationshipApiResult<out T> {
    data class Success<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult<T>()
    object NotFound : mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult<Nothing>()
    object Error : mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult<Nothing>()
    object Offline : mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipApiResult<Nothing>()
}
