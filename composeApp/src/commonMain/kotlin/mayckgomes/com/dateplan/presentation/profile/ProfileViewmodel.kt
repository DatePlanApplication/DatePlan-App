package mayckgomes.com.dateplan.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.data.api.relacionamento.ApiRelacionamento
import mayckgomes.com.dateplan.domain.useCases.relacionamento.DeleteRelacionamento
import mayckgomes.com.dateplan.domain.useCases.relacionamento.VerifyRelacionamento
import mayckgomes.com.dateplan.user.UserClass

class ProfileViewmodel(
    private val userClass: UserClass,
    private val verifyRelacionamento: VerifyRelacionamento,
    private val relacionamentoUseCase: DeleteRelacionamento,
    private val api: ApiRelacionamento
): ViewModel() {

    val user = userClass.actualUser



    private val _needCopy = MutableStateFlow(false)
    val needCopy = _needCopy.asStateFlow()

    fun needCopyTrue(){
        _needCopy.value = true
    }

    fun needCopyFalse(){
        _needCopy.value = false
    }



    private val _showDeleteMenu = MutableStateFlow(false)
    val showDeleteMenu = _showDeleteMenu.asStateFlow()

    fun showDeleteMenuTrue(){
        _showDeleteMenu.value = true
    }

    fun showDeleteMenuFalse(){
        _showDeleteMenu.value = false
    }



    private val _showDeleteDialog = MutableStateFlow(false)
    val showDeleteDialog = _showDeleteDialog.asStateFlow()

    fun showDeleteDialogTrue(){
        _showDeleteDialog.value = true
    }

    fun showDeleteDialogFalse(){
        _showDeleteDialog.value = false
    }



    private val _loadingIndicator = MutableStateFlow(false)
    val loadingIndicator = _loadingIndicator.asStateFlow()

    suspend fun loadingIndicatorTrue(){
        _loadingIndicator.value = true

        delay(100)

        _loadingIndicator.value = false

    }



    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun isLoadingTrue(){
        _isLoading.value = true
    }

    fun isLoadingFalse(){
        _isLoading.value = false
    }



    private val _nomeRelacionamento = MutableStateFlow("")
    val nomeRelacionamento = _nomeRelacionamento.asStateFlow()

    fun nomeRelacionamentoUpdate(text: String){
        _nomeRelacionamento.value = text
    }

    fun updateRelacionamentoName(){

        viewModelScope.launch {

            loadingIndicatorTrue()

            isLoadingTrue()

            val verifyRelacionamento = verifyRelacionamento.verifyRelacionamento(user.value.id!!,user.value.token!!)

            if (verifyRelacionamento == null){

                userClass.changeRelacionamentoState()

            } else {

                userClass.changeRelacionamentoState(verifyRelacionamento)

                val relacionamento =
                    api.getRelacionamento(user.value.idRelacionamento!!, user.value.token!!)

                when {

                    relacionamento.idUser1 == user.value.publicId -> nomeRelacionamentoUpdate(
                        relacionamento.nomeUser2
                    )

                    else -> nomeRelacionamentoUpdate(relacionamento.nomeUser1)
                }
            }

            isLoadingFalse()
        }

    }

    fun getRelacionamentoName(){

        viewModelScope.launch {

            if (user.value.idRelacionamento != null){

                loadingIndicatorTrue()

                isLoadingTrue()

                val relacionamento =
                    api.getRelacionamento(user.value.idRelacionamento!!, user.value.token!!)

                when {

                    relacionamento.idUser1 == user.value.publicId -> nomeRelacionamentoUpdate(
                        relacionamento.nomeUser2
                    )

                    else -> nomeRelacionamentoUpdate(relacionamento.nomeUser1)
                }

                isLoadingFalse()
            }

        }

    }



    fun deleteRelacionamento(){

        viewModelScope.launch {

            isLoadingTrue()

            relacionamentoUseCase.deleteRelacionamento()

            userClass.changeRelacionamentoState()

            isLoadingFalse()

        }


    }



    suspend fun logout(){

        userClass.logoutUser()

    }

    init {

        getRelacionamentoName()
    }

}