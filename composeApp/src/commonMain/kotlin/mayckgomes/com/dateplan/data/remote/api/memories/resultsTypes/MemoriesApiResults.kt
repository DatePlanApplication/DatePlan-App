package mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes

sealed class MemoriesApiResults<out T> {
    data class Success<T>(val data: T) : MemoriesApiResults<T>()
    object Conflit : MemoriesApiResults<Nothing>()
    object NotFound : MemoriesApiResults<Nothing>()
    object Offline : MemoriesApiResults<Nothing>()
}