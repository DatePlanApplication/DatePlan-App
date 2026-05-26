package mayckgomes.com.dateplan.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginResults
import mayckgomes.com.dateplan.domain.repository.UserLoginRepository
import mayckgomes.com.dateplan.domain.useCases.login.AutoLoginUser
import mayckgomes.com.dateplan.domain.useCases.network.NetworkApiResult
import mayckgomes.com.dateplan.domain.useCases.network.VerifyNetworkStatus
import mayckgomes.com.dateplan.domain.useCases.network.NetworkStatusState
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.core.utils.Counter

class SplashViewmodel(
    private val loginRepository: UserLoginRepository,
    private val autoLoginUseCase: AutoLoginUser,
    private val verifyNetworkUseCase: VerifyNetworkStatus,
    private val networkStatusState: NetworkStatusState,
    private val userClass: SessionManager
): ViewModel() {

    val network = networkStatusState.isConected

    private val _isLoading = MutableStateFlow(true)
    val isLoading = _isLoading.asStateFlow()

    fun setIsLoading(value: Boolean){
        _isLoading.value = value

    }

    private val _splashState = MutableStateFlow<SplashNavgationManager?>(null)
    val splashState = _splashState.asStateFlow()

    // how this fun have a coroutine, cant have a return, use splashState
    fun loadData() {
        viewModelScope.launch(Dispatchers.IO) {

            setIsLoading(true)

            val apiResult = verifyNetworkUseCase.verifyNetwork()

            val user = loginRepository.getLoginData()
            val haveNetwork = apiResult == NetworkApiResult.Sucess
            val isInMaintenance = apiResult == NetworkApiResult.Maintenance
            val servicesIsNotAvailable = apiResult == NetworkApiResult.NoServiceAvailable
            val haveData = user.accessToken.isNotEmpty() && user.refreshToken.isNotEmpty()

            _splashState.value = when {

                servicesIsNotAvailable -> {

                    setIsLoading(false)
                    SplashNavgationManager.NoServiceAvailable
                }

                isInMaintenance -> {

                    setIsLoading(false)
                    SplashNavgationManager.Maintenance
                }

                haveNetwork && !haveData ->
                    SplashNavgationManager.Welcome

                haveNetwork && haveData ->
                    SplashNavgationManager.Main

                !haveNetwork && haveData -> {

                    setNetworkFalse()

                    SplashNavgationManager.LoginOffline
                }

                else -> {

                    setNetworkFalse()

                    setIsLoading(false)

                    SplashNavgationManager.NetworkError

                }
            }

            setIsLoading(false)
        }
    }

    fun loginOffline(
        main: () -> Unit,
    ){

        viewModelScope.launch {

            userClass.setUserByDb()

            main()

        }

    }

    fun autoLogin(
        main: () -> Unit,
        welcome: () -> Unit,
        login: () -> Unit
    ){
        viewModelScope.launch{

            val user = loginRepository.getLoginData()

            val request = autoLoginUseCase.login(
                accessToken = user.accessToken,
                refreshToken = user.refreshToken
            )

            when(request){

                is mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginResults.Sucess -> {

                    main()

                }

                is mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginResults.NotFound -> {

                    welcome()

                }

                is mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginResults.Unauthorized -> {

                    login()

                }

                is mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginResults.Offline -> {

                    _splashState.value = SplashNavgationManager.LoginOffline

                }

            }
        }
    }

    fun setNetworkFalse(){
        networkStatusState.setIsConected(false)
    }

    private val _showWaitMsg = MutableStateFlow(false)
    val showWaitMsg = _showWaitMsg.asStateFlow()

    fun setshowWaitMsg(value: Boolean){

        _showWaitMsg.value = value

    }

    init {

        loadData()
        Counter()
            .start(
            onTimeTarget = {setshowWaitMsg(true)},
            target = 10
        )

    }

}