package mayckgomes.com.dateplan.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.domain.models.compromisso.CompromissoResponse
import mayckgomes.com.dateplan.domain.useCases.compromissos.GetCompromissos
import mayckgomes.com.dateplan.domain.useCases.relacionamento.VerifyRelacionamento
import mayckgomes.com.dateplan.user.UserClass

class HomeViewmodel(
    private val userClass: UserClass,
    private val compromissosUseCase: GetCompromissos,
    private val relacionamentoUseCase: VerifyRelacionamento
): ViewModel() {


    val user = userClass.actualUser



    private val _compromissosList = MutableStateFlow<List<CompromissoResponse>?>(emptyList())
    val compromissosList = _compromissosList.asStateFlow()

    fun changeList(list: List<CompromissoResponse>?){

        _compromissosList.value = list

    }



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

            if (userClass.actualUser.value.idRelacionamento == null || compromissosList.value == null){

                setResultNoRelacionamento()

            } else {

                changeList(compromissosUseCase.getCompromissos(userClass.actualUser.value.idRelacionamento!!,userClass.actualUser.value.token!!))

                if (compromissosList.value!!.isEmpty()){

                    setResultNoCompromisso()

                } else {

                    setResultHaveCompromisso()

                }

            }


            isLoadingFalse()


        }

    }



    fun loadCompromissos(){

        viewModelScope.launch {

            loadingIndicatorTrue()

            isLoadingTrue()

            setResultNone()

            val relacionamento = relacionamentoUseCase.verifyRelacionamento(userClass.actualUser.value.id!!,userClass.actualUser.value.token!!)

            if (relacionamento == null){

                userClass.changeRelacionamentoState(relacionamento)

                setResultNoRelacionamento()

            } else {

                userClass.changeRelacionamentoState(relacionamento)

                changeList(compromissosUseCase.getCompromissos(userClass.actualUser.value.idRelacionamento!!,userClass.actualUser.value.token!!))

                if (compromissosList.value!!.isEmpty()){

                    setResultNoCompromisso()

                } else {

                    setResultHaveCompromisso()

                }

            }


            isLoadingFalse()


        }

    }



    init {

        startLoadCompromissos()

    }

}