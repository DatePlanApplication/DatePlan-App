package mayckgomes.com.dateplan.presentation.relationship

import DatePlan.Relationship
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
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.memories.GetMemories
import mayckgomes.com.dateplan.domain.useCases.network.NetworkStatusState
import mayckgomes.com.dateplan.domain.useCases.relationship.DeleteRelationship
import mayckgomes.com.dateplan.domain.useCases.relationship.EditRelationshipInitialDay
import mayckgomes.com.dateplan.domain.useCases.relationship.GetRelationship
import mayckgomes.com.dateplan.domain.useCases.relationship.VerifyRelationship
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.core.utils.DateParse
import network.chaintech.kmp_date_time_picker.utils.now

class RelationshipViewmodel(
    userClass: SessionManager,
    private val verifyRelationshipUseCase: VerifyRelationship,
    private val relationshipUsecase: GetRelationship,
    private val deleteRelationship: DeleteRelationship,
    private val userRelationship: SessionManager,
    private val editInitialDay: EditRelationshipInitialDay,
    private val getMemories: GetMemories,
    private val networkStatusState: NetworkStatusState
): ViewModel() {

    val user: StateFlow<User> =
        userClass.actualUser
            .filterIsInstance<UserSession.Authenticated>()
            .map { it.user }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = User.EMPTY
            )

    val isConnected = networkStatusState.isConected

    val relacionamento = MutableStateFlow<Relationship?>(null)

    fun updatePartnerName(){

        viewModelScope.launch {

            loadingIndicatorTrue()

            setIsLoadingRelationship(true)

            val verifyRelacionamento =
                verifyRelationshipUseCase.verifyRelacionamento()

            when(verifyRelacionamento){

                is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.Offline -> {

                    networkStatusState.setIsConected(false)

                    val relacionamentoOffline = relationshipUsecase.getRelationshipOffline()

                    setPartnerName(relacionamentoOffline!!.name_partner)
                    setDayInitial(DateParse(relacionamentoOffline.initial_day))

                }

                is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.DontHave -> {

                    networkStatusState.setIsConected(true)

                    userRelationship.changeRelationshipState()

                }

                is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.Have -> {

                    networkStatusState.setIsConected(true)

                    //userRelationship.changeRelationshipState(verifyRelacionamento.data)

                    val relationship =
                        relationshipUsecase.getRelationship(
                            userid = user.value.id,
                            userName = user.value.name
                        )

                    when(relationship) {

                        is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.Have -> {

                            networkStatusState.setIsConected(true)

                            setPartnerName(relationship.data.name_partner)
                            setDayInitial(DateParse(relationship.data.initial_day))

                        }

                        is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.Offline -> {

                            networkStatusState.setIsConected(false)

                            val relacionamentoOffline = relationshipUsecase.getRelationshipOffline()

                            setPartnerName(relacionamentoOffline!!.name_partner)
                            setDayInitial(DateParse(relacionamentoOffline.initial_day))
                        }

                        is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.DontHave -> {

                            networkStatusState.setIsConected(true)

                            userRelationship.changeRelationshipState()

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

                if (user.value.relationshipId != null) {

                    val relationship =
                        relationshipUsecase.getRelationship(
                            userid = user.value.id,
                            userName = user.value.name
                        )

                    when(relationship){

                        is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.DontHave -> {

                            userRelationship.changeRelationshipState()

                        }
                        is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.Have -> {

                            setPartnerName(relationship.data.name_partner)
                            setDayInitial(DateParse(relationship.data.initial_day))

                        }

                        is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.Offline -> {

                            networkStatusState.setIsConected(false)

                            val relacionamentoOffline = relationshipUsecase.getRelationshipOffline()

                            setPartnerName(relacionamentoOffline!!.name_partner)
                            setDayInitial(DateParse(relacionamentoOffline.initial_day))

                        }
                    }
                }


            } else {

                if (user.value.relationshipId != null){

                    val relacionamentoOffline = relationshipUsecase.getRelationshipOffline()

                    setPartnerName(relacionamentoOffline!!.name_partner)
                    setDayInitial(DateParse(relacionamentoOffline.initial_day))

                }

            }

            setIsLoadingRelationship(false)

        }

    }

    fun breakRelationship(){

        viewModelScope.launch {

            deleteRelationship.deleteRelationship()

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

    fun setPartnerName(text: String){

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


    private val _dayInitial = MutableStateFlow(LocalDate.now())
    val dayInitial = _dayInitial.asStateFlow()

    fun setDayInitial(date: LocalDate){

        _dayInitial.value = date


    }

    fun editDayInitial(date: LocalDate){

        _dayInitial.value = date

        viewModelScope.launch{

            editInitialDay.editInitialDay(
                date = date
            )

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


    private val _showMemoriesHelpDialog = MutableStateFlow(false)
    val showMemoriesHelpDialog = _showMemoriesHelpDialog.asStateFlow()

    fun setShowMemoriesHelpDialog(value: Boolean) {

        _showMemoriesHelpDialog.value = value
    }

    private val _showWidgetHelpDialog = MutableStateFlow(false)
    val showWidgetHelpDialog = _showWidgetHelpDialog.asStateFlow()

    fun setShowWidgetHelpDialog(value: Boolean) {

        _showWidgetHelpDialog.value = value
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

            if (user.value.relationshipId != null){

                if (isConnected.value){

                    val list = getMemories.getMemories()

                    when (list) {

                        is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Success -> {

                            networkStatusState.setIsConected(true)

                            _memories.value = list.data

                        }

                        else -> {

                            networkStatusState.setIsConected(false)

                            _memories.value = getMemories.getMemoriesOffline()

                        }

                    }

                } else {

                    _memories.value = getMemories.getMemoriesOffline()

                }

            }

            setIsLoadingMemories(false)

        }

    }

    fun updateMemories(){

        viewModelScope.launch {

            setIsLoadingMemories(true)

            val verifyRelationship =
                verifyRelationshipUseCase.verifyRelacionamento()

            when(verifyRelationship){

                is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.Have -> {

                    networkStatusState.setIsConected(true)

                    val list = getMemories.getMemories()

                    when (list) {

                        is mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults.Success -> {

                            networkStatusState.setIsConected(true)

                            _memories.value = list.data

                        }

                        else -> {

                            networkStatusState.setIsConected(false)

                            _memories.value = getMemories.getMemoriesOffline()

                        }

                    }

                }

                is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.DontHave -> {

                    networkStatusState.setIsConected(true)

                    userRelationship.changeRelationshipState()

                }

                is mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult.Offline -> {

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
            launch{ updateMemories() }

        }

    }

}