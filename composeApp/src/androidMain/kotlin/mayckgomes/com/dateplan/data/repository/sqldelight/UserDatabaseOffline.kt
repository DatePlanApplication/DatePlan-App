package mayckgomes.com.dateplan.data.repository.sqldelight

import mayckgomes.com.dateplan.domain.models.user.User

class UserDatabaseOffline(driverFactory: DriverFactoryOffline) {

    private val database = createUserDatabaseOffline(driverFactory)

    fun getUser(): User? {

        val dbUser = database.getUser().executeAsOneOrNull()

        return if (dbUser != null) {
            User(
                id = dbUser.id.toInt(),
                publicId = dbUser.publicId,
                nome = dbUser.nome,
                token = dbUser.token,
                idRelacionamento = dbUser.idRelacionamento?.toInt(),
                plano = dbUser.plano
            )
        } else {
            null
        }
    }
}