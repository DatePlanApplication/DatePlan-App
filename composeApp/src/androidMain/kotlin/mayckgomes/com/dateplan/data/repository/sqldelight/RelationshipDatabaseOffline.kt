package mayckgomes.com.dateplan.data.repository.sqldelight

class RelationshipDatabaseOffline(driverFactory: DriverFactoryOffline) {

    private val database = createRelationshipDatabaseOffline(driverFactory)

    fun getPartnerName(): String? {

        val relacionamento = database.getAll().executeAsOneOrNull()

        return relacionamento?.nomeConjuge
    }

    fun getDayInitial(): String? {

        val relacionamento = database.getAll().executeAsOneOrNull()

        return relacionamento?.dataInicial
    }
}

