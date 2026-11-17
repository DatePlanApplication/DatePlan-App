package mayckgomes.com.dateplan.presentation.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.network.NetworkStatus
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.core.utils.Counter
import mayckgomes.com.dateplan.data.remote.api.auth.autologin.resultsTypes.AutoLoginResults
import mayckgomes.com.dateplan.domain.repository.UserLoginRepository
import mayckgomes.com.dateplan.domain.useCases.auth.AutoLoginUser
import mayckgomes.com.dateplan.domain.useCases.network.NetworkApiResult
import mayckgomes.com.dateplan.domain.useCases.network.VerifyNetworkStatus

class SplashViewmodel(
    private val loginRepository: UserLoginRepository,
    private val autoLoginUseCase: AutoLoginUser,
    private val verifyNetworkUseCase: VerifyNetworkStatus,
    private val networkStatusUseCase: NetworkStatusUseCase,
    private val userClass: SessionManager
) : ViewModel() {

    private val _splashState = MutableStateFlow(SplashNavgationManager.Loading)
    val splashState = _splashState.asStateFlow()

    private val _showWaitMsg = MutableStateFlow(false)
    val showWaitMsg = _showWaitMsg.asStateFlow()

    fun loadData() {
        viewModelScope.launch(Dispatchers.IO) {

            _splashState.value = SplashNavgationManager.Loading

            val networkResult = verifyNetworkUseCase.verifyNetwork()
            val user = loginRepository.getLoginData()

            val haveData = user.accessToken.isNotEmpty() && user.refreshToken.isNotEmpty()

            _splashState.value = when (networkResult) {

                NetworkApiResult.NoServiceAvailable -> SplashNavgationManager.NoServiceAvailable

                NetworkApiResult.Sucess ->
                    if (haveData) SplashNavgationManager.Main else SplashNavgationManager.Welcome

                // Sem internet: usa os dados locais ou avisa que não há rede
                NetworkApiResult.Offline ->
                    if (haveData) SplashNavgationManager.LoginOffline else SplashNavgationManager.NetworkError

                // Servidor fora do ar (ou verificação inconclusiva)
                NetworkApiResult.Maintenance,
                NetworkApiResult.Fail,
                NetworkApiResult.Error ->
                    if (haveData) SplashNavgationManager.LoginOffline else SplashNavgationManager.Maintenance
            }
        }
    }

    fun loginOffline(main: () -> Unit) {
        viewModelScope.launch {
            userClass.setUserByDb()
            main()
        }
    }

    /**
     * Chamado pela UI via LaunchedEffect(splashState) quando splashState == Main.
     * O próprio LaunchedEffect já garante que isto só roda uma vez por mudança
     * de estado — não precisa de guard extra aqui.
     */
    fun autoLogin(
        main: () -> Unit,
        welcome: () -> Unit,
        login: () -> Unit
    ) {
        viewModelScope.launch {

            val user = loginRepository.getLoginData()

            val request = autoLoginUseCase.login(
                accessToken = user.accessToken,
                refreshToken = user.refreshToken
            )

            when (request) {

                is AutoLoginResults.Sucess -> main()

                is AutoLoginResults.NotFound -> welcome()

                is AutoLoginResults.Unauthorized -> login()

                is AutoLoginResults.Fail -> login()

                is AutoLoginResults.Offline -> {
                    _splashState.value = SplashNavgationManager.LoginOffline
                }
            }
        }
    }

    fun setshowWaitMsg(value: Boolean) {
        _showWaitMsg.value = value
    }

    init {
        loadData()
        Counter()
            .start(
                onTimeTarget = { setshowWaitMsg(true) },
                target = 10
            )
    }

}