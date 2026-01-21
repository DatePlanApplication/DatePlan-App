package mayckgomes.com.dateplan.user

import mayckgomes.com.dateplan.domain.models.user.UserSession

class UserName(
    private val userClass: SessionManager
) {

    fun changeName(newName: String){

        val user = userClass._actualUser.value as UserSession.Authenticated

        userClass._actualUser.value = UserSession.Authenticated(
            user.user.copy(nome = newName)
        )

    }

}