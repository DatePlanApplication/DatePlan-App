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
import mayckgomes.com.dateplan.domain.models.date.DateResponse
import mayckgomes.com.dateplan.utils.DateParse

class DatesDataBase(driverFactory: DriverFactory) {

    private val database = createDatesDatabase(driverFactory)

    private val _data = MutableStateFlow<List<DateResponse>>(emptyList())
    val data = _data.asStateFlow()

    private val scope = CoroutineScope(Dispatchers.IO)

     fun getAll() {

        _data.value = database.getAll().executeAsList().map {
            DateResponse(
                id = it.id,
                date = it.date,
                time = it.time,
                local = it.local,
                title = it.title,
                description = it.description,
                iconId = it.id_icon,
                relationshipId = it.id_relationship,
                authorId = it.id_author
            )
        }

    }

     fun insert(date: DateResponse){

        scope.launch {
            database.insert(
                id = date.id,
                date = date.date,
                time = date.time,
                local = date.local,
                title = date.title,
                description = date.description,
                id_author = date.authorId,
                id_icon = date.iconId,
                id_relationship = date.relationshipId
            )
        }
    }

     fun clear(){

        database.clear()

    }

     fun update(dates: List<DateResponse>){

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

            DateParse(it.date)

        }

        return date in list

    }

}