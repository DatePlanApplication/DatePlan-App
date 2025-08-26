package mayckgomes.com.dateplan.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.useCases.login.AutoLoginUser
import mayckgomes.com.dateplan.domain.useCases.network.VerifyNetworkUser
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.domain.useCases.user.GetInfoUser
import mayckgomes.com.dateplan.domain.useCases.user.SaveInfoUser
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.repository.UserLoginRepository

class SplashViewmodel(
    private val userClass: UserClass,
    private val loginRepository: UserLoginRepository,
    private val AutoLoginUseCase: AutoLoginUser,
    private val VerifyNetworkUseCase: VerifyNetworkUser,
    private val networkScreens: NetworkScreens,
    private val userRepository: GetInfoUser
): ViewModel() {

    private val _isLoading = MutableStateFlow(true)
    val isLoading = _isLoading.asStateFlow()

    fun isLoadingTrue(){
        _isLoading.value = true
    }

    fun isLoadingFalse(){
        _isLoading.value = false
    }


    private val _haveData = MutableStateFlow(false)
    val haveData = _haveData.asStateFlow()

    fun haveDataTrue(){
        _haveData.value = true
    }

    fun haveDataFalse(){
        _haveData.value = false
    }

    val network = networkScreens.isConected

    val resultado = AutoLoginUseCase.resultado


    fun loadData(){

        val scope = CoroutineScope(Dispatchers.IO)

        scope.launch {

            isLoadingTrue()

            val user = loginRepository.getLoginData()

            val haveNetwork = VerifyNetworkUseCase.verifyNetwork()

            when{

                haveNetwork && (user.email.isEmpty() || user.email == null) -> haveDataFalse()

                haveNetwork && !(user.email.isEmpty() || user.email == null) -> {

                    AutoLoginUseCase.login(user.email, user.senha)

                    haveDataTrue()

                }

                !haveNetwork && !(user.email.isEmpty() || user.email == null) -> {

                    setNetworkFalse()

                    haveDataTrue()

                }

                !haveNetwork && (user.email.isEmpty() || user.email == null) -> {

                    setNetworkFalse()

                    haveDataFalse()

                }

            }


            isLoadingFalse()

        }

    }

    fun loginOffline(){
        userRepository.loginUser()
    }

    fun setNetworkFalse(){
        networkScreens.setIsConected(false)
    }

    init {

        loadData()

    }

}