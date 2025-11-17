package mayckgomes.com.dateplan.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import mayckgomes.com.dateplan.data.api.relacionamento.isOffline
import mayckgomes.com.dateplan.data.api.relacionamento.isSucess
import mayckgomes.com.dateplan.domain.useCases.relacionamento.DeleteRelacionamento
import mayckgomes.com.dateplan.domain.useCases.relacionamento.GetRelacionamento
import mayckgomes.com.dateplan.domain.useCases.relacionamento.VerifyRelacionamento
import mayckgomes.com.dateplan.domain.useCases.screens.NetworkScreens
import mayckgomes.com.dateplan.user.UserClass
import mayckgomes.com.dateplan.user.UserRelacionamento
import mayckgomes.com.dateplan.utils.DateParse

class ProfileViewmodel(
    private val userClass: UserClass,
    private val userRelacionamentoUseCase: UserRelacionamento,
    private val network : NetworkScreens,
    private val verifyRelacionamento: VerifyRelacionamento,
    private val relacionamentoUseCase: DeleteRelacionamento,
    private val getRelacionamento: GetRelacionamento
): ViewModel() {

    val user = userClass.actualUser

    val isConnected = network.isConected

    val relacionamentoRequestResult = getRelacionamento.requestResult


    private val _initialDate = MutableStateFlow<LocalDate?>(null)
    val initialDate = _initialDate.asStateFlow()

    fun setDate(date: String){

        _initialDate.value = DateParse(date)
    }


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

            try {
                val verifyRelacionamento =
                    verifyRelacionamento.verifyRelacionamento(user.value.id!!, user.value.token!!)

                if (relacionamentoRequestResult.value.isSucess()) {

                    if (verifyRelacionamento == null) {

                        userRelacionamentoUseCase.changeRelacionamentoState()

                    } else {

                        userRelacionamentoUseCase.changeRelacionamentoState(verifyRelacionamento)

                        val relacionamento =
                            getRelacionamento.getRelacionamento()

                        when {

                            relacionamentoRequestResult.value.isSucess() -> {

                                network.setIsConected(true)

                                when {

                                    relacionamento!!.idUser1 == user.value.publicId -> nomeRelacionamentoUpdate(
                                        relacionamento.nomeUser2
                                    )

                                    else -> nomeRelacionamentoUpdate(relacionamento.nomeUser1)
                                }

                                setDate(relacionamento.dataInicial)

                            }

                            relacionamentoRequestResult.value.isOffline() -> {

                                network.setIsConected(false)

                                val relacionamentoOffline = getRelacionamento.getRelacionamento()

                                when {

                                    relacionamentoOffline!!.idUser1 == user.value.publicId -> nomeRelacionamentoUpdate(
                                        relacionamentoOffline.nomeUser2
                                    )

                                    else -> nomeRelacionamentoUpdate(relacionamentoOffline.nomeUser1)
                                }
                            }
                        }
                    }
                } else {

                    network.setIsConected(false)

                    val relacionamentoOffline = getRelacionamento.getRelacionamentoOffline()

                    when {

                        relacionamentoOffline.idUser1 == user.value.publicId -> nomeRelacionamentoUpdate(
                            relacionamentoOffline.nomeUser2
                        )

                        else -> nomeRelacionamentoUpdate(relacionamentoOffline.nomeUser1)
                    }

                }

            } catch (_: Exception){

                network.setIsConected(false)

                val relacionamentoOffline = getRelacionamento.getRelacionamentoOffline()

                when {

                    relacionamentoOffline.idUser1 == user.value.publicId -> nomeRelacionamentoUpdate(
                        relacionamentoOffline.nomeUser2
                    )

                    else -> nomeRelacionamentoUpdate(relacionamentoOffline.nomeUser1)
                }

            }

            isLoadingFalse()
        }

    }

    fun getRelacionamentoName(){

        viewModelScope.launch {

            loadingIndicatorTrue()

            isLoadingTrue()

            if (isConnected.value){

                if (user.value.idRelacionamento != null) {

                    val relacionamento =
                        getRelacionamento.getRelacionamento()

                    if (relacionamentoRequestResult.value.isSucess()) {

                        when {

                            relacionamento!!.idUser1 == user.value.publicId -> nomeRelacionamentoUpdate(
                                relacionamento.nomeUser2
                            )

                            else -> nomeRelacionamentoUpdate(relacionamento.nomeUser1)
                        }

                        setDate(relacionamento.dataInicial)

                    } else {

                        val relacionamentoOffline = getRelacionamento.getRelacionamentoOffline()

                        when {


                            relacionamentoOffline.idUser1 == user.value.publicId -> nomeRelacionamentoUpdate(
                                relacionamentoOffline.nomeUser2
                            )

                            else -> nomeRelacionamentoUpdate(relacionamentoOffline.nomeUser1)
                        }
                    }
                }


            } else {

                if (user.value.idRelacionamento != null){

                    val relacionamentoOffline = getRelacionamento.getRelacionamentoOffline()

                    when {

                        relacionamentoOffline.idUser1 == user.value.publicId -> nomeRelacionamentoUpdate(
                            relacionamentoOffline.nomeUser2
                        )

                        else -> nomeRelacionamentoUpdate(relacionamentoOffline.nomeUser1)
                    }

                }

            }

            isLoadingFalse()

        }

    }



    fun deleteRelacionamento(){

        viewModelScope.launch {

            isLoadingTrue()

            relacionamentoUseCase.deleteRelacionamento()

            userRelacionamentoUseCase.changeRelacionamentoState()

            isLoadingFalse()

        }


    }


    fun logout(){

        userClass.logoutUser()

    }


}