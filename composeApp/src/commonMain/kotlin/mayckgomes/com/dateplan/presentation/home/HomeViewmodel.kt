package mayckgomes.com.dateplan.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.relacionamento.isFail
import mayckgomes.com.dateplan.data.api.relacionamento.isOffline
import mayckgomes.com.dateplan.data.api.relacionamento.isSucess
import mayckgomes.com.dateplan.domain.models.compromisso.isOffline
import mayckgomes.com.dateplan.domain.models.compromisso.isSucess
import mayckgomes.com.dateplan.domain.useCases.compromissos.DeleteCompromissos
import mayckgomes.com.dateplan.domain.useCases.compromissos.GetCompromissos
import mayckgomes.com.dateplan.domain.useCases.relacionamento.VerifyRelacionamento
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.UserRelacionamento

class HomeViewmodel(
    private val userClass: UserClass,
    private val getCompromissosUseCase: GetCompromissos,
    private val deleteCompromissosUseCase: DeleteCompromissos,
    private val relacionamentoUseCase: VerifyRelacionamento,
    private val networkUseCase: NetworkScreens,
    private val userRelacionamentoUseCase: UserRelacionamento
): ViewModel() {

    val isConnected = networkUseCase.isConected

    val user = userClass.actualUser

    val compromissosList = getCompromissosUseCase.data

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun isLoadingTrue(){
        _isLoading.value = true
    }

    fun isLoadingFalse(){
        _isLoading.value = false
    }


    private val _loadingIndicator = MutableStateFlow(false)
    val loadingIndicator = _loadingIndicator.asStateFlow()

    suspend fun loadingIndicatorTrue(){
        _loadingIndicator.value = true

        delay(100)

        _loadingIndicator.value = false

    }


    private val _loadingResult = MutableStateFlow(HomeLoadingResult.None)
    val loadingResult = _loadingResult.asStateFlow()

    fun setResultNone(){ _loadingResult.value = HomeLoadingResult.None }
    fun setResultNoRelacionamento(){ _loadingResult.value = HomeLoadingResult.NoRelacionamento }
    fun setResultNoCompromisso(){ _loadingResult.value = HomeLoadingResult.NoCompromisso }
    fun setResultHaveCompromisso(){ _loadingResult.value = HomeLoadingResult.HaveCompromisso }



    fun startLoadCompromissos(){

        viewModelScope.launch {

            loadingIndicatorTrue()

            isLoadingTrue()

            setResultNone()

            if (isConnected.value){

                if (user.value.idRelacionamento == null) {

                    setResultNoRelacionamento()

                } else {

                    getCompromissosUseCase.getCompromissos(
                        userClass.actualUser.value.idRelacionamento!!,
                        userClass.actualUser.value.token!!
                    )

                    val compromissoRequestResult = getCompromissosUseCase.resultado

                    when {

                        compromissoRequestResult.value.isSucess() -> {

                            if (compromissosList.value.isEmpty()) {

                                setResultNoCompromisso()

                            } else {

                                setResultHaveCompromisso()

                            }

                        }

                        compromissoRequestResult.value.isOffline() -> {

                            networkUseCase.setIsConected(false)

                            getCompromissosUseCase.getCompromissosOffline()

                            if (compromissosList.value.isEmpty()) {

                                setResultNoCompromisso()

                            } else {

                                setResultHaveCompromisso()

                            }


                        }

                    }

                }

            } else {

                if (user.value.idRelacionamento == null){

                    setResultNoRelacionamento()

                } else {

                    getCompromissosUseCase.getCompromissosOffline()

                    if (compromissosList.value.isEmpty()) {

                        setResultNoCompromisso()

                    } else {

                        setResultHaveCompromisso()

                    }

                }

            }


            isLoadingFalse()


        }

    }



    fun loadCompromissos(){

        viewModelScope.launch {

            loadingIndicatorTrue()

            isLoadingTrue()

            try {
                setResultNone()

                val relacionamento = relacionamentoUseCase.verifyRelacionamento(
                    userClass.actualUser.value.id!!,
                    userClass.actualUser.value.token!!
                )

                val VerifyRequestResult = relacionamentoUseCase.requestResult

                when {

                    VerifyRequestResult.value.isSucess() -> {

                        if (relacionamento == null) {

                            userRelacionamentoUseCase.changeRelacionamentoState(relacionamento)

                            setResultNoRelacionamento()

                        } else {

                            userRelacionamentoUseCase.changeRelacionamentoState(relacionamento)

                            getCompromissosUseCase.getCompromissos(
                                userClass.actualUser.value.idRelacionamento!!,
                                userClass.actualUser.value.token!!
                            )

                            val compromissoRequestResult = getCompromissosUseCase.resultado

                            when {

                                compromissoRequestResult.value.isSucess() -> {

                                    networkUseCase.setIsConected(true)

                                    if (compromissosList.value.isEmpty()) {

                                        setResultNoCompromisso()

                                    } else {

                                        setResultHaveCompromisso()

                                    }

                                }

                                compromissoRequestResult.value.isOffline() -> {

                                    networkUseCase.setIsConected(false)

                                    getCompromissosUseCase.getCompromissosOffline()

                                    if (compromissosList.value.isEmpty()) {

                                        setResultNoCompromisso()

                                    } else {

                                        setResultHaveCompromisso()

                                    }
                                }
                            }

                        }

                    }

                    VerifyRequestResult.value.isOffline() -> {

                        networkUseCase.setIsConected(false)

                        if (user.value.idRelacionamento == null) {

                            setResultNoRelacionamento()

                        } else {

                            getCompromissosUseCase.getCompromissosOffline()

                            if (compromissosList.value.isEmpty()) {

                                setResultNoCompromisso()

                            } else {

                                setResultHaveCompromisso()

                            }

                        }

                    }

                    VerifyRequestResult.value.isFail() -> {

                        userRelacionamentoUseCase.changeRelacionamentoState(null)

                        setResultNoRelacionamento()

                    }

                }
            } catch (_: Exception){

                networkUseCase.setIsConected(false)

                if (user.value.idRelacionamento == null){

                    setResultNoRelacionamento()

                } else {

                    getCompromissosUseCase.getCompromissosOffline()

                    if (compromissosList.value.isEmpty()) {

                        setResultNoCompromisso()

                    } else {

                        setResultHaveCompromisso()

                    }

                }

            }

            isLoadingFalse()

        }

    }

    fun deleteCompromisso(id: Int, titulo: String){

        viewModelScope.launch{

            isLoadingTrue()

            deleteCompromissosUseCase.deleteCompromisso(
                idCompromisso = id,
                tituloCompromisso = titulo
            )

            loadCompromissos()

        }
    }

    init {

        startLoadCompromissos()

    }

}