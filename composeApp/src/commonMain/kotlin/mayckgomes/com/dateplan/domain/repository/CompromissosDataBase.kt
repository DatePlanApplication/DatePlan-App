package mayckgomes.com.dateplan.domain.repository

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.repository.sqldelight.createDatabase
import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse
import mayckgomes.com.dateplan.utils.DateParse

class CompromissosDataBase(driverFactory: DriverFactory) {

    private val database = createDatabase(driverFactory)

    private val _data = MutableStateFlow<List<CompromissoResponse>>(emptyList())
    val data = _data.asStateFlow()

    private val scope = CoroutineScope(Dispatchers.IO)

     fun getAll() {

        _data.value = database.compromissosQueries.getAll().executeAsList().map {
            CompromissoResponse(
                id = it.id.toInt(),
                data = it.data_,
                hora = it.hora,
                lugar = it.lugar,
                titulo = it.titulo,
                descricao = it.descricao,
                autor = it.autor,
                idIcone = it.idIcone.toInt(),
                idRelacionamento = it.idRelacionamento.toInt()
            )
        }

    }

     fun insert(compromisso: CompromissoResponse){

        scope.launch {
            database.compromissosQueries.insertCompromisso(
                id = compromisso.id.toLong(),
                data_ = compromisso.data,
                hora = compromisso.hora,
                lugar = compromisso.lugar,
                titulo = compromisso.titulo,
                descricao = compromisso.descricao,
                autor = compromisso.autor,
                idIcone = compromisso.idIcone.toLong(),
                idRelacionamento = compromisso.idRelacionamento.toLong()
            )
        }
    }

     fun clear(){

        database.compromissosQueries.clear()

    }

     fun update(compromissos: List<CompromissoResponse>){

        _data.value = compromissos

        scope.launch{

            clear()

            compromissos.forEach {

                insert(it)

            }
        }
    }

    fun verifyDate(date: LocalDate): Boolean {

        val list = database.compromissosQueries.getAll().executeAsList().map {

            DateParse(it.data_)

        }

        return date in list

    }

}