package mayckgomes.com.dateplan.domain.useCases.user

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.repository.UserDataBase

class SaveUser(
    private val repository: UserDataBase
) {

    val scope = CoroutineScope(Dispatchers.IO)

    fun saveUser(
        id: Long,
        publicId: String,
        name: String,
        relationshipId: Long?,
        plan: String,
        acceptPolicyPrivacyVersion: Long
    ) {

        scope.launch {

            repository.setUser(
                id,
                publicId,
                name,
                relationshipId,
                plan,
                acceptPolicyPrivacyVersion
            )
        }

    }

}