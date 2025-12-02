package mayckgomes.com.dateplan.data.api.relacionamento

sealed class RelationshipResult<out T> {
    data class Have<T>(val data: T) : RelationshipResult<T>()
    object DontHave : RelationshipResult<Nothing>()
    object Offline : RelationshipResult<Nothing>()
}