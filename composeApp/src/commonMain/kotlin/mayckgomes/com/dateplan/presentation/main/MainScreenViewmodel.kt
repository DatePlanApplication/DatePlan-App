package mayckgomes.com.dateplan.presentation.main

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.user.UserClass

class MainScreenViewmodel(
    private val userClass: UserClass,
    private val networkScreens: NetworkScreens
): ViewModel() {

    val user = userClass.actualUser

    val network = networkScreens.isConected

    private val _showPedidoRequest = MutableStateFlow(false)
    val showPedidoRequest = _showPedidoRequest.asStateFlow()

    fun showPedidoRequestTrue(){
        _showPedidoRequest.value = true
    }

    fun showPedidoRequestFalse(){
        _showPedidoRequest.value = false
    }

    private val _showPedidoList = MutableStateFlow(false)
    val showPedidoList = _showPedidoList.asStateFlow()

    fun showPedidoListTrue(){
        _showPedidoList.value = true
    }

    fun showPedidoListFalse(){
        _showPedidoList.value = false
    }


}