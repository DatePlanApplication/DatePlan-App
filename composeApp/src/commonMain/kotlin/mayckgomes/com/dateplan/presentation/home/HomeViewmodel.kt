package mayckgomes.com.dateplan.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipResult
import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse
import mayckgomes.com.dateplan.domain.models.memories.MemoryCreateRequest
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.dates.DeleteDate
import mayckgomes.com.dateplan.domain.useCases.dates.GetDates
import mayckgomes.com.dateplan.domain.useCases.memories.CreateMemories
import mayckgomes.com.dateplan.domain.useCases.relationship.VerifyRelationship
import mayckgomes.com.dateplan.domain.useCases.network.NetworkStatusState
import mayckgomes.com.dateplan.user.SessionManager

class HomeViewmodel(
    userClass: SessionManager,
    private val getDatesUseCase: GetDates,
    private val deleteDateUseCase: DeleteDate,
    private val createMemoriesUseCase: CreateMemories,
    private val relacionamentoUseCase: VerifyRelationship,
    private val networkUseCase: NetworkStatusState,
    private val userRelationshipUseCase: SessionManager
): ViewModel(){

    val user: StateFlow<User> =
        userClass.actualUser
            .filterIsInstance<UserSession.Authenticated>()
            .map { it.user }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = User.EMPTY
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
    fun setResultNoRelationship(){ _loadingResult.value = HomeLoadingResult.DontHaveRelationship }
    fun setResultNoDates(){ _loadingResult.value = HomeLoadingResult.DontHaveDates }
    fun setResultHaveDates(){ _loadingResult.value = HomeLoadingResult.HaveDates }


    private val _datesList = MutableStateFlow<List<CompromissoResponse>>(emptyList())
    val datesList = _datesList.asStateFlow()

    fun setDatesList(list: List<CompromissoResponse>){
        _datesList.value = list
    }



    fun getDates(){

        viewModelScope.launch {

            loadingIndicatorTrue()

            isLoadingTrue()

            setResultNone()

            if (isConnected.value){

                if (user.value.idRelacionamento == null) {

                    setResultNoRelationship()

                } else {

                    val result = getDatesUseCase.getDates(
                        user.value.idRelacionamento!!,
                        user.value.token
                    )

                    when(result) {

                        is DateResults.Success -> {

                            if (result.data.isEmpty()) {

                                setResultNoDates()

                            } else {

                                setDatesList(result.data)

                                setResultHaveDates()

                            }

                        }

                        else -> {

                            networkUseCase.setIsConected(false)

                            val listOffline = getDatesUseCase.getDatesOffline()

                            if (listOffline.isEmpty()) {

                                setResultNoDates()

                            } else {

                                setDatesList(listOffline)

                                setResultHaveDates()

                            }


                        }

                    }

                }

            } else {

                if (user.value.idRelacionamento == null){

                    setResultNoRelationship()

                } else {

                    val listOffline = getDatesUseCase.getDatesOffline()

                    if (listOffline.isEmpty()) {

                        setResultNoDates()

                    } else {

                        setDatesList(listOffline)

                        setResultHaveDates()

                    }

                }

            }


            isLoadingFalse()


        }

    }



    fun updateDate(){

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

                        setResultNoRelationship()

                    } else {

                        val listOffline = getDatesUseCase.getDatesOffline()

                        if (listOffline.isEmpty()) {

                            setResultNoDates()

                        } else {

                            setDatesList(listOffline)

                            setResultHaveDates()

                        }

                    }


                }

                is RelationshipResult.DontHave -> {

                    networkUseCase.setIsConected(true)

                    userRelationshipUseCase.changeRelationshipState()

                    setResultNoRelationship()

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

                                setResultNoDates()

                            } else {

                                setDatesList(result.data)

                                setResultHaveDates()

                            }

                        }

                        else -> {

                            networkUseCase.setIsConected(false)

                            val listOffline = getDatesUseCase.getDatesOffline()

                            if (listOffline.isEmpty()) {

                                setResultNoDates()

                            } else {

                                setDatesList(listOffline)

                                setResultHaveDates()

                            }
                        }
                    }

                }

            }

            isLoadingFalse()

        }

    }

    fun deleteDate(id: Int, titulo: String){

        viewModelScope.launch{

            isLoadingTrue()

            deleteDateUseCase.deleteDate(
                idCompromisso = id,
                tituloCompromisso = titulo,
                token = user.value.token,
                idRelationship = user.value.idRelacionamento!!,
                userId = user.value.id
            )

            updateDate()

        }
    }


    fun addToMemory(date: CompromissoResponse){

        viewModelScope.launch {

            if (user.value.idRelacionamento == null){

                setResultNoRelationship()

            } else {

                val result = createMemoriesUseCase.createMemories(
                    memory = MemoryCreateRequest(
                        data = date.data,
                        lugar = date.lugar,
                        titulo = date.titulo,
                        descricao = date.descricao,
                        idIcone = date.idIcone,
                        idRelacionamento = date.idRelacionamento
                    ),
                    token = user.value.token
                )

                when(result){

                    is MemoriesResults.Success -> {

                        deleteDate(
                            id = date.id,
                            titulo = date.titulo
                        )

                    }

                    is MemoriesResults.NotFound -> {

                        setResultNoRelationship()

                    }


                    else -> {

                        networkUseCase.setIsConected(false)

                    }

                }

            }

            isLoadingFalse()

        }

    }

}