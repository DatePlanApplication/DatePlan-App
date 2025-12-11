package mayckgomes.com.dateplan.presentation.settings.editName

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.user.UserResults
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.domain.useCases.user.NameUpdateUser

class EditNameViewmodel(
    private val editNameUseCase: NameUpdateUser,
    private val networkScreens: NetworkScreens
): ViewModel() {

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

    fun setNewName(){

        setShowErrorMessage(false)
        setShowSucessMessage(false)


        viewModelScope.launch{

            val request = editNameUseCase.updateName(name.value)

            when(request){

                is UserResults.Success -> {

                    networkScreens.setIsConected(true)

                    setShowErrorMessage(false)

                    setShowSucessMessage(true)

                }

                else -> {

                    networkScreens.setIsConected(false)

                    setShowSucessMessage(false)

                    setShowErrorMessage(true)

                }
            }

        }

    }

}