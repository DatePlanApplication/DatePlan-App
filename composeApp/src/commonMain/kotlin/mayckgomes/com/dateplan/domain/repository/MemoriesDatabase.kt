package mayckgomes.com.dateplan.domain.repository

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.repository.sqldelight.createCompromissosDatabase
import mayckgomes.com.dateplan.data.repository.sqldelight.createMemoriesDatabase
import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest
import mayckgomes.com.dateplan.utils.DateParse

class MemoriesDatabase(driverFactory: DriverFactory) {

    private val database = createMemoriesDatabase(driverFactory)

    private val _data = MutableStateFlow<List<MemoryRequest>>(emptyList())
    val data = _data.asStateFlow()

    private val scope = CoroutineScope(Dispatchers.IO)

    fun getAll() {

        _data.value = database.selectAll().executeAsList().map {
            MemoryRequest(
                id = it.id.toInt(),
                data = it.data_,
                lugar = it.lugar,
                titulo = it.titulo,
                descricao = it.descricao,
                idIcone = it.idIcone.toInt(),
                idRelacionamento = it.idRelacionamento.toInt()
            )
        }

    }

    fun insert(memory: MemoryRequest){

        scope.launch {
            database.insert(
                id = memory.id.toLong(),
                data_ = memory.data,
                lugar = memory.lugar,
                titulo = memory.titulo,
                descricao = memory.descricao,
                idIcone = memory.idIcone.toLong(),
                idRelacionamento = memory.idRelacionamento.toLong()
            )
        }
    }

    fun clear(){

        database.clear()

    }

    fun update(memories: List<MemoryRequest>){

        _data.value = memories

        scope.launch{

            clear()

            memories.forEach {

                insert(it)

            }
        }
    }

}