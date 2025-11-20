package mayckgomes.com.dateplan.domain.repository

import DatePlan.Relacionamento
import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.repository.sqldelight.createRelacionamentoDatabase

class RelacionamentoDataBase(driverFactory: DriverFactory) {

    private val database = createRelacionamentoDatabase(driverFactory)

    fun getAll(): Relacionamento {

        val relacionamento = database.getAll().executeAsOne()

        return Relacionamento(
            idConjuge = relacionamento.idConjuge,
            nomeConjuge = relacionamento.nomeConjuge,
            dataInicial = relacionamento.dataInicial
        )
    }

    fun getName(): String{

        return database.getName().executeAsOne()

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