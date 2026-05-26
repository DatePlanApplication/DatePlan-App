package mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes

sealed class MemoriesApiResults<out T> {
    data class Success<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults<T>()
    object Conflit: mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults<Nothing>()
    object NotFound: mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults<Nothing>()
    object Offline: mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesApiResults<Nothing>()
}