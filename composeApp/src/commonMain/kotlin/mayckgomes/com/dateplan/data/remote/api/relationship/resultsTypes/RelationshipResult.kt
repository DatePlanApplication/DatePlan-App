package mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes

sealed class RelationshipResult<out T> {
    data class Have<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult<T>()
    object DontHave : mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult<Nothing>()
    object Offline : mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult<Nothing>()
}