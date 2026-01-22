package mayckgomes.com.dateplan.domain.repository

import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.repository.sqldelight.createScheduledDatesDatabase
import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse

class ScheduledCompromissosDataBase(driverFactory: DriverFactory) {

    private val database = createScheduledDatesDatabase(driverFactory)

    fun addScheduledCompromisso(compromissoResponse: CompromissoResponse){

        database.insert(
            compromissoResponse.id.toLong(),
            compromissoResponse.data,
            compromissoResponse.hora
        )

    }

    fun getScheduledCompromissosHistory(): List<Int> {

        return database.getAll().executeAsList().map {
            it.idCompromisso!!.toInt()
        }

    }

}