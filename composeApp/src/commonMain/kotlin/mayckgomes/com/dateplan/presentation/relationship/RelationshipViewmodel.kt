package mayckgomes.com.dateplan.presentation.relationship

import DatePlan.Relacionamento
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.data.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.data.api.relationship.resultsTypes.RelationshipResult
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.memories.GetMemories
import mayckgomes.com.dateplan.domain.useCases.relationship.DeleteRelationship
import mayckgomes.com.dateplan.domain.useCases.relationship.EditRelationshipInitialDay
import mayckgomes.com.dateplan.domain.useCases.relationship.GetRelationship
import mayckgomes.com.dateplan.domain.useCases.relationship.VerifyRelationship
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkStatusState
import mayckgomes.com.dateplan.user.SessionManager
import mayckgomes.com.dateplan.user.UserRelacionamento
import mayckgomes.com.dateplan.utils.DateParse

class RelationshipViewmodel(
    userClass: SessionManager,
    private val verifyRelationship: VerifyRelationship,
    private val relacionamentoRepository: GetRelationship,
    private val deleteRelationship: DeleteRelationship,
    private val userRelacionamento: UserRelacionamento,
    private val editInitialDay: EditRelationshipInitialDay,
    private val getMemories: GetMemories,
    private val networkStatusState: NetworkStatusState
): ViewModel() {

    val user = userClass.actualUser.value as UserSession.Authenticated

    val isConnected = networkStatusState.isConected

    val relacionamento = MutableStateFlow<Relacionamento?>(null)

    fun updatePartnerName(){

        viewModelScope.launch {

            loadingIndicatorTrue()

            setIsLoadingRelationship(true)

            val verifyRelacionamento =
                verifyRelationship.verifyRelacionamento(user.user.id, user.user.token)

            when(verifyRelacionamento){

                is RelationshipResult.Offline -> {

                    networkStatusState.setIsConected(false)

                    val relacionamentoOffline = relacionamentoRepository.getRelationshipOffline()

                    setNomePar(relacionamentoOffline!!.nomeConjuge)
                    setDayInitial(DateParse(relacionamentoOffline.dataInicial))

                }

                is RelationshipResult.DontHave -> {

                    userRelacionamento.changeRelacionamentoState()

                }

                is RelationshipResult.Have -> {

                    networkStatusState.setIsConected(true)

                    val relacionamento =
                        relacionamentoRepository.getRelationship()

                    when(relacionamento) {

                        is RelationshipResult.Have -> {

                            setNomePar(relacionamento.data.nomeConjuge)
                            setDayInitial(DateParse(relacionamento.data.dataInicial))

                        }

                        is RelationshipResult.Offline -> {

                            networkStatusState.setIsConected(false)

                            val relacionamentoOffline = relacionamentoRepository.getRelationshipOffline()

                            setNomePar(relacionamentoOffline!!.nomeConjuge)
                            setDayInitial(DateParse(relacionamentoOffline.dataInicial))
                        }

                        is RelationshipResult.DontHave -> {

                            userRelacionamento.changeRelacionamentoState()

                        }
                    }

                }

            }

            setIsLoadingRelationship(false)

        }

    }

    fun getPartnerName(){

        viewModelScope.launch {

            loadingIndicatorTrue()

            setIsLoadingRelationship(true)

            if (isConnected.value){

                if (user.user.idRelacionamento != null) {

                    val relacionamento =
                        relacionamentoRepository.getRelationship()

                    when(relacionamento){

                        is RelationshipResult.DontHave -> {

                            userRelacionamento.changeRelacionamentoState()

                        }
                        is RelationshipResult.Have -> {

                            setNomePar(relacionamento.data.nomeConjuge)
                            setDayInitial(DateParse(relacionamento.data.dataInicial))

                        }

                        is RelationshipResult.Offline -> {

                            networkStatusState.setIsConected(false)

                            val relacionamentoOffline = relacionamentoRepository.getRelationshipOffline()

                            setNomePar(relacionamentoOffline!!.nomeConjuge)
                            setDayInitial(DateParse(relacionamentoOffline.dataInicial))

                        }
                    }
                }


            } else {

                if (user.user.idRelacionamento != null){

                    val relacionamentoOffline = relacionamentoRepository.getRelationshipOffline()

                    setNomePar(relacionamentoOffline!!.nomeConjuge)
                    setDayInitial(DateParse(relacionamentoOffline.dataInicial))

                }

            }

            setIsLoadingRelationship(false)

        }

    }

    fun breakRelationship(){

        viewModelScope.launch {

            deleteRelationship.deleteRelacionamento()

        }

    }

    private val _loadingIndicator = MutableStateFlow(false)
    val loadingIndicator = _loadingIndicator.asStateFlow()

    suspend fun loadingIndicatorTrue(){
        _loadingIndicator.value = true

        delay(100)

        _loadingIndicator.value = false

    }


    private val _partnerName = MutableStateFlow("")
    val partnerName = _partnerName.asStateFlow()

    fun setNomePar(text: String){

        _partnerName.value = text

    }

    private val _isLoadingRelationship = MutableStateFlow(true)
    val isLoadingRelationship = _isLoadingRelationship.asStateFlow()

    fun setIsLoadingRelationship(value: Boolean){

        _isLoadingRelationship.value = value

    }


    private val _isLoadingMemories = MutableStateFlow(true)
    val isLoadingMemories = _isLoadingMemories.asStateFlow()

    fun setIsLoadingMemories(value: Boolean){

        _isLoadingMemories.value = value

    }


    private val _dayInitial = MutableStateFlow<LocalDate?>(null)
    val dayInitial = _dayInitial.asStateFlow()

    fun setDayInitial(date: LocalDate){

        _dayInitial.value = date


    }

    fun editDayInitial(date: LocalDate){

        _dayInitial.value = date

        viewModelScope.launch{

            editInitialDay.editInitialDay(date)

        }

    }


    private val _showDatePicker = MutableStateFlow(false)
    val showDatePicker = _showDatePicker.asStateFlow()

    fun setShowDatePicker(value: Boolean) {

        _showDatePicker.value = value

    }

    private val _showBreakRelationshipMenu = MutableStateFlow(false)
    val showBreakRelationshipMenu = _showBreakRelationshipMenu.asStateFlow()

    fun setShowBreakRelationshipMenu(value: Boolean){

        _showBreakRelationshipMenu.value = value

    }

    private val _showBreakRelationshipDialog = MutableStateFlow(false)
    val showBreakRelationshipDialog = _showBreakRelationshipDialog.asStateFlow()

    fun setShowBreakRelationshipDialog(value: Boolean){

        _showBreakRelationshipDialog.value = value

    }


    private val _showHelpDialog = MutableStateFlow(false)
    val showHelpDialog = _showHelpDialog.asStateFlow()

    fun setShowHelpDialog(value: Boolean) {

        _showHelpDialog.value = value
    }

    private val _showMemoryBottomSheet = MutableStateFlow(false)
    val showMemoryBottomSheet = _showMemoryBottomSheet.asStateFlow()

    fun setShowMemoryBottomSheet(value: Boolean){

        _showMemoryBottomSheet.value = value

    }

    private val _memories = MutableStateFlow<List<MemoryRequest>>(emptyList())
    val memories = _memories.asStateFlow()

    fun getMemories(){

        viewModelScope.launch{

            setIsLoadingMemories(true)

            val list = getMemories.getMemories()

            when(list){

                is MemoriesResults.Success ->{

                    networkStatusState.setIsConected(true)

                    _memories.value = list.data

                }

                else -> {

                    networkStatusState.setIsConected(false)

                    _memories.value = getMemories.getMemoriesOffline()

                }

            }

            setIsLoadingMemories(false)

        }

    }

    fun updateScreen(){

        viewModelScope.launch {

            loadingIndicatorTrue()

            launch{ updatePartnerName() }
            launch{ getMemories() }

        }

    }

}