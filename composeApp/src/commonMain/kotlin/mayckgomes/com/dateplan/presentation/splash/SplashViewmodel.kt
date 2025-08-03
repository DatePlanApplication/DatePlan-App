package mayckgomes.com.dateplan.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.useCases.login.AutoLoginUser
import mayckgomes.com.dateplan.user.repository.UserLoginRepository

class SplashViewmodel(
    private val repository: UserLoginRepository,
    private val useCase: AutoLoginUser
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


    val resultado = useCase.resultado


    fun loadData(){

        val scope = CoroutineScope(Dispatchers.IO)

        scope.launch {

            isLoadingTrue()

            val user = repository.getLoginData()

            if (user.email.isEmpty() || user.email == null){

                haveDataFalse()

            } else {

                useCase.login(user.email,user.senha)

                haveDataTrue()

            }

            isLoadingFalse()

        }

    }

    init {

        loadData()

    }

}