package mayckgomes.com.dateplan.presentation.settings.editName

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.user.resultsTypes.UserResults
import mayckgomes.com.dateplan.domain.models.user.User
import mayckgomes.com.dateplan.domain.models.user.UserSession
import mayckgomes.com.dateplan.domain.useCases.network.NetworkStatusState
import mayckgomes.com.dateplan.domain.useCases.user.NameUpdateUser
import mayckgomes.com.dateplan.user.SessionManager

class EditNameViewmodel(
    userClass: SessionManager,
    private val editNameUseCase: NameUpdateUser,
    private val networkStatusState: NetworkStatusState
): ViewModel() {

    val user: StateFlow<User> =
        userClass.actualUser
            .map { (it as UserSession.Authenticated).user }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = (userClass.actualUser.value as UserSession.Authenticated).user
            )

    private val _name = MutableStateFlow("")
    val name = _name.asStateFlow()

    fun changeName(value: String){
        _name.value = value
    }

    private val _showErrorMessage = MutableStateFlow(false)
    val showErrorMessage = _showErrorMessage.asStateFlow()

    fun setShowErrorMessage(value: Boolean){
        _showErrorMessage.value = value
    }

    private val _showSucessMessage = MutableStateFlow(false)
    val showSucessMessage = _showSucessMessage.asStateFlow()

    fun setShowSucessMessage(value: Boolean){
        _showSucessMessage.value = value
    }

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun setIsLoading(value: Boolean){
        _isLoading.value = value
    }

    fun setNewName(){

        setShowErrorMessage(false)
        setShowSucessMessage(false)


        viewModelScope.launch{

            setIsLoading(true)

            val request = editNameUseCase.updateName(
                newName = name.value,
                token = user.value.token,
                userId = user.value.id
            )

            when(request){

                is UserResults.Success -> {

                    networkStatusState.setIsConected(true)

                    setShowErrorMessage(false)

                    setShowSucessMessage(true)

                }

                else -> {

                    networkStatusState.setIsConected(false)

                    setShowSucessMessage(false)

                    setShowErrorMessage(true)

                }
            }

            setIsLoading(false)

        }

    }

}