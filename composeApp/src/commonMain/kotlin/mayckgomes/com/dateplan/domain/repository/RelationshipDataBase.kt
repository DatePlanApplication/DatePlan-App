package mayckgomes.com.dateplan.domain.repository

import DatePlan.Relationship
import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.repository.sqldelight.createRelationshipDatabase

class RelationshipDataBase(driverFactory: DriverFactory) {

    private val database = createRelationshipDatabase(driverFactory)

    fun getAll(): Relationship? {

        val relationship = database.getAll().executeAsOneOrNull()

        return relationship
    }

    fun insert(id: Long, idPartner: Long, namePartner: String, initialDay: String){

        clear()

        database.insert(
            id = id,
            id_partner = idPartner,
            name_partner = namePartner,
            initial_day = initialDay
        )

    }

    fun updateInitialDay(date: String){

        database.updateInitialDate(date)

    }

    fun clear(){

        database.clear()

    }

}