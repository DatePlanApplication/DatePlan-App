package mayckgomes.com.dateplan.domain.useCases.user

class PasswordUpdateUser(
    private val api: mayckgomes.com.dateplan.data.remote.api.user.ApiPasswordUpdate
) {

    suspend fun updatePassword(newPassword: String): mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults<Unit> {

        val request = api.updatePassword(
            newPassword = newPassword
        )

        return when(request){

            is mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserApiResults.Success -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults.Success(Unit)

            }

            else -> {

                _root_ide_package_.mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults.Offline

            }

        }

    }

}