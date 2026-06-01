package mayckgomes.com.dateplan.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.data.remote.api.network.ApiVerifyNetworkStatus
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.network.NetworkApiResult
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens

class MainScreenViewmodel(
    userClass: SessionManager,
    private val networkStatusUseCase: NetworkStatusUseCase,
    private val verifyNetwork: ApiVerifyNetworkStatus,
    private val refreshScreens: SyncScreens
) : ViewModel() {

    val user: StateFlow<User> =
        userClass.actualUser
            .filterIsInstance<UserSession.Authenticated>()
            .map { it.user }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = User.EMPTY
            )

    val network = networkStatusUseCase.asStateFlow()

    private val _showInviteRequest = MutableStateFlow(false)
    val showInviteRequest = _showInviteRequest.asStateFlow()

    fun setShowInviteRequest(value: Boolean) {
        _showInviteRequest.value = value
    }

    private val _showInviteList = MutableStateFlow(false)
    val showInviteList = _showInviteList.asStateFlow()

    fun setShowInviteList(value: Boolean) {
        _showInviteList.value = value
    }

    private val _isLoadingNetwork = MutableStateFlow(false)
    val isLoadingNetwork = _isLoadingNetwork.asStateFlow()

    fun setIsLoadingNetwork(value: Boolean) {
        _isLoadingNetwork.value = value
    }


    fun updateNetworkState() {

        viewModelScope.launch {

            setIsLoadingNetwork(true)

            val isConnect = verifyNetwork.verifyNetworkStatus() == NetworkApiResult.Sucess

            if (isConnect){

                networkStatusUseCase.setStatusOnline()

            } else {

                networkStatusUseCase.setStatusOffline()

            }

            setIsLoadingNetwork(false)
        }

    }

    fun loadScreens() {

        refreshScreens.loadScreens()

    }


    init {

        loadScreens()

    }

}