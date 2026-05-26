package mayckgomes.com.dateplan.domain.useCases.user

class DeleteUser(
    private val api: mayckgomes.com.dateplan.data.remote.api.user.ApiDeleteUser
) {

    suspend fun deleteUser(
        userId: Long
    ): mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults<Unit> {

        val request = api.deleteUser(userId)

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