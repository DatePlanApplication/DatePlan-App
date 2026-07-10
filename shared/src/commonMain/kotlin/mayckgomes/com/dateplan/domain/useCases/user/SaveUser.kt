package mayckgomes.com.dateplan.domain.useCases.user

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.models.auth.UserAuthData
import mayckgomes.com.dateplan.domain.repository.UserDataBase

class SaveUser(
    private val repository: UserDataBase
) {

    val scope = CoroutineScope(Dispatchers.IO)

    fun saveUser(
        user: UserAuthData
    ) {

        scope.launch {

            repository.setUser(
                user = user
            )
        }

    }

}