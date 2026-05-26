package mayckgomes.com.dateplan.domain.repository

import mayckgomes.com.dateplan.data.local.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.local.sqldelight.createScheduledDatesDatabase
import mayckgomes.com.dateplan.domain.models.alarm.Alarm

class ScheduledDateDataBase(driverFactory: DriverFactory) {

    private val database = createScheduledDatesDatabase(driverFactory)

    fun addScheduledDate(
        id: Long,
        title: String,
        date: String,
        time: String,
        isAnteciped: Boolean
    ): Long {

        database.insert(
            idDate = id,
            title = title,
            date = date,
            time = time,
            isAnteciped = isAnteciped
        )

        return database.getLastInsertId().executeAsOne()

    }

    fun getAll(): List<Alarm> {

        return database.getAll().executeAsList().map {

            Alarm(
                id = it.id,
                idDate = it.idDate,
                title = it.title,
                date = it.date,
                time = it.time,
                isAnteciped = it.isAnteciped
            )
        }

    }

    fun getScheduledDateByDateId(id: Long): List<Alarm> {

        return database.getScheduleDateByDateId(id).executeAsList().map {

            Alarm(
                id = it.id,
                idDate = it.idDate,
                title = it.title,
                date = it.date,
                time = it.time,
                isAnteciped = it.isAnteciped
            )
        }


    }

    fun deleteById(id: Int) {

        database.deleteOne(id.toLong())

    }

}