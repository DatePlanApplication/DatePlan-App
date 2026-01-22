package mayckgomes.com.dateplan.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.network.ApiVerifyNetworkStatus
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.network.NetworkApiResult
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkStatusState
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.user.SessionManager

class MainScreenViewmodel(
    userClass: SessionManager,
    private val networkStatusState: NetworkStatusState,
    private val verifyNetwork: ApiVerifyNetworkStatus,
    private val refreshScreens: SyncScreens
): ViewModel() {

    val user = userClass.actualUser.value as UserSession.Authenticated

    val network = networkStatusState.isConected

    private val _showInviteRequest = MutableStateFlow(false)
    val showInviteRequest = _showInviteRequest.asStateFlow()

    fun setShowInviteRequest(value: Boolean){
        _showInviteRequest.value = value
    }

    private val _showInviteList = MutableStateFlow(false)
    val showInviteList = _showInviteList.asStateFlow()

    fun setShowInviteList(value: Boolean){
        _showInviteList.value = value
    }

    private val _isLoadingNetwork = MutableStateFlow(false)
    val isLoadingNetwork = _isLoadingNetwork.asStateFlow()

    fun setIsLoadingNetwork(value: Boolean){
        _isLoadingNetwork.value = value
    }


    fun updateNetworkState(){

        viewModelScope.launch {

            setIsLoadingNetwork(true)

            val isConnect = verifyNetwork.verifyNetworkStatus() == NetworkApiResult.Sucess

            networkStatusState.setIsConected(isConnect)

            setIsLoadingNetwork(false)
        }

    }

    fun loadScreens(){

        refreshScreens.loadScreens()

    }


    init {

        loadScreens()

    }

}