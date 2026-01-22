package mayckgomes.com.dateplan.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.login.resultsTypes.LoginResults
import mayckgomes.com.dateplan.domain.repository.UserLoginRepository
import mayckgomes.com.dateplan.domain.useCases.login.AutoLoginUser
import mayckgomes.com.dateplan.domain.useCases.network.NetworkApiResult
import mayckgomes.com.dateplan.domain.useCases.network.VerifyNetworkStatus
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkStatusState
import mayckgomes.com.dateplan.user.SessionManager

class SplashViewmodel(
    private val loginRepository: UserLoginRepository,
    private val autoLoginUseCase: AutoLoginUser,
    private val verifyNetworkUseCase: VerifyNetworkStatus,
    private val networkStatusState: NetworkStatusState,
    private val userSession: SessionManager
): ViewModel() {

    private val _isLoading = MutableStateFlow(true)
    val isLoading = _isLoading.asStateFlow()

    fun setIsLoading(value: Boolean){
        _isLoading.value = value
    }

    val network = networkStatusState.isConected


    private val _splashState = MutableStateFlow<SplashNavgationManager?>(null)
    val splashState = _splashState.asStateFlow()

    // how this fun have a coroutine, cant have a return, use splashState
    fun loadData() {
        viewModelScope.launch(Dispatchers.IO) {

            setIsLoading(true)

            val user = loginRepository.getLoginData()
            val haveNetwork = verifyNetworkUseCase.verifyNetwork() == NetworkApiResult.Sucess
            val haveData = user.email.isNotEmpty() && user.senha.isNotEmpty()

            _splashState.value = when {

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

            userSession.loginOfflineUser()

            main()

        }

    }

    fun autoLogin(
        main: () -> Unit,
        welcome: () -> Unit
    ){
        viewModelScope.launch{

            val user = loginRepository.getLoginData()

            val request = autoLoginUseCase.login(user.email, user.senha)

            when(request){

                is LoginResults.Sucess -> {

                    main()

                }

                is LoginResults.NotFound -> {

                    welcome()

                }

                is LoginResults.Offline -> {

                    _splashState.value = SplashNavgationManager.LoginOffline

                }

            }
        }
    }

    fun setNetworkFalse(){
        networkStatusState.setIsConected(false)
    }

    init {

        loadData()

    }

}