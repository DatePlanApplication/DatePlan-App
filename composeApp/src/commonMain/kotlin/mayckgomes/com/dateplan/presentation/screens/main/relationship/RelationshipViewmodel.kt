package mayckgomes.com.dateplan.presentation.screens.main.relationship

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
import mayckgomes.com.dateplan.core.network.NetworkStatus
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.core.utils.DateParse
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.data.remote.api.relationship.resultsTypes.RelationshipResult
import mayckgomes.com.dateplan.domain.models.memories.MemoryRequest
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.memories.GetMemories
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.core.network.isOnline
import mayckgomes.com.dateplan.domain.useCases.relationship.DeleteRelationship
import mayckgomes.com.dateplan.domain.useCases.relationship.EditRelationshipInitialDay
import mayckgomes.com.dateplan.domain.useCases.relationship.GetRelationship
import network.chaintech.kmp_date_time_picker.utils.now

class RelationshipViewmodel(
    userClass: SessionManager,
    private val relationshipUsecase: GetRelationship,
    private val deleteRelationship: DeleteRelationship,
    private val userRelationship: SessionManager,
    private val editInitialDay: EditRelationshipInitialDay,
    private val getMemories: GetMemories,
    networkStatusUseCase: NetworkStatusUseCase
) : ViewModel() {

    val user: StateFlow<User> =
        userClass.actualUser
            .filterIsInstance<UserSession.Authenticated>()
            .map { it.user }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = User.EMPTY
            )

    private val network = networkStatusUseCase.asStateFlow()

    val isOnline = network
        .map { it == NetworkStatus.Online }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = network.value.isOnline()
        )

    fun getPartnerName() {

        viewModelScope.launch {

            loadingIndicatorTrue()

            setIsLoadingRelationship(true)

            val relationship =
                relationshipUsecase.getRelationship(
                    userid = user.value.id,
                    userName = user.value.name
                )

            when (relationship) {

                is RelationshipResult.Sucess -> {

                    setPartnerName(relationship.data.namePartner)
                    setDayInitial(DateParse(relationship.data.initialDay))

                    userRelationship.changeRelationshipState(relationship.data.id)

                }

                is RelationshipResult.NotFound -> {

                    userRelationship.changeRelationshipState()

                }

                else -> {}
            }

            setIsLoadingRelationship(false)


        }

    }


    fun breakRelationship() {

        viewModelScope.launch {

            val result = deleteRelationship.deleteRelationship()

            when(result){

                is RelationshipResult.Sucess -> {

                    userRelationship.changeRelationshipState()

                }

                is RelationshipResult.NotFound -> {

                    userRelationship.changeRelationshipState()

                    setshowNoRelationshipError(true)

                }

                is RelationshipResult.Offline -> {

                    setshowOfflineError(true)

                }

                else -> {}

            }

        }

    }

    private val _loadingIndicator = MutableStateFlow(false)
    val loadingIndicator = _loadingIndicator.asStateFlow()

    suspend fun loadingIndicatorTrue() {
        _loadingIndicator.value = true

        delay(100)

        _loadingIndicator.value = false

    }


    private val _partnerName = MutableStateFlow("")
    val partnerName = _partnerName.asStateFlow()

    fun setPartnerName(text: String) {

        _partnerName.value = text

    }

    private val _isLoadingRelationship = MutableStateFlow(true)
    val isLoadingRelationship = _isLoadingRelationship.asStateFlow()

    fun setIsLoadingRelationship(value: Boolean) {

        _isLoadingRelationship.value = value

    }


    private val _isLoadingMemories = MutableStateFlow(true)
    val isLoadingMemories = _isLoadingMemories.asStateFlow()

    fun setIsLoadingMemories(value: Boolean) {

        _isLoadingMemories.value = value

    }


    private val _dayInitial = MutableStateFlow(LocalDate.now())
    val dayInitial = _dayInitial.asStateFlow()

    fun setDayInitial(date: LocalDate) {

        _dayInitial.value = date


    }

    fun editDayInitial(date: LocalDate) {

        viewModelScope.launch {

            val result = editInitialDay.editInitialDay(
                date = date
            )

            when(result){

                is RelationshipResult.Sucess -> {

                    _dayInitial.value = date

                }

                is RelationshipResult.NotFound -> {

                    userRelationship.changeRelationshipState()

                    setshowNoRelationshipError(true)

                }

                is RelationshipResult.Offline -> {

                    setshowOfflineError(true)

                }

                else -> {}

            }

        }

    }


    private val _showDatePicker = MutableStateFlow(false)
    val showDatePicker = _showDatePicker.asStateFlow()

    fun setShowDatePicker(value: Boolean) {

        _showDatePicker.value = value

    }

    private val _showBreakRelationshipMenu = MutableStateFlow(false)
    val showBreakRelationshipMenu = _showBreakRelationshipMenu.asStateFlow()

    fun setShowBreakRelationshipMenu(value: Boolean) {

        _showBreakRelationshipMenu.value = value

    }

    private val _showBreakRelationshipDialog = MutableStateFlow(false)
    val showBreakRelationshipDialog = _showBreakRelationshipDialog.asStateFlow()

    fun setShowBreakRelationshipDialog(value: Boolean) {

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

    private val _showNoRelationshipError = MutableStateFlow(false)
    val showNoRelationshipError = _showNoRelationshipError.asStateFlow()

    fun setshowNoRelationshipError(value: Boolean){

        _showNoRelationshipError.value = value

    }

    private val _showOfflineError = MutableStateFlow(false)
    val showOfflineError = _showOfflineError.asStateFlow()

    fun setshowOfflineError(value: Boolean){

        _showOfflineError.value = value

    }

    private val _memories = MutableStateFlow<List<MemoryRequest>>(emptyList())
    val memories = _memories.asStateFlow()

    fun getMemories() {

        viewModelScope.launch {

            setIsLoadingMemories(true)

            if (user.value.relationshipId != null) {

                when (val list = getMemories.getMemories()) {

                    is MemoriesResults.Success -> {

                        _memories.value = list.data

                    }

                    is MemoriesResults.NotFound -> {

                        userRelationship.changeRelationshipState()

                    }

                    else -> {

                    }

                }

            }

            setIsLoadingMemories(false)

        }

    }

    fun updateScreen() {

        viewModelScope.launch {

            loadingIndicatorTrue()

            launch { getPartnerName() }
            launch { getMemories() }

        }

    }

}