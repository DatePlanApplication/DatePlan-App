package mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes

sealed class MemoriesResults<out T> {
    data class Success<T>(val data: T) : mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults<T>()
    object NotFound: mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults<Nothing>()
    object Conflit: mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults<Nothing>()
    object Offline: mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults<Nothing>()
}