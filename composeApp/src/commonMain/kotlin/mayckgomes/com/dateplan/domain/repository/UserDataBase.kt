package mayckgomes.com.dateplan.domain.repository

import mayckgomes.com.dateplan.data.repository.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.repository.sqldelight.createUserDatabase
import mayckgomes.com.dateplan.domain.models.user.User

class UserDataBase(driverFactory: DriverFactory) {

    private val database = createUserDatabase(driverFactory)

    fun getUser(): User {

        val dbUser = database.getUser().executeAsOne()

        return User(
            id = dbUser.id.toInt(),
            publicId = dbUser.publicId,
            nome = dbUser.nome,
            token = dbUser.token,
            idRelacionamento = dbUser.idRelacionamento?.toInt(),
            plano = dbUser.plano
        )
    }

    fun setUser(id: Int, publicId: String, nome: String, token: String, idRelacionamento: Int?, plano: String){

        clearUser()

        database.insertUser(
            id = id.toLong(),
            publicId = publicId,
            nome = nome,
            token = token,
            idRelacionamento = idRelacionamento?.toLong(),
            plano = plano
        )
    }

    fun clearUser(){
        database.clear()
    }

    fun updateRelacionamento(value: Int?){

        database.updateRelacionamento(value?.toLong())

    }

}