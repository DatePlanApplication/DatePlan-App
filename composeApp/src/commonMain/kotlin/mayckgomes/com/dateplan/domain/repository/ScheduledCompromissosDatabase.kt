package mayckgomes.com.dateplan.domain.repository

import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.repository.sqldelight.createDatabase
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResponse

class ScheduledCompromissosDataBase(driverFactory: DriverFactory) {

    private val database = createDatabase(driverFactory)

    fun addScheduledCompromisso(compromissoResponse: CompromissoResponse){

        database.scheduledCompromissosQueries.insert(
            compromissoResponse.id.toLong(),
            compromissoResponse.data,
            compromissoResponse.hora
        )

    }

    fun getScheduledCompromissosHistory(): List<Int> {

        return database.scheduledCompromissosQueries.getAll().executeAsList().map {
            it.idCompromisso!!.toInt()
        }

    }

}