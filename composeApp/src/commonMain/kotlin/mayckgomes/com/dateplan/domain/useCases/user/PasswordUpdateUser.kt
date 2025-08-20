package mayckgomes.com.dateplan.domain.useCases.user

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.user.ApiPasswordUpdate
import mayckgomes.com.dateplan.user.UserClass

class PasswordUpdateUser(
    private val api: ApiPasswordUpdate,
    private val user: UserClass
) {

    fun updatePassword(newPassword: String){

        CoroutineScope(Dispatchers.IO).launch {

            api.updatePassword(
                id = user.actualUser.value.id!!,
                newPassword = newPassword,
                token = user.actualUser.value.token!!
            )
        }

    }

}