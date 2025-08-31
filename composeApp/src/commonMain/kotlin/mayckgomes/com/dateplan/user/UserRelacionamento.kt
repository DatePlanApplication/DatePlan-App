package mayckgomes.com.dateplan.user

import mayckgomes.com.dateplan.domain.models.user.UserModel

class UserRelacionamento: UserClass() {

    fun changeRelacionamentoState(state: Int? = null){

        _actualUser.value = UserModel(
            id = _actualUser.value.id,
            publicId = _actualUser.value.publicId,
            nome = _actualUser.value.nome,
            token = _actualUser.value.token,
            idRelacionamento = state,
            plano = _actualUser.value.plano
        )

    }

}