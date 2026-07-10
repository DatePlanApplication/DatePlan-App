package mayckgomes.com.dateplan.domain.repository

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.local.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.local.sqldelight.createMemoriesDatabase
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest

class MemoriesDatabase(driverFactory: DriverFactory) {

    private val database = createMemoriesDatabase(driverFactory)

    private val _data = MutableStateFlow<List<MemoryRequest>>(emptyList())
    val data = _data.asStateFlow()

    private val scope = CoroutineScope(Dispatchers.IO)

    fun getAll(): List<MemoryRequest> {

        return database.selectAll().executeAsList().map {
            MemoryRequest(
                id = it.id,
                date = it.date,
                local = it.local,
                title = it.title,
                description = it.description,
                iconId = it.id_icon,
                relationshipId = it.id_relationship,
                authorId = it.id_author
            )
        }

    }

    fun insert(memory: MemoryRequest) {

        scope.launch {
            database.insert(
                id = memory.id,
                date = memory.date,
                local = memory.local,
                title = memory.title,
                description = memory.description,
                id_icon = memory.iconId,
                id_relationship = memory.relationshipId,
                id_author = memory.authorId
            )
        }
    }

    fun clear() {

        database.clear()

    }

    fun update(memories: List<MemoryRequest>): List<MemoryRequest> {

        scope.launch {

            clear()

            memories.forEach {

                insert(it)

            }
        }

        return memories

    }

}