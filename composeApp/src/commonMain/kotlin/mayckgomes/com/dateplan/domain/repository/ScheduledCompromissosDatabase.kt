package mayckgomes.com.dateplan.domain.repository

import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.repository.sqldelight.createScheduledDatesDatabase
import mayckgomes.com.dateplan.domain.models.alarm.Alarm

class ScheduledDateDataBase(driverFactory: DriverFactory) {

    private val database = createScheduledDatesDatabase(driverFactory)

    fun addScheduledDate(id: Int, title: String, date: String, time: String, isAnteciped: Boolean): Long {

        database.insert(
            idDate = id.toLong(),
            title = title,
            date = date,
            time = time,
            isAnteciped = isAnteciped
        )

        return database.getLastInsertId().executeAsOne()

    }

    fun getScheduledDatesHistory(): List<Int> {

        return database.getAll().executeAsList().map {
            it.id.toInt()
        }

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

    fun getScheduledDateByDateId(id: Int): List<Alarm> {

        return database.getScheduleDateByDateId(id.toLong()).executeAsList().map {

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

    fun clearAll(){

        database.clear()

    }

    fun deleteById(id: Int){

        database.deleteOne(id.toLong())

    }

}