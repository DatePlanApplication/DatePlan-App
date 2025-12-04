package mayckgomes.com.dateplan.presentation.profile

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.user.UserClass

class ProfileViewmodel(
    private val userClass: UserClass,
    private val network : NetworkScreens
): ViewModel() {

    val user = userClass.actualUser

    val isConnected = network.isConected

    private val _needCopy = MutableStateFlow(false)
    val needCopy = _needCopy.asStateFlow()

    fun needCopyTrue(){
        _needCopy.value = true
    }

    fun needCopyFalse(){
        _needCopy.value = false
    }


//    fun deleteRelacionamento(){
//
//        viewModelScope.launch {
//
//            isLoadingTrue()
//
//            relacionamentoUseCase.deleteRelacionamento()
//
//            userRelacionamentoUseCase.changeRelacionamentoState()
//
//            isLoadingFalse()
//
//        }
//
//
//    }


    fun logout(){

        userClass.logoutUser()

    }


}