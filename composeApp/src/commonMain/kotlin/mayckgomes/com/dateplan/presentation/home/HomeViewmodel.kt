package mayckgomes.com.dateplan.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipResult
import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.dates.DeleteDate
import mayckgomes.com.dateplan.domain.useCases.dates.GetDates
import mayckgomes.com.dateplan.domain.useCases.relationship.VerifyRelationship
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkStatusState
import mayckgomes.com.dateplan.user.SessionManager

class HomeViewmodel(
    userClass: SessionManager,
    private val getDatesUseCase: GetDates,
    private val deleteDateUseCase: DeleteDate,
    private val relacionamentoUseCase: VerifyRelationship,
    private val networkUseCase: NetworkStatusState,
    private val userRelationshipUseCase: SessionManager
): ViewModel(){

    val user: StateFlow<User> =
        userClass.actualUser
            .map { (it as UserSession.Authenticated).user }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = (userClass.actualUser.value as UserSession.Authenticated).user
            )

    val isConnected = networkUseCase.isConected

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


    private val _compromissosList = MutableStateFlow<List<CompromissoResponse>>(emptyList())
    val compromissosList = _compromissosList.asStateFlow()

    fun setCompromissosList(list: List<CompromissoResponse>){
        _compromissosList.value = list
    }



    fun getCompromissos(){

        viewModelScope.launch {

            loadingIndicatorTrue()

            isLoadingTrue()

            setResultNone()

            if (isConnected.value){

                if (user.value.idRelacionamento == null) {

                    setResultNoRelacionamento()

                } else {

                    val result = getDatesUseCase.getDates(
                        user.value.idRelacionamento!!,
                        user.value.token
                    )

                    when(result) {

                        is DateResults.Success -> {

                            if (result.data.isEmpty()) {

                                setResultNoCompromisso()

                            } else {

                                setCompromissosList(result.data)

                                setResultHaveCompromisso()

                            }

                        }

                        else -> {

                            networkUseCase.setIsConected(false)

                            val listOffline = getDatesUseCase.getCompromissosOffline()

                            if (listOffline.isEmpty()) {

                                setResultNoCompromisso()

                            } else {

                                setCompromissosList(listOffline)

                                setResultHaveCompromisso()

                            }


                        }

                    }

                }

            } else {

                if (user.value.idRelacionamento == null){

                    setResultNoRelacionamento()

                } else {

                    val listOffline = getDatesUseCase.getCompromissosOffline()

                    if (listOffline.isEmpty()) {

                        setResultNoCompromisso()

                    } else {

                        setCompromissosList(listOffline)

                        setResultHaveCompromisso()

                    }

                }

            }


            isLoadingFalse()


        }

    }



    fun updateCompromissos(){

        viewModelScope.launch {

            loadingIndicatorTrue()

            isLoadingTrue()

            val relacionamento = relacionamentoUseCase.verifyRelacionamento(
                user.value.id,
                user.value.token
            )

            when (relacionamento){

                is RelationshipResult.Offline -> {

                    networkUseCase.setIsConected(false)

                    if (user.value.idRelacionamento == null) {

                        setResultNoRelacionamento()

                    } else {

                        val listOffline = getDatesUseCase.getCompromissosOffline()

                        if (listOffline.isEmpty()) {

                            setResultNoCompromisso()

                        } else {

                            setCompromissosList(listOffline)

                            setResultHaveCompromisso()

                        }

                    }


                }

                is RelationshipResult.DontHave -> {

                    networkUseCase.setIsConected(true)

                    userRelationshipUseCase.changeRelationshipState()

                    setResultNoRelacionamento()

                }

                is RelationshipResult.Have -> {

                    userRelationshipUseCase.changeRelationshipState(relacionamento.data)

                    val result = getDatesUseCase.getDates(
                        relacionamento.data,
                        user.value.token
                    )

                    when(result) {

                        is DateResults.Success -> {

                            networkUseCase.setIsConected(true)

                            if (result.data.isEmpty()) {

                                setResultNoCompromisso()

                            } else {

                                setCompromissosList(result.data)

                                setResultHaveCompromisso()

                            }

                        }

                        else -> {

                            networkUseCase.setIsConected(false)

                            val listOffline = getDatesUseCase.getCompromissosOffline()

                            if (listOffline.isEmpty()) {

                                setResultNoCompromisso()

                            } else {

                                setCompromissosList(listOffline)

                                setResultHaveCompromisso()

                            }
                        }
                    }

                }

            }

            isLoadingFalse()

        }

    }

    fun deleteCompromisso(id: Int, titulo: String){

        viewModelScope.launch{

            isLoadingTrue()

            deleteDateUseCase.deleteDate(
                idCompromisso = id,
                tituloCompromisso = titulo,
                token = user.value.token,
                idRelationship = user.value.idRelacionamento!!,
                userId = user.value.id
            )

            updateCompromissos()

        }
    }

}