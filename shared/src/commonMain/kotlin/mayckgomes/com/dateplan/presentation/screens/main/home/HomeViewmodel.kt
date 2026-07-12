package mayckgomes.com.dateplan.presentation.screens.main.home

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
import mayckgomes.com.dateplan.core.network.NetworkStatus
import mayckgomes.com.dateplan.core.network.NetworkStatusUseCase
import mayckgomes.com.dateplan.core.network.isOnline
import mayckgomes.com.dateplan.core.session.SessionManager
import mayckgomes.com.dateplan.core.utils.UpdateWidget
import mayckgomes.com.dateplan.data.remote.api.dates.resultsTypes.DateResults
import mayckgomes.com.dateplan.data.remote.api.memories.resultsTypes.MemoriesResults
import mayckgomes.com.dateplan.domain.models.date.DateResponse
import mayckgomes.com.dateplan.domain.models.memories.MemoryCreateRequest
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.dates.DeleteDate
import mayckgomes.com.dateplan.domain.useCases.dates.GetDates
import mayckgomes.com.dateplan.domain.useCases.memories.CreateMemories
import kotlin.time.Duration.Companion.milliseconds

class HomeViewmodel(
    userClass: SessionManager,
    networkUseCase: NetworkStatusUseCase,
    private val widgetUseCase: UpdateWidget,
    private val getDatesUseCase: GetDates,
    private val deleteDateUseCase: DeleteDate,
    private val createMemoriesUseCase: CreateMemories,
    private val userRelationshipUseCase: SessionManager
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

    private val network = networkUseCase.asStateFlow()

    val isOnline = network
        .map { it == NetworkStatus.Online }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = network.value.isOnline()
        )


    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun isLoadingTrue() {
        _isLoading.value = true
    }

    fun isLoadingFalse() {
        _isLoading.value = false
    }


    private val _loadingIndicator = MutableStateFlow(false)
    val loadingIndicator = _loadingIndicator.asStateFlow()

    suspend fun loadingIndicatorTrue() {
        _loadingIndicator.value = true

        delay(100.milliseconds)

        _loadingIndicator.value = false

    }


    private val _loadingResult = MutableStateFlow(HomeLoadingResult.None)
    val loadingResult = _loadingResult.asStateFlow()

    fun setResultNone() {
        _loadingResult.value = HomeLoadingResult.None
    }

    fun setResultNoRelationship() {
        _loadingResult.value = HomeLoadingResult.DontHaveRelationship
    }

    fun setResultNoDates() {
        _loadingResult.value = HomeLoadingResult.DontHaveDates
    }

    fun setResultHaveDates() {
        _loadingResult.value = HomeLoadingResult.HaveDates
    }


    private val _showOfflineError = MutableStateFlow(false)
    val showOfflineError = _showOfflineError.asStateFlow()

    fun setshowOfflineError(value: Boolean){

        _showOfflineError.value = value

    }


    private val _datesList = MutableStateFlow<List<DateResponse>>(emptyList())
    val datesList = _datesList.asStateFlow()

    fun setDatesList(list: List<DateResponse>) {
        _datesList.value = list
    }


    fun getDates() {

        viewModelScope.launch {

            loadingIndicatorTrue()

            isLoadingTrue()

            setResultNone()

            when (val result = getDatesUseCase.getDates()) {

                is DateResults.Success -> {

                    if (result.data.isEmpty()) {

                        setResultNoDates()

                    } else {

                        setDatesList(result.data)

                        setResultHaveDates()

                    }

                }

                is DateResults.NotFound -> {

                    userRelationshipUseCase.changeRelationshipState()

                    widgetUseCase.update()

                    setResultNoRelationship()

                }

                else -> {

                    setResultNoDates()

                }

            }


            isLoadingFalse()


        }

    }

    fun deleteDate(id: Long, title: String, onSucess: () -> Unit) {

        viewModelScope.launch {

            isLoadingTrue()

            val result = deleteDateUseCase.deleteDate(
                dateId = id,
                dateTitle = title
            )

            when(result){

                is DateResults.Success -> {

                    onSucess()

                }

                is DateResults.Offline -> {

                    setshowOfflineError(true)
                    isLoadingFalse()

                }

                else -> {

                    isLoadingFalse()

                }

            }

        }
    }


    fun addToMemory(date: DateResponse, onSucess: () -> Unit) {

        viewModelScope.launch{

            isLoadingTrue()

            val result = createMemoriesUseCase.createMemories(
                memory = MemoryCreateRequest(
                    date = date.date,
                    local = date.local,
                    title = date.title,
                    description = date.description,
                    iconId = date.iconId,
                    relationshipId = date.relationshipId,
                    authorId = user.value.id
                )
            )

            when (result) {

                is MemoriesResults.Success -> {

                    deleteDate(
                        id = date.id,
                        title = date.title,
                        onSucess = onSucess
                    )

                }

                is MemoriesResults.NotFound -> {

                    userRelationshipUseCase.changeRelationshipState()

                    setResultNoRelationship()

                    isLoadingFalse()

                }

                is MemoriesResults.Offline -> {

                    setshowOfflineError(true)
                    isLoadingFalse()

                }

                else -> {

                    isLoadingFalse()

                }

            }
        }
    }

}