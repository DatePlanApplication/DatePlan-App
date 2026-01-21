package mayckgomes.com.dateplan.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.network.ApiVerifyNetwork
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.user.SessionManager

class MainScreenViewmodel(
    userClass: SessionManager,
    private val networkScreens: NetworkScreens,
    private val verifyNetwork: ApiVerifyNetwork,
    private val refreshScreens: SyncScreens
): ViewModel() {

    val user = userClass.actualUser.value as UserSession.Authenticated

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

    private val _isTestingNetwork = MutableStateFlow(false)
    val isTestingNetwork = _isTestingNetwork.asStateFlow()

    fun setIsTestingNetwork(value: Boolean){
        _isTestingNetwork.value = value
    }




    fun networkTest(){

        viewModelScope.launch {

            setIsTestingNetwork(true)

            networkScreens.setIsConected(verifyNetwork.verifyNetwork().isSucess)

            setIsTestingNetwork(false)
        }

    }

    fun loadScreens(){

        refreshScreens.loadScreens()

    }


    init {

        loadScreens()

    }

}