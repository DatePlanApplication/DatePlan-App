package mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes

sealed class MemoriesResults<out T> {
    data class Success<T>(val data: T) : MemoriesResults<T>()
    object NotFound : MemoriesResults<Nothing>()
    object Conflit : MemoriesResults<Nothing>()
    object Offline : MemoriesResults<Nothing>()
    object Error : MemoriesResults<Nothing>()
}