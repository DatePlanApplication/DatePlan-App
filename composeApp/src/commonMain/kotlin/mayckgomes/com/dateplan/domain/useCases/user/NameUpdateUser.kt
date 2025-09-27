package mayckgomes.com.dateplan.domain.useCases.user

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.user.ApiNameUpdate
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.UserInfo

class NameUpdateUser(
    private val api: ApiNameUpdate,
    private val updateNameUser: UserInfo,
    private val user: UserClass
) {

    fun updateName(newName: String){

        CoroutineScope(Dispatchers.IO).launch{

            api.updateName(
                id = user.actualUser.value.id!!,
                newName = newName,
                token = user.actualUser.value.token!!
            )

            updateNameUser.changeName(newName)

        }




    }

}