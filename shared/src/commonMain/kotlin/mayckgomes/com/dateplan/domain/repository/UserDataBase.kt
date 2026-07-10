package mayckgomes.com.dateplan.domain.repository

import mayckgomes.com.dateplan.data.local.sqldelight.DriverFactory
import mayckgomes.com.dateplan.data.local.sqldelight.createUserDatabase
import mayckgomes.com.dateplan.domain.models.auth.UserAuthData
import mayckgomes.com.dateplan.domain.models.user.User

class UserDataBase(driverFactory: DriverFactory) {

    private val database = createUserDatabase(driverFactory)

    fun getUser(): User? {

        val dbUser = database.getUser().executeAsOneOrNull()

        return if (dbUser != null) {
            User(
                id = dbUser.id,
                publicId = dbUser.publicId,
                name = dbUser.name,
                relationshipId = dbUser.id_relationship,
                plan = dbUser.plan,
                acceptPolicyPrivacyVersion = dbUser.acceptPolicyPrivacyVersion,
                acceptTermsOfUseVersion = dbUser.acceptTermsOfUseVersion
            )
        } else {
            null
        }
    }

    fun setUser(
        user: UserAuthData
    ) {

        clearUser()

        database.insert(
            id = user.id,
            publicId = user.publicId,
            name = user.name,
            id_relationship = user.relationshipId,
            plan = user.plan,
            acceptPolicyPrivacyVersion = user.acceptPolicyPrivacyVersion,
            acceptTermsOfUseVersion = user.acceptTermsOfUseVersion
        )
    }

    fun clearUser() {
        database.clear()
    }

    fun updateRelacionamento(value: Long?) {

        database.updateRelationship(value)

    }

}