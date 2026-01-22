package mayckgomes.com.dateplan.domain.repository

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.repository.sqldelight.createDatesDatabase
import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse
import mayckgomes.com.dateplan.utils.DateParse

class DatesDataBase(driverFactory: DriverFactory) {

    private val database = createDatesDatabase(driverFactory)

    private val _data = MutableStateFlow<List<CompromissoResponse>>(emptyList())
    val data = _data.asStateFlow()

    private val scope = CoroutineScope(Dispatchers.IO)

     fun getAll() {

        _data.value = database.getAll().executeAsList().map {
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

     fun insert(date: CompromissoResponse){

        scope.launch {
            database.insertCompromisso(
                id = date.id.toLong(),
                data_ = date.data,
                hora = date.hora,
                lugar = date.lugar,
                titulo = date.titulo,
                descricao = date.descricao,
                autor = date.autor,
                idIcone = date.idIcone.toLong(),
                idRelacionamento = date.idRelacionamento.toLong()
            )
        }
    }

     fun clear(){

        database.clear()

    }

     fun update(dates: List<CompromissoResponse>){

        _data.value = dates

        scope.launch{

            clear()

            dates.forEach {

                insert(it)

            }
        }
    }

    fun verifyDate(date: LocalDate): Boolean {

        val list = database.getAll().executeAsList().map {

            DateParse(it.data_)

        }

        return date in list

    }

}