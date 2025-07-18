package mayckgomes.com.dateplan.presentation.profile

import androidx.lifecycle.ViewModel
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.repository.UserLoginRepository

class ProfileViewmodel(
    private val userClass: UserClass
): ViewModel() {

    suspend fun logout(){

        userClass.logoutUser()

    }

}