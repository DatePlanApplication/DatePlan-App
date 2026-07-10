package mayckgomes.com.dateplan.presentation.screens.main.main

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
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.core.utils.ContractsVersions
import mayckgomes.com.dateplan.data.remote.api.network.ApiVerifyNetworkStatus
import mayckgomes.com.dateplan.data.remote.api.user.resultsTypes.UserResults
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.network.NetworkApiResult
import mayckgomes.com.dateplan.domain.useCases.screens.SyncScreens
import mayckgomes.com.dateplan.domain.useCases.user.LogoutUser
import mayckgomes.com.dateplan.domain.useCases.user.UpdatePolicyPrivacy
import mayckgomes.com.dateplan.domain.useCases.user.UpdateTermsOfUse
import network.chaintech.kmp_date_time_picker.utils.now

class MainScreenViewmodel(
    userClass: SessionManager,
    private val networkStatusUseCase: NetworkStatusUseCase,
    private val verifyNetwork: ApiVerifyNetworkStatus,
    private val refreshScreens: SyncScreens,
    private val logoutUseCase: LogoutUser,
    private val sessionUseCase: SessionManager,
    private val updatePolicyPrivacyUseCase: UpdatePolicyPrivacy,
    private val updateTermsOfUseUseCase: UpdateTermsOfUse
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

    val versions = ContractsVersions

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

    private val _showUpdateAllContracts = MutableStateFlow(false)
    val showUpdateAllContracts = _showUpdateAllContracts.asStateFlow()

    fun setshowUpdateAllContracts(value: Boolean){

        _showUpdateAllContracts.value = value

    }

    private val _showUpdatePolicyPrivacy = MutableStateFlow(false)
    val showUpdatePolicyPrivacy = _showUpdatePolicyPrivacy.asStateFlow()

    fun setshowUpdatePolicyPrivacy(value: Boolean){

        _showUpdatePolicyPrivacy.value = value

    }

    private val _showUpdateTermsOfUse = MutableStateFlow(false)
    val showUpdateTermsOfUse = _showUpdateTermsOfUse.asStateFlow()

    fun setshowUpdateTermsOfUse(value: Boolean){

        _showUpdateTermsOfUse.value = value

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

    fun logout(
        onSucess: () -> Unit
    ){

        viewModelScope.launch{
            val result =  logoutUseCase.logout()

            when(result){

                is UserResults.Success ->  {

                    onSucess()
                    sessionUseCase.cleanActualUser()

                }

                else -> {

                }

            }
        }

    }

    fun updatePolicyPrivacy(){

        viewModelScope.launch{
            updatePolicyPrivacyUseCase.update(
                version = versions.POLICY_PRIVACY_VERSION,
                date = LocalDate.now().toString()
            )
        }

    }

    fun updateTermsOfUse(){

        viewModelScope.launch {
            updateTermsOfUseUseCase.update(
                version = versions.TERMS_OF_USE_VERSION,
                date = LocalDate.now().toString()
            )

        }

    }

    fun updateAllContracts(){
        viewModelScope.launch {

            updateTermsOfUseUseCase.update(
                version = versions.TERMS_OF_USE_VERSION,
                date = LocalDate.now().toString()
            )

            updatePolicyPrivacyUseCase.update(
                version = versions.POLICY_PRIVACY_VERSION,
                date = LocalDate.now().toString()
            )

        }
    }

    fun loadScreens() {

        refreshScreens.loadScreens()

        when {

             user.value.acceptTermsOfUseVersion != versions.TERMS_OF_USE_VERSION && user.value.acceptPolicyPrivacyVersion != versions.POLICY_PRIVACY_VERSION -> {

                 setshowUpdateAllContracts(true)

             }

            user.value.acceptTermsOfUseVersion != versions.TERMS_OF_USE_VERSION -> {

                setshowUpdateTermsOfUse(true)

            }

            user.value.acceptPolicyPrivacyVersion != versions.POLICY_PRIVACY_VERSION -> {

                setshowUpdatePolicyPrivacy(true)

            }

        }

    }


    init {

        loadScreens()

    }

}