package mayckgomes.com.dateplan.domain.repository

import DatePlan.Relacionamento
import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.repository.sqldelight.createRelationshipDatabase

class RelacionamentoDataBase(driverFactory: DriverFactory) {

    private val database = createRelationshipDatabase(driverFactory)

    fun getAll(): Relacionamento? {

        val relacionamento = database.getAll().executeAsOneOrNull()

        return if (relacionamento != null) Relacionamento(
            idConjuge = relacionamento.idConjuge,
            nomeConjuge = relacionamento.nomeConjuge,
            dataInicial = relacionamento.dataInicial
        ) else null
    }

    fun insert(idConjuge: String, nomeConjuge: String, dataInicial: String){

        clear()

        database.insert(
            idConjuge = idConjuge,
            nomeConjuge = nomeConjuge,
            dataInicial = dataInicial
        )

    }

    fun updateInitialDay(date: String){

        database.updateInitialDate(date)

    }

    fun clear(){

        database.clear()

    }

}