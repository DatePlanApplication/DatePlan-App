package mayckgomes.com.dateplan.user

import mayckgomes.com.dateplan.domain.models.user.UserModel

class UserInfo: UserClass() {

    fun changeName(newName: String){
        _actualUser.value = UserModel(
            id = _actualUser.value.id,
            publicId = _actualUser.value.publicId,
            nome = newName,
            token = _actualUser.value.token,
            idRelacionamento = _actualUser.value.idRelacionamento,
            plano = _actualUser.value.plano
        )
    }

}