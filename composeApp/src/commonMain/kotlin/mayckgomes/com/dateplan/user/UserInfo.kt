package mayckgomes.com.dateplan.user

import mayckgomes.com.dateplan.domain.models.user.UserModel

class UserInfo(
    private val userClass: UserClass
) {

    fun changeName(newName: String){
        userClass._actualUser.value = UserModel(
            id = userClass._actualUser.value.id,
            publicId = userClass._actualUser.value.publicId,
            nome = newName,
            token = userClass._actualUser.value.token,
            idRelacionamento = userClass._actualUser.value.idRelacionamento,
            plano = userClass._actualUser.value.plano
        )
    }

}