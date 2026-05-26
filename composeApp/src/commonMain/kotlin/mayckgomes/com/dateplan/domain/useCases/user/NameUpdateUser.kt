package mayckgomes.com.dateplan.domain.useCases.user

import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.user.ApiNameUpdate

class NameUpdateUser(
    private val api: ApiNameUpdate,
    private val userClass: SessionManager
) {

    suspend fun updateName(newName: String): mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults<Unit> {

        val request = api.updateName(
            newName = newName
        )


        return when(request){

            is mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults.Success -> {

                userClass.changeName(newName)

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults.Success(Unit)

            }

            else -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults.Offline

            }

        }
    }

}