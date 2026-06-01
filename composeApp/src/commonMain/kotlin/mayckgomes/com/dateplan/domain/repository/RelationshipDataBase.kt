package mayckgomes.com.dateplan.domain.repository

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.local.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.local.sqldelight.createRelationshipDatabase
import mayckgomes.com.dateplan.domain.models.relationship.RelationshipDomain

class RelationshipDataBase(driverFactory: DriverFactory) {

    private val database = createRelationshipDatabase(driverFactory)

    private val scope = CoroutineScope(Dispatchers.IO)

    fun getAll(): RelationshipDomain {

        val relationship = database.getAll().executeAsOneOrNull()

        return RelationshipDomain(
            id = relationship!!.id,
            idPartner = relationship.id_partner,
            namePartner = relationship.name_partner,
            initialDay = relationship.initial_day
        )
    }

    fun update(relationship: RelationshipDomain): RelationshipDomain {

        clear()

        scope.launch {

            database.insert(
                id = relationship.id,
                id_partner = relationship.idPartner,
                name_partner = relationship.namePartner,
                initial_day = relationship.initialDay
            )

        }

        return relationship

    }

    fun updateInitialDay(date: String) {

        database.updateInitialDate(date)

    }

    fun clear() {

        database.clear()

    }

    fun getPartnerName() = database.getName().executeAsOneOrNull()

}