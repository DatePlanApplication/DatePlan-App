package mayckgomes.com.dateplan.domain.repository

import mayckgomes.com.dateplan.data.local.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.local.sqldelight.createUserDatabase
import mayckgomes.com.dateplan.domain.models.user.User

class UserDataBase(driverFactory: DriverFactory) {

    private val database = createUserDatabase(driverFactory)

    fun getUser(): User {

        val dbUser = database.getUser().executeAsOne()

        return User(
            id = dbUser.id,
            publicId = dbUser.publicId,
            name = dbUser.name,
            relationshipId = dbUser.id_relationship,
            plan = dbUser.plan,
            acceptPolicyPrivacyVersion = dbUser.acceptPolicyPrivacyVersion
        )
    }

    fun setUser(
        id: Long,
        publicId: String,
        name: String,
        idRelationship: Long?,
        plan: String,
        acceptPolicyPrivacyVersion: Long
    ) {

        clearUser()

        database.insert(
            id = id,
            publicId = publicId,
            name = name,
            id_relationship = idRelationship,
            plan = plan,
            acceptPolicyPrivacyVersion = acceptPolicyPrivacyVersion
        )
    }

    fun clearUser() {
        database.clear()
    }

    fun updateRelacionamento(value: Long?) {

        database.updateRelationship(value)

    }

}